package com.example.data

import android.content.Context
import com.example.R
import com.example.core.OperationType
import com.example.core.handleFirestoreError
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class CyberRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("User must be signed in with Google before accessing Firestore.")
    }

    fun observeProfile(userId: String): Flow<UserProfile?> = flow {
        val path = "users/$userId"
        emitAll(
            db.collection("users").document(userId)
                .snapshots()
                .map { snapshot ->
                    if (!snapshot.exists()) null
                    else snapshot.toObject(
                        UserProfile::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    if (auth.currentUser?.uid == userId) {
                        handleFirestoreError(firestoreError ?: error, OperationType.GET, path)
                    }
                    throw error
                }
        )
    }

    fun observeQuizAttempts(userId: String): Flow<List<QuizAttemptRecord>> = flow {
        val path = "users/$userId/quiz_attempts"
        emitAll(
            db.collection("users").document(userId).collection("quiz_attempts")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .limit(20)
                .snapshots()
                .map { snap ->
                    snap.toObjects(
                        QuizAttemptRecord::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    if (auth.currentUser?.uid == userId) {
                        handleFirestoreError(firestoreError ?: error, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeActivities(userId: String): Flow<List<LearningActivityRecord>> = flow {
        val path = "users/$userId/activities"
        emitAll(
            db.collection("users").document(userId).collection("activities")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .limit(15)
                .snapshots()
                .map { snap ->
                    snap.toObjects(
                        LearningActivityRecord::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    if (auth.currentUser?.uid == userId) {
                        handleFirestoreError(firestoreError ?: error, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    suspend fun ensureUserProfile(userId: String, rawDisplayName: String?): Result<Unit> {
        val docPath = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch" }
            val ref = db.collection("users").document(uid)
            val snap = ref.get().await()
            if (!snap.exists()) {
                val cleanName = rawDisplayName?.trim().orEmpty()
                    .ifBlank { "Cyber Learner" }
                    .take(80)
                val payload = mapOf(
                    "userId" to uid,
                    "displayName" to cleanName,
                    "preferredLanguage" to "en",
                    "darkModeEnabled" to true,
                    "totalScore" to 0L,
                    "completedModuleIds" to emptyList<String>(),
                    "completedLabIds" to emptyList<String>(),
                    "unlockedBadgeIds" to listOf("first_step"),
                    "quizCount" to 0L,
                    "bestQuizPercent" to 0L,
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp(),
                )
                ref.set(payload).await()
                logActivityInternal(uid, "Joined CyberShield AI Academy", "badge", 0)
            }
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updatePreferences(
        userId: String,
        preferredLanguage: String? = null,
        darkModeEnabled: Boolean? = null
    ): Result<Unit> {
        val docPath = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch" }
            val updates = mutableMapOf<String, Any>("updatedAt" to FieldValue.serverTimestamp())
            if (preferredLanguage != null) {
                require(preferredLanguage in listOf("en", "hi")) { "Invalid language" }
                updates["preferredLanguage"] = preferredLanguage
            }
            if (darkModeEnabled != null) {
                updates["darkModeEnabled"] = darkModeEnabled
            }
            db.collection("users").document(uid).update(updates).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun markModuleComplete(
        userId: String,
        currentProfile: UserProfile,
        moduleId: String,
        moduleTitle: String,
        points: Int
    ): Result<List<String>> {
        val docPath = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch" }
            if (moduleId in currentProfile.completedModuleIds) {
                return Result.success(emptyList())
            }
            val updatedModules = (currentProfile.completedModuleIds + moduleId).distinct().take(20)
            val updatedScore = (currentProfile.totalScore + points).coerceAtMost(100_000L)
            val newBadges = computeUnlockedBadges(
                modules = updatedModules,
                labs = currentProfile.completedLabIds,
                quizCount = currentProfile.quizCount.toInt(),
                bestQuiz = currentProfile.bestQuizPercent.toInt(),
                existing = currentProfile.unlockedBadgeIds
            )
            val mergedBadges = (currentProfile.unlockedBadgeIds + newBadges).distinct().take(20)

            db.collection("users").document(uid).update(
                mapOf(
                    "completedModuleIds" to updatedModules,
                    "unlockedBadgeIds" to mergedBadges,
                    "totalScore" to updatedScore,
                    "updatedAt" to FieldValue.serverTimestamp(),
                )
            ).await()

            logActivityInternal(uid, "Completed: $moduleTitle".take(120), "module", points)
            Result.success(newBadges)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun markLabComplete(
        userId: String,
        currentProfile: UserProfile,
        labId: String,
        labTitle: String,
        points: Int
    ): Result<List<String>> {
        val docPath = "users/$userId"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch" }
            val alreadyDone = labId in currentProfile.completedLabIds
            val updatedLabs = (currentProfile.completedLabIds + labId).distinct().take(20)
            val award = if (alreadyDone) 0 else points
            val updatedScore = (currentProfile.totalScore + award).coerceAtMost(100_000L)
            val newBadges = computeUnlockedBadges(
                modules = currentProfile.completedModuleIds,
                labs = updatedLabs,
                quizCount = currentProfile.quizCount.toInt(),
                bestQuiz = currentProfile.bestQuizPercent.toInt(),
                existing = currentProfile.unlockedBadgeIds
            )
            val mergedBadges = (currentProfile.unlockedBadgeIds + newBadges).distinct().take(20)

            if (!alreadyDone || newBadges.isNotEmpty()) {
                db.collection("users").document(uid).update(
                    mapOf(
                        "completedLabIds" to updatedLabs,
                        "unlockedBadgeIds" to mergedBadges,
                        "totalScore" to updatedScore,
                        "updatedAt" to FieldValue.serverTimestamp(),
                    )
                ).await()
                logActivityInternal(uid, "Completed Lab: $labTitle".take(120), "lab", award)
            }
            Result.success(newBadges)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun recordQuizAttempt(
        userId: String,
        currentProfile: UserProfile,
        level: QuizLevel,
        score: Int,
        totalQuestions: Int,
        durationSec: Int
    ): Result<List<String>> {
        val attemptPath = "users/$userId/quiz_attempts"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch" }
            val safeTotal = totalQuestions.coerceIn(1, 50)
            val safeScore = score.coerceIn(0, safeTotal)
            val percentage = ((safeScore * 100f) / safeTotal).toInt().coerceIn(0, 100)
            val safeDuration = durationSec.coerceIn(0, 7200)
            val pointsEarned = (safeScore * level.pointsPerCorrect).coerceIn(0, 500)

            val attemptRef = db.collection("users").document(uid)
                .collection("quiz_attempts").document()
            attemptRef.set(
                mapOf(
                    "userId" to uid,
                    "level" to level.key,
                    "score" to safeScore.toLong(),
                    "totalQuestions" to safeTotal.toLong(),
                    "percentage" to percentage.toLong(),
                    "durationSec" to safeDuration.toLong(),
                    "createdAt" to FieldValue.serverTimestamp(),
                )
            ).await()

            val nextQuizCount = (currentProfile.quizCount + 1L).coerceAtMost(10_000L)
            val nextBest = maxOf(currentProfile.bestQuizPercent, percentage.toLong()).coerceIn(0L, 100L)
            val nextScore = (currentProfile.totalScore + pointsEarned).coerceAtMost(100_000L)
            val newBadges = computeUnlockedBadges(
                modules = currentProfile.completedModuleIds,
                labs = currentProfile.completedLabIds,
                quizCount = nextQuizCount.toInt(),
                bestQuiz = nextBest.toInt(),
                existing = currentProfile.unlockedBadgeIds
            )
            val mergedBadges = (currentProfile.unlockedBadgeIds + newBadges).distinct().take(20)

            db.collection("users").document(uid).update(
                mapOf(
                    "quizCount" to nextQuizCount,
                    "bestQuizPercent" to nextBest,
                    "totalScore" to nextScore,
                    "unlockedBadgeIds" to mergedBadges,
                    "updatedAt" to FieldValue.serverTimestamp(),
                )
            ).await()

            logActivityInternal(
                uid,
                "${level.titleEn} Quiz: $safeScore/$safeTotal ($percentage%)".take(120),
                "quiz",
                pointsEarned
            )
            Result.success(newBadges)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, attemptPath)
            Result.failure(e)
        }
    }

    suspend fun submitFeedback(
        userId: String,
        category: String,
        subject: String,
        message: String,
        rating: Int
    ): Result<Unit> {
        val path = "users/$userId/feedback"
        return try {
            val uid = requireUserId()
            check(uid == userId) { "Signed-in user mismatch" }
            val cleanCategory = if (category in listOf("bug", "suggestion", "content", "general")) category else "general"
            val cleanSubject = subject.trim().take(100)
            val cleanMessage = message.trim().take(1000)
            require(cleanSubject.length >= 3) { "Subject must be at least 3 characters." }
            require(cleanMessage.length >= 5) { "Message must be at least 5 characters." }
            val safeRating = rating.coerceIn(1, 5)

            db.collection("users").document(uid).collection("feedback").document().set(
                mapOf(
                    "userId" to uid,
                    "category" to cleanCategory,
                    "subject" to cleanSubject,
                    "message" to cleanMessage,
                    "rating" to safeRating.toLong(),
                    "createdAt" to FieldValue.serverTimestamp(),
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, path)
            Result.failure(e)
        }
    }

    private suspend fun logActivityInternal(
        uid: String,
        title: String,
        category: String,
        scoreDelta: Int
    ) {
        val ref = db.collection("users").document(uid).collection("activities").document()
        ref.set(
            mapOf(
                "userId" to uid,
                "title" to title.take(120),
                "category" to category,
                "scoreDelta" to scoreDelta.coerceIn(0, 500).toLong(),
                "createdAt" to FieldValue.serverTimestamp(),
            )
        ).await()
    }

    private fun computeUnlockedBadges(
        modules: List<String>,
        labs: List<String>,
        quizCount: Int,
        bestQuiz: Int,
        existing: List<String>
    ): List<String> {
        val unlocked = mutableListOf<String>()
        fun grant(id: String) {
            if (id !in existing && id !in unlocked) unlocked.add(id)
        }
        grant("first_step")
        if ("password_lab" in labs) grant("password_guardian")
        if ("phishing_lab" in labs) grant("phish_spotter")
        if ("payment_lab" in labs || "digital_payments" in modules) grant("upi_defender")
        if ("helpline_1930" in modules) grant("helpline_ready")
        if ("encryption_lab" in labs) grant("crypto_explorer")
        if (quizCount >= 1) grant("quiz_rookie")
        if (bestQuiz >= 80 || modules.size >= 4) grant("cyber_scholar")
        return unlocked
    }
}

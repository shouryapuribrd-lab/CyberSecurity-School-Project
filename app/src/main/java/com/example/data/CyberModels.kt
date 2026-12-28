package com.example.data

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@Keep
@IgnoreExtraProperties
data class UserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "Learner",
    val preferredLanguage: String = "en",
    val darkModeEnabled: Boolean = true,
    val totalScore: Long = 0L,
    val completedModuleIds: List<String> = emptyList(),
    val completedLabIds: List<String> = emptyList(),
    val unlockedBadgeIds: List<String> = emptyList(),
    val quizCount: Long = 0L,
    val bestQuizPercent: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null,
)

@Keep
@IgnoreExtraProperties
data class QuizAttemptRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val level: String = "beginner",
    val score: Long = 0L,
    val totalQuestions: Long = 0L,
    val percentage: Long = 0L,
    val durationSec: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
)

@Keep
@IgnoreExtraProperties
data class LearningActivityRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val category: String = "module",
    val scoreDelta: Long = 0L,
    @ServerTimestamp val createdAt: Timestamp? = null,
)

@Keep
@IgnoreExtraProperties
data class FeedbackRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val category: String = "general",
    val subject: String = "",
    val message: String = "",
    val rating: Long = 5L,
    @ServerTimestamp val createdAt: Timestamp? = null,
)

enum class AppLanguage(val code: String, val label: String) {
    EN("en", "EN"),
    HI("hi", "हिं");

    companion object {
        fun fromCode(raw: String?): AppLanguage =
            entries.firstOrNull { it.code == raw } ?: EN
    }
}

enum class QuizLevel(val key: String, val titleEn: String, val titleHi: String, val pointsPerCorrect: Int) {
    BEGINNER("beginner", "Beginner", "प्रारंभिक", 10),
    INTERMEDIATE("intermediate", "Intermediate", "मध्यम", 15),
    ADVANCED("advanced", "Advanced", "उन्नत", 20);
}

data class LearningModule(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val subtitleEn: String,
    val subtitleHi: String,
    val categoryEn: String,
    val categoryHi: String,
    val durationMin: Int,
    val points: Int,
    val sections: List<ModuleSection>,
    val keyTakeawayEn: String,
    val keyTakeawayHi: String,
    val accentTag: String,
)

data class ModuleSection(
    val headingEn: String,
    val headingHi: String,
    val bodyEn: String,
    val bodyHi: String,
    val bulletPointsEn: List<String> = emptyList(),
    val bulletPointsHi: List<String> = emptyList(),
)

data class QuizQuestion(
    val id: String,
    val level: QuizLevel,
    val topic: String,
    val questionEn: String,
    val questionHi: String,
    val optionsEn: List<String>,
    val optionsHi: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationHi: String,
)

data class AchievementBadge(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val descEn: String,
    val descHi: String,
    val iconKey: String,
)

data class PhishingScenario(
    val id: String,
    val channel: String, // "Email" or "SMS"
    val sender: String,
    val subject: String,
    val body: String,
    val suspiciousUrl: String?,
    val isPhishing: Boolean,
    val redFlags: List<String>,
    val explanationEn: String,
    val explanationHi: String,
)

data class PaymentScenario(
    val id: String,
    val titleEn: String,
    val titleHi: String,
    val situationEn: String,
    val situationHi: String,
    val choicesEn: List<String>,
    val choicesHi: List<String>,
    val safeChoiceIndex: Int,
    val explanationEn: String,
    val explanationHi: String,
)

data class CyberTip(
    val id: String,
    val categoryEn: String,
    val categoryHi: String,
    val tipEn: String,
    val tipHi: String,
)

data class FaqItem(
    val questionEn: String,
    val questionHi: String,
    val answerEn: String,
    val answerHi: String,
)

data class ChatMessage(
    val id: String,
    val isFromUser: Boolean,
    val text: String,
    val usedHighThinking: Boolean = false,
    val isError: Boolean = false,
    val timestampMs: Long = System.currentTimeMillis(),
)

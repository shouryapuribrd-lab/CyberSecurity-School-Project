package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.core.UiState
import com.example.data.AppLanguage
import com.example.data.ChatMessage
import com.example.data.CyberAiService
import com.example.data.CyberRepository
import com.example.data.LearningActivityRecord
import com.example.data.LearningModule
import com.example.data.QuizAttemptRecord
import com.example.data.QuizLevel
import com.example.data.UserProfile
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

private const val TAG = "CyberViewModel"
private const val STOP_TIMEOUT_MS = 5000L

class CyberViewModel(
    private val repository: CyberRepository,
    private val aiService: CyberAiService,
    val currentUserId: String,
    initialDisplayName: String?,
) : ViewModel() {

    val profileState: StateFlow<UiState<UserProfile?>> = repository.observeProfile(currentUserId)
        .map<UserProfile?, UiState<UserProfile?>> { UiState.Success(it) }
        .catch { error ->
            val firestoreError = generateSequence(error) { it.cause }
                .filterIsInstance<FirebaseFirestoreException>()
                .firstOrNull()
            if (firestoreError == null && error is CancellationException) throw error
            val root = firestoreError ?: error
            Log.w(TAG, "Profile stream error", root)
            emit(UiState.Error(root.message ?: "Unable to sync profile."))
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
            initialValue = UiState.Loading
        )

    val quizAttemptsState: StateFlow<UiState<List<QuizAttemptRecord>>> =
        repository.observeQuizAttempts(currentUserId)
            .map<List<QuizAttemptRecord>, UiState<List<QuizAttemptRecord>>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val root = firestoreError ?: error
                Log.w(TAG, "Quiz attempts stream error", root)
                emit(UiState.Error(root.message ?: "Unable to load quiz history."))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
                initialValue = UiState.Loading
            )

    val activitiesState: StateFlow<UiState<List<LearningActivityRecord>>> =
        repository.observeActivities(currentUserId)
            .map<List<LearningActivityRecord>, UiState<List<LearningActivityRecord>>> { UiState.Success(it) }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val root = firestoreError ?: error
                Log.w(TAG, "Activities stream error", root)
                emit(UiState.Error(root.message ?: "Unable to load recent activity."))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS),
                initialValue = UiState.Loading
            )

    private val _statusMessage = MutableStateFlow<String?>(null)
    val statusMessage: StateFlow<String?> = _statusMessage.asStateFlow()

    private val _chatMessages = MutableStateFlow(
        listOf(
            ChatMessage(
                id = "welcome",
                isFromUser = false,
                text = "Welcome to CyberShield AI! Ask me about phishing, UPI & QR safety, India's 1930 helpline, encryption, or online privacy. Never share real passwords, OTPs, or UPI PINs."
            )
        )
    )
    val chatMessages: StateFlow<List<ChatMessage>> = _chatMessages.asStateFlow()

    private val _aiGenerating = MutableStateFlow(false)
    val aiGenerating: StateFlow<Boolean> = _aiGenerating.asStateFlow()

    private val _highThinkingMode = MutableStateFlow(false)
    val highThinkingMode: StateFlow<Boolean> = _highThinkingMode.asStateFlow()

    private var aiJob: Job? = null

    init {
        viewModelScope.launch {
            val result = repository.ensureUserProfile(currentUserId, initialDisplayName)
            result.onFailure { err ->
                _statusMessage.value = err.message ?: "Could not initialize learner profile."
            }
        }
    }

    fun currentProfile(): UserProfile {
        val state = profileState.value
        return if (state is UiState.Success && state.data != null) {
            state.data
        } else {
            UserProfile(userId = currentUserId, displayName = "Cyber Learner")
        }
    }

    fun clearStatusMessage() {
        _statusMessage.value = null
    }

    fun showMessage(message: String) {
        _statusMessage.value = message
    }

    fun toggleLanguage() {
        val profile = currentProfile()
        val next = if (profile.preferredLanguage == "hi") "en" else "hi"
        viewModelScope.launch {
            repository.updatePreferences(currentUserId, preferredLanguage = next)
                .onFailure { _statusMessage.value = it.message ?: "Failed to update language." }
        }
    }

    fun toggleDarkTheme() {
        val profile = currentProfile()
        val next = !profile.darkModeEnabled
        viewModelScope.launch {
            repository.updatePreferences(currentUserId, darkModeEnabled = next)
                .onFailure { _statusMessage.value = it.message ?: "Failed to update theme." }
        }
    }

    fun completeModule(module: LearningModule, language: AppLanguage) {
        val profile = currentProfile()
        val title = if (language == AppLanguage.HI) module.titleHi else module.titleEn
        viewModelScope.launch {
            repository.markModuleComplete(
                userId = currentUserId,
                currentProfile = profile,
                moduleId = module.id,
                moduleTitle = module.titleEn,
                points = module.points
            ).onSuccess { newBadges ->
                val badgeNote = if (newBadges.isNotEmpty()) " • New badge unlocked!" else ""
                _statusMessage.value = if (module.id in profile.completedModuleIds) {
                    "Already completed: $title"
                } else {
                    "+${module.points} pts earned!$badgeNote"
                }
            }.onFailure { err ->
                _statusMessage.value = err.message ?: "Could not save progress."
            }
        }
    }

    fun completeLab(labId: String, labTitle: String, points: Int) {
        val profile = currentProfile()
        viewModelScope.launch {
            repository.markLabComplete(
                userId = currentUserId,
                currentProfile = profile,
                labId = labId,
                labTitle = labTitle,
                points = points
            ).onSuccess { newBadges ->
                if (labId !in profile.completedLabIds) {
                    val badgeNote = if (newBadges.isNotEmpty()) " • Badge unlocked!" else ""
                    _statusMessage.value = "+$points pts for $labTitle!$badgeNote"
                }
            }.onFailure { err ->
                _statusMessage.value = err.message ?: "Could not save lab progress."
            }
        }
    }

    fun recordQuizAttempt(
        level: QuizLevel,
        score: Int,
        totalQuestions: Int,
        durationSec: Int,
        onDone: (List<String>) -> Unit = {}
    ) {
        val profile = currentProfile()
        viewModelScope.launch {
            repository.recordQuizAttempt(
                userId = currentUserId,
                currentProfile = profile,
                level = level,
                score = score,
                totalQuestions = totalQuestions,
                durationSec = durationSec
            ).onSuccess { newBadges ->
                if (newBadges.isNotEmpty()) {
                    _statusMessage.value = "Quiz saved! New badge unlocked."
                }
                onDone(newBadges)
            }.onFailure { err ->
                _statusMessage.value = err.message ?: "Failed to save quiz attempt."
                onDone(emptyList())
            }
        }
    }

    fun submitFeedback(
        category: String,
        subject: String,
        message: String,
        rating: Int,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            repository.submitFeedback(currentUserId, category, subject, message, rating)
                .onSuccess {
                    _statusMessage.value = "Thank you! Feedback saved securely."
                    onSuccess()
                }
                .onFailure { err ->
                    _statusMessage.value = err.message ?: "Please check your feedback fields."
                }
        }
    }

    fun setHighThinkingMode(enabled: Boolean) {
        _highThinkingMode.value = enabled
    }

    fun clearAiChat() {
        aiJob?.cancel()
        _aiGenerating.value = false
        _chatMessages.value = listOf(
            ChatMessage(
                id = UUID.randomUUID().toString(),
                isFromUser = false,
                text = "Chat cleared. Ask any question about cybersecurity, UPI safety, online privacy, encryption, or India's 1930 helpline!"
            )
        )
    }

    fun sendAiMessage(rawPrompt: String, language: AppLanguage) {
        val prompt = rawPrompt.trim()
        if (prompt.isEmpty() || _aiGenerating.value) return

        val highThinking = _highThinkingMode.value
        val historySnapshot = _chatMessages.value
        val userMsg = ChatMessage(
            id = UUID.randomUUID().toString(),
            isFromUser = true,
            text = prompt,
            usedHighThinking = highThinking,
        )
        val assistantMsgId = UUID.randomUUID().toString()
        val placeholderMsg = ChatMessage(
            id = assistantMsgId,
            isFromUser = false,
            text = "",
            usedHighThinking = highThinking,
        )

        _chatMessages.update { it + userMsg + placeholderMsg }
        _aiGenerating.value = true

        aiJob = viewModelScope.launch {
            try {
                aiService.streamReply(
                    userPrompt = prompt,
                    history = historySnapshot,
                    language = language,
                    useHighThinking = highThinking
                ).collect { accumulated ->
                    _chatMessages.update { list ->
                        list.map { msg ->
                            if (msg.id == assistantMsgId) msg.copy(text = accumulated) else msg
                        }
                    }
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI generation timed out", e)
                _chatMessages.update { list ->
                    list.map { msg ->
                        if (msg.id == assistantMsgId) {
                            msg.copy(
                                text = "Request timed out. Please try again or switch off High Thinking Mode for a faster reply.",
                                isError = true
                            )
                        } else msg
                    }
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI generation failed", e)
                _chatMessages.update { list ->
                    list.map { msg ->
                        if (msg.id == assistantMsgId) {
                            msg.copy(
                                text = e.localizedMessage ?: "AI service encountered an error. Please try again.",
                                isError = true
                            )
                        } else msg
                    }
                }
            } finally {
                _aiGenerating.value = false
            }
        }
    }
}

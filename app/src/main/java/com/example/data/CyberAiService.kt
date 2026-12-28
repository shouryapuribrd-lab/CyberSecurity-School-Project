package com.example.data

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout

private const val TAG = "CyberAiService"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L
private const val HIGH_THINKING_TIMEOUT_MS = 90_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

private const val SYSTEM_PROMPT = """
You are CyberShield AI, a friendly, trustworthy cybersecurity education assistant for students and everyday internet users in India.
Your four core academic areas are:
1. Cybersecurity fundamentals & digital hygiene
2. Security aspects in online communication (E2EE, 2FA, privacy, public Wi-Fi, social engineering)
3. India's cybercrime financial fraud helpline 1930 and the official portal https://cybercrime.gov.in/
4. Digital payment safety (UPI, QR codes, OTP fraud, UPI PIN protection, fake screenshots, screen-sharing scams)

Critical safety rules:
- NEVER ask users for passwords, OTPs, UPI PINs, card numbers, CVVs, or bank account credentials.
- If a user shares sensitive info, warn them immediately not to share secrets and advise resetting credentials.
- Remind users clearly that receiving money via UPI generally does NOT require entering a UPI PIN.
- Remind users that calling 1930 or reporting on cybercrime.gov.in promptly is important, though reporting does NOT guarantee money recovery.
- Keep answers structured, concise, beginner-friendly, and free of harmful exploitation instructions.
- If the user asks in Hindi or selects Hindi language, respond naturally in clear Hindi (with helpful English technical terms in parentheses when useful). Otherwise respond in clear English.
"""

class CyberAiService {
    private val systemInstruction: Content = content {
        text(SYSTEM_PROMPT.trimIndent())
    }

    // Standard fast mode: gemini-4-hydrogen (LOW) with automatic failover to gemini-3.5-flash-lite (MINIMAL)
    private val primaryFastModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-hydrogen",
            systemInstruction = systemInstruction,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.LOW
                }
            }
        )
    }

    private val fallbackFastModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-3.5-flash-lite",
            systemInstruction = systemInstruction,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.MINIMAL
                }
            }
        )
    }

    // High Thinking Mode: gemini-4-carbon with ThinkingLevel.HIGH and NO maxOutputTokens
    private val highThinkingModel: GenerativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = "gemini-4-carbon",
            systemInstruction = systemInstruction,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.HIGH
                }
            }
        )
    }

    private fun isTransientFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { it in message }
        }
        return false
    }

    fun streamReply(
        userPrompt: String,
        history: List<ChatMessage>,
        language: AppLanguage,
        useHighThinking: Boolean,
    ): Flow<String> = flow {
        val languageDirective = if (language == AppLanguage.HI) {
            "[Language preference: Hindi / हिन्दी]"
        } else {
            "[Language preference: English]"
        }
        val contextualPrompt = "$languageDirective\n$userPrompt"

        val chatHistory = history
            .filter { !it.isError && it.text.isNotBlank() }
            .takeLast(12)
            .map { msg ->
                val role = if (msg.isFromUser) "user" else "model"
                content(role) { text(msg.text) }
            }

        if (useHighThinking) {
            withTimeout(HIGH_THINKING_TIMEOUT_MS) {
                val chat = highThinkingModel.startChat(history = chatHistory)
                val accumulated = StringBuilder()
                chat.sendMessageStream(contextualPrompt).collect { chunk ->
                    val delta = chunk.text
                    if (!delta.isNullOrEmpty()) {
                        accumulated.append(delta)
                        emit(accumulated.toString())
                    }
                }
                if (accumulated.isBlank()) {
                    throw IllegalStateException("AI returned an empty response. Please try again.")
                }
            }
        } else {
            val emittedFromPrimary = try {
                var produced = false
                withTimeout(PRIMARY_TIMEOUT_MS) {
                    val chat = primaryFastModel.startChat(history = chatHistory)
                    val accumulated = StringBuilder()
                    chat.sendMessageStream(contextualPrompt).collect { chunk ->
                        val delta = chunk.text
                        if (!delta.isNullOrEmpty()) {
                            produced = true
                            accumulated.append(delta)
                            emit(accumulated.toString())
                        }
                    }
                }
                produced
            } catch (e: TimeoutCancellationException) {
                currentCoroutineContext().ensureActive()
                Log.w(TAG, "Primary fast model timed out; failing over to flash-lite", e)
                false
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                if (!isTransientFailure(e)) throw e
                Log.w(TAG, "Primary fast model transient error; failing over to flash-lite", e)
                false
            }

            if (!emittedFromPrimary) {
                withTimeout(FALLBACK_TIMEOUT_MS) {
                    val chat = fallbackFastModel.startChat(history = chatHistory)
                    val accumulated = StringBuilder()
                    chat.sendMessageStream(contextualPrompt).collect { chunk ->
                        val delta = chunk.text
                        if (!delta.isNullOrEmpty()) {
                            accumulated.append(delta)
                            emit(accumulated.toString())
                        }
                    }
                    if (accumulated.isBlank()) {
                        throw IllegalStateException("AI returned an empty response. Please try again.")
                    }
                }
            }
        }
    }
}

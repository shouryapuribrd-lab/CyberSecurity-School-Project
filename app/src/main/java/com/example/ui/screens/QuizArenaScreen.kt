package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.QuizAttemptRecord
import com.example.data.QuizBank
import com.example.data.QuizLevel
import com.example.data.QuizQuestion
import com.example.ui.components.CyberPill
import com.example.ui.components.CyberScoreRing
import com.example.ui.components.GlassCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.CyberDanger
import com.example.ui.theme.CyberSafe
import com.example.ui.theme.CyberTheme
import com.example.ui.theme.CyberViolet
import com.example.ui.theme.CyberWarning
import com.example.ui.theme.ElectricCyan

@Composable
fun QuizArenaScreen(
    language: AppLanguage,
    attempts: List<QuizAttemptRecord>,
    onFinishQuiz: (level: QuizLevel, score: Int, total: Int, durationSec: Int) -> Unit,
) {
    val isHi = language == AppLanguage.HI

    var activeLevel by remember { mutableStateOf<QuizLevel?>(null) }
    var questions by remember { mutableStateOf<List<QuizQuestion>>(emptyList()) }
    var currentIndex by remember { mutableIntStateOf(0) }
    var selectedOption by remember { mutableStateOf<Int?>(null) }
    var score by remember { mutableIntStateOf(0) }
    var startMs by remember { mutableLongStateOf(0L) }
    var showResult by remember { mutableStateOf(false) }
    var lastDurationSec by remember { mutableIntStateOf(0) }

    fun startQuiz(level: QuizLevel) {
        activeLevel = level
        questions = QuizBank.questionsForLevel(level)
        currentIndex = 0
        selectedOption = null
        score = 0
        startMs = System.currentTimeMillis()
        showResult = false
    }

    if (activeLevel == null) {
        // Level Selection Home
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 100.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                SectionHeader(
                    title = if (isHi) "साइबर सुरक्षा चैलेंज एरिना" else "Challenge Arena",
                    subtitle = if (isHi) "36 मौलिक प्रश्न • 3 कठिनाई स्तर" else "36 original MCQs across 3 randomized levels"
                )
            }

            items(QuizLevel.entries) { level ->
                val accent = when (level) {
                    QuizLevel.BEGINNER -> CyberSafe
                    QuizLevel.INTERMEDIATE -> CyberWarning
                    QuizLevel.ADVANCED -> CyberViolet
                }
                val desc = when (level) {
                    QuizLevel.BEGINNER -> if (isHi) "UPI नियम, 1930 हेल्पलाइन, मजबूत पासवर्ड और मूल सुरक्षा।"
                    else "UPI safety, 1930 helpline, passwords, OTP & safe browsing."
                    QuizLevel.INTERMEDIATE -> if (isHi) "CIA ट्रायड, E2EE, स्मिशिंग, पब्लिक Wi-Fi और हैशिंग।"
                    else "CIA Triad, E2EE, smishing, public Wi-Fi, Base64 & ransomware."
                    QuizLevel.ADVANCED -> if (isHi) "SQL इंजेक्शन, MitM, पासकी, SIM स्वाप और क्रिप्टोग्राफी।"
                    else "SQL injection, MitM, passkeys, SIM swap, UTR & cryptography."
                }
                GlassCard(
                    onClick = { startQuiz(level) },
                    borderColor = accent.copy(alpha = 0.45f),
                    modifier = Modifier.testTag("start_quiz_${level.key}")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            CyberPill("12 QUESTIONS • +${level.pointsPerCorrect} PTS/Q", accent.copy(alpha = 0.2f), accent)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (isHi) level.titleHi else level.titleEn,
                                style = MaterialTheme.typography.headlineSmall,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = desc,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(accent.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Filled.PlayArrow, contentDescription = "Start quiz", tint = accent)
                        }
                    }
                }
            }

            if (attempts.isNotEmpty()) {
                item {
                    SectionHeader(
                        title = if (isHi) "पिछले प्रयास" else "Recent Quiz History",
                        subtitle = "${attempts.size} saved"
                    )
                }
                items(attempts.take(6)) { attempt ->
                    GlassCard {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Filled.History, contentDescription = null, tint = ElectricCyan, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = "${attempt.level.replaceFirstChar { it.uppercase() }} • ${attempt.score}/${attempt.totalQuestions}",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onBackground
                                    )
                                    Text(
                                        text = "${attempt.durationSec}s elapsed",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            CyberPill(
                                text = "${attempt.percentage}%",
                                containerColor = if (attempt.percentage >= 75) CyberTheme.colors.safeContainer else CyberTheme.colors.warningContainer,
                                contentColor = if (attempt.percentage >= 75) CyberSafe else CyberWarning
                            )
                        }
                    }
                }
            }
        }
        return
    }

    val level = activeLevel!!
    if (showResult) {
        val total = questions.size.coerceAtLeast(1)
        val pct = ((score * 100f) / total).toInt()
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(12.dp))
                GlassCard(
                    modifier = Modifier.fillMaxWidth(),
                    borderColor = if (pct >= 75) CyberSafe.copy(alpha = 0.5f) else ElectricCyan.copy(alpha = 0.4f)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            Icons.Filled.EmojiEvents,
                            contentDescription = "Quiz complete",
                            tint = if (pct >= 75) CyberSafe else CyberWarning,
                            modifier = Modifier.size(44.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (isHi) "क्विज़ परिणाम" else "Challenge Complete!",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        CyberScoreRing(score = pct, maxScore = 100, size = 128.dp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text(
                            text = "$score / $total correct • +${score * level.pointsPerCorrect} pts • ${lastDurationSec}s",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = when {
                                pct >= 85 -> if (isHi) "शानदार! आपकी साइबर सुरक्षा समझ उत्कृष्ट है।" else "Outstanding cyber awareness! You're a true Cyber Guardian."
                                pct >= 60 -> if (isHi) "अच्छा प्रयास! और अभ्यास से आप विशेषज्ञ बन सकते हैं।" else "Solid work! Review explanations to push past 85%."
                                else -> if (isHi) "सीखते रहें! मॉड्यूल और लैब देखकर फिर कोशिश करें।" else "Keep practicing! Revisit the Learning Modules and try again."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { activeLevel = null },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier.weight(1f).height(52.dp)
                    ) {
                        Text(if (isHi) "स्तर चुनें" else "All Levels")
                    }
                    Button(
                        onClick = { startQuiz(level) },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan, contentColor = Color(0xFF03141E)),
                        modifier = Modifier.weight(1f).height(52.dp).testTag("retry_quiz_button")
                    ) {
                        Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (isHi) "फिर खेलें" else "Retry", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
        return
    }

    val q = questions[currentIndex]
    val options = if (isHi) q.optionsHi else q.optionsEn
    val progress = (currentIndex + 1).toFloat() / questions.size

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                CyberPill("${if (isHi) level.titleHi else level.titleEn} • ${q.topic}")
                Text(
                    text = "${currentIndex + 1} / ${questions.size} • Score: $score",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.primary
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            LinearProgressIndicator(
                progress = { progress },
                color = ElectricCyan,
                trackColor = MaterialTheme.colorScheme.outlineVariant,
                modifier = Modifier.fillMaxWidth().height(7.dp).clip(RoundedCornerShape(4.dp))
            )
        }

        item {
            GlassCard {
                Text(
                    text = if (isHi) q.questionHi else q.questionEn,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(14.dp))
                options.forEachIndexed { idx, opt ->
                    val answered = selectedOption != null
                    val isSelected = selectedOption == idx
                    val isCorrect = idx == q.correctIndex
                    val border = when {
                        !answered -> MaterialTheme.colorScheme.outlineVariant
                        isCorrect -> CyberSafe
                        isSelected && !isCorrect -> CyberDanger
                        else -> MaterialTheme.colorScheme.outlineVariant
                    }
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (answered && (isCorrect || isSelected)) border.copy(alpha = 0.14f)
                        else MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, border),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable(enabled = !answered) {
                                selectedOption = idx
                                if (idx == q.correctIndex) score++
                            }
                            .testTag("quiz_option_$idx")
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${('A' + idx)}.",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (answered && isCorrect) CyberSafe else MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = opt,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onBackground,
                                modifier = Modifier.weight(1f)
                            )
                            if (answered && isCorrect) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = "Correct", tint = CyberSafe, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }

        if (selectedOption != null) {
            item {
                val isCorrect = selectedOption == q.correctIndex
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = if (isCorrect) CyberTheme.colors.safeContainer else CyberTheme.colors.dangerContainer,
                    border = BorderStroke(1.dp, if (isCorrect) CyberSafe else CyberDanger),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = if (isCorrect) (if (isHi) "बिल्कुल सही!" else "Correct Answer!") else (if (isHi) "सही उत्तर:" else "Explanation:"),
                            style = MaterialTheme.typography.titleSmall,
                            color = if (isCorrect) CyberSafe else CyberDanger,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = if (isHi) q.explanationHi else q.explanationEn,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }
            item {
                Button(
                    onClick = {
                        if (currentIndex + 1 < questions.size) {
                            currentIndex++
                            selectedOption = null
                        } else {
                            val elapsed = ((System.currentTimeMillis() - startMs) / 1000L).toInt().coerceAtLeast(1)
                            lastDurationSec = elapsed
                            showResult = true
                            onFinishQuiz(level, score, questions.size, elapsed)
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan, contentColor = Color(0xFF03141E)),
                    modifier = Modifier.fillMaxWidth().height(52.dp).testTag("quiz_next_button")
                ) {
                    Text(
                        text = if (currentIndex + 1 < questions.size) (if (isHi) "अगला प्रश्न" else "Next Question")
                        else (if (isHi) "परिणाम देखें" else "Finish & Save Score"),
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

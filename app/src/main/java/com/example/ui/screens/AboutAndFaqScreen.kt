package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.AppLanguage
import com.example.data.CyberCurriculum
import com.example.ui.components.CyberPill
import com.example.ui.components.GlassCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.CyberTheme
import com.example.ui.theme.CyberWarning
import com.example.ui.theme.ElectricCyan

@Composable
fun AboutAndFaqScreen(
    language: AppLanguage,
    onBack: () -> Unit,
    onSubmitFeedback: (category: String, subject: String, message: String, rating: Int, onSuccess: () -> Unit) -> Unit,
) {
    BackHandler { onBack() }
    val isHi = language == AppLanguage.HI

    var expandedFaq by remember { mutableIntStateOf(-1) }
    var fbCategory by remember { mutableStateOf("suggestion") }
    var fbSubject by remember { mutableStateOf("") }
    var fbMessage by remember { mutableStateOf("") }
    var fbRating by remember { mutableIntStateOf(5) }
    var fbError by remember { mutableStateOf<String?>(null) }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("about_back_button")) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Spacer(modifier = Modifier.width(4.dp))
                CyberPill("ACADEMIC CS PROJECT")
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "CYBERSHIELD AI",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Text(
                text = if (isHi) "आपकी डिजिटल दुनिया। आपकी सुरक्षा।" else "Your Digital World. Your Protection.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }

        item {
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.School, contentDescription = null, tint = ElectricCyan)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isHi) "परियोजना का उद्देश्य" else "Project Overview & Objectives",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = if (isHi) "साइबर सुरक्षा, ऑनलाइन संचार सुरक्षा, डिजिटल भुगतान (UPI) सुरक्षा और भारत की 1930 साइबर क्राइम हेल्पलाइन के प्रति छात्रों और आम नागरिकों को इंटरैक्टिव ढंग से जागरूक करना।"
                    else "To educate students and everyday internet users on four critical pillars: Cybersecurity Fundamentals, Online Communication Security, Digital Payment (UPI) Safety, and India's 1930 Cybercrime Helpline — through safe interactive labs and AI tutoring.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        item {
            GlassCard {
                Text("Problem Statement", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "Rapid adoption of smartphones and instant UPI payments has made ordinary users prime targets for phishing, QR scams, screen-sharing traps, and weak-password breaches. Static pamphlets rarely build muscle memory — learners need safe hands-on simulation.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text("Architecture & Technologies", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "• UI: Native Kotlin, Jetpack Compose, Material 3, adaptive NavigationBar / NavigationRail\n• State: MVVM with ViewModel & reactive Kotlin Flows\n• Cloud Data: Firebase Firestore Enterprise (zero-trust user-isolated rules) + Google Sign-In\n• AI Tutor: Firebase AI Logic (Gemini 4 Hydrogen fast failover + Gemini 4 Carbon High Thinking Mode)\n• Local Privacy: In-memory Password Analyzer, Caesar/Base64/SHA-256 Crypto Demo",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text("Advantages, Limitations & Future Scope", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "• Advantages: Practical simulators, bilingual EN/HI UI, zero sensitive credential storage, official 1930 guidance.\n• Limitations: Demo ciphers are educational only; reporting to 1930 does not guarantee recovery; AI requires network access.\n• Future Scope: Voice-guided rural safety lessons, classroom leaderboards, more Indian regional languages, and offline quiz packs.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // FAQ Section
        item {
            SectionHeader(
                title = if (isHi) "अक्सर पूछे जाने वाले प्रश्न (FAQ)" else "Help & FAQ",
                subtitle = if (isHi) "मुख्य सुरक्षा प्रश्न" else "Tap any question to expand"
            )
        }

        items(CyberCurriculum.faqs.size) { index ->
            val faq = CyberCurriculum.faqs[index]
            val open = expandedFaq == index
            GlassCard(onClick = { expandedFaq = if (open) -1 else index }) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = if (isHi) faq.questionHi else faq.questionEn,
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = if (open) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                        contentDescription = if (open) "Collapse" else "Expand",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
                AnimatedVisibility(visible = open) {
                    Text(
                        text = if (isHi) faq.answerHi else faq.answerEn,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }

        // Contact & Feedback Form (saved safely to Firestore)
        item {
            SectionHeader(
                title = if (isHi) "प्रतिक्रिया एवं सुझाव" else "Contact & Feedback",
                subtitle = if (isHi) "सुरक्षित रूप से सेव होता है" else "Share project feedback or content suggestions"
            )
            Spacer(modifier = Modifier.height(8.dp))
            GlassCard(borderColor = CyberTheme.colors.glassBorder) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("suggestion", "content", "bug", "general").forEach { cat ->
                        FilterChip(
                            selected = fbCategory == cat,
                            onClick = { fbCategory = cat },
                            label = { Text(cat.replaceFirstChar { it.uppercase() }) }
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = fbSubject,
                    onValueChange = { fbSubject = it; fbError = null },
                    label = { Text(if (isHi) "विषय" else "Subject") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().testTag("feedback_subject_input")
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = fbMessage,
                    onValueChange = { fbMessage = it; fbError = null },
                    label = { Text(if (isHi) "संदेश" else "Message (no passwords or OTPs)") },
                    minLines = 3,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth().testTag("feedback_message_input")
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = if (isHi) "रेटिंग:" else "Rating:",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    (1..5).forEach { star ->
                        IconButton(onClick = { fbRating = star }) {
                            Icon(
                                imageVector = if (star <= fbRating) Icons.Filled.Star else Icons.Outlined.StarBorder,
                                contentDescription = "$star stars",
                                tint = CyberWarning
                            )
                        }
                    }
                }
                if (fbError != null) {
                    Text(
                        text = fbError ?: "",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                }
                Button(
                    onClick = {
                        when {
                            fbSubject.trim().length < 3 -> fbError = "Please enter a subject (at least 3 characters)."
                            fbMessage.trim().length < 5 -> fbError = "Please enter a message (at least 5 characters)."
                            else -> onSubmitFeedback(fbCategory, fbSubject, fbMessage, fbRating) {
                                fbSubject = ""
                                fbMessage = ""
                                fbRating = 5
                            }
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ElectricCyan,
                        contentColor = Color(0xFF03141E)
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("submit_feedback_button")
                ) {
                    Text(if (isHi) "प्रतिक्रिया भेजें" else "Submit Feedback", fontWeight = FontWeight.Bold)
                }
            }
        }

        // Academic Project Credit
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "CYBERSHIELD AI — Individual Academic CS Project",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = "Learn. Detect. Understand. Protect.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}

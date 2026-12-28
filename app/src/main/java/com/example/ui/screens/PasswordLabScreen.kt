package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.core.SecurityLabsEngine
import com.example.ui.components.CyberPill
import com.example.ui.components.GlassCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.CyberDanger
import com.example.ui.theme.CyberSafe
import com.example.ui.theme.CyberTheme
import com.example.ui.theme.CyberViolet
import com.example.ui.theme.CyberWarning
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.JetBrainsMonoFontFamily

@Composable
fun PasswordLabScreen(
    isHi: Boolean,
    onCompleteLab: (String, String, Int) -> Unit,
    onMessage: (String) -> Unit,
) {
    val clipboard = LocalClipboardManager.current
    var password by remember { mutableStateOf("") }
    var visible by remember { mutableStateOf(false) }
    var genLength by remember { mutableIntStateOf(16) }

    val analysis = remember(password) { SecurityLabsEngine.analyzePassword(password) }
    val targetColor = when (analysis.category.level) {
        0 -> MaterialTheme.colorScheme.outlineVariant
        1 -> CyberDanger
        2 -> Color(0xFFF97316)
        3 -> CyberWarning
        4 -> ElectricCyan
        else -> CyberSafe
    }
    val meterColor by animateColorAsState(
        targetValue = targetColor,
        animationSpec = tween(durationMillis = 280),
        label = "pwMeterColor"
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 6.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Header & Local Privacy Notice
        item {
            SectionHeader(
                title = if (isHi) "पासवर्ड सुरक्षा लैब" else "Password Security Lab",
                subtitle = if (isHi) "100% लोकल विश्लेषण • कुछ भी सेव नहीं होता"
                else "Module 1 • Instant local analysis with zero transmission"
            )
            Spacer(modifier = Modifier.height(10.dp))
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = CyberTheme.colors.safeContainer,
                border = BorderStroke(1.dp, CyberSafe.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Security, contentDescription = null, tint = CyberSafe, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isHi) "गोपनीयता गारंटी: आपका पासवर्ड केवल इस फोन की मेमोरी में जांचा जाता है — न सेव होता है, न सर्वर पर जाता है। अपना असली बैंकिंग पासवर्ड कभी न डालें।"
                        else "Local-Only Guarantee: Passwords are analyzed strictly in memory on this device and are never stored, logged, or transmitted. Never enter your real bank password.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }

        // Input & 5-Segment Live Animated Strength Meter
        item {
            GlassCard(borderColor = if (password.isNotEmpty()) meterColor.copy(alpha = 0.55f) else CyberTheme.colors.glassBorder) {
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text(if (isHi) "नमूना पासवर्ड दर्ज करें" else "Type a sample password to test") },
                    visualTransformation = if (visible) VisualTransformation.None else PasswordVisualTransformation(),
                    trailingIcon = {
                        Row {
                            if (password.isNotEmpty()) {
                                IconButton(onClick = { password = "" }, modifier = Modifier.testTag("password_lab_clear")) {
                                    Icon(Icons.Filled.Clear, contentDescription = "Clear password")
                                }
                            }
                            IconButton(onClick = { visible = !visible }, modifier = Modifier.testTag("password_lab_visibility")) {
                                Icon(
                                    imageVector = if (visible) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                    contentDescription = if (visible) "Hide password" else "Show password"
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("password_lab_input")
                )

                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    CyberPill(
                        text = if (isHi) analysis.category.labelHi else analysis.category.labelEn.uppercase(),
                        containerColor = meterColor.copy(alpha = 0.18f),
                        contentColor = if (analysis.category.level == 0) MaterialTheme.colorScheme.onSurfaceVariant else meterColor
                    )
                    Text(
                        text = "${analysis.score} / 100",
                        style = MaterialTheme.typography.titleMedium,
                        color = if (analysis.category.level == 0) MaterialTheme.colorScheme.onSurfaceVariant else meterColor,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                // 5-segment glowing bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    (1..5).forEach { seg ->
                        val active = seg <= analysis.category.level
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(10.dp)
                                .clip(RoundedCornerShape(5.dp))
                                .background(
                                    if (active) meterColor else MaterialTheme.colorScheme.outlineVariant
                                )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                // Entropy & length summary
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    MetricMini("Length", "${analysis.length} chars", MaterialTheme.colorScheme.onBackground)
                    MetricMini("Entropy", "${"%.1f".format(analysis.entropyBits)} bits", ElectricCyan)
                    MetricMini("Diversity", "${listOf(analysis.hasUpper, analysis.hasLower, analysis.hasDigit, analysis.hasSymbol).count { it }}/4", CyberViolet)
                }
            }
        }

        // Fast vs Slow Hash Crack-Time Comparison
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                GlassCard(
                    modifier = Modifier.weight(1f),
                    borderColor = CyberDanger.copy(alpha = 0.30f)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Speed, contentDescription = null, tint = CyberDanger, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Fast Hash", style = MaterialTheme.typography.labelSmall, color = CyberDanger)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = analysis.fastHashCrackEstimate,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isHi) "10B अनुमान/सेकंड (डेमो)" else "10B guesses/sec (demo)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                GlassCard(
                    modifier = Modifier.weight(1f),
                    borderColor = CyberSafe.copy(alpha = 0.30f)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Filled.Security, contentDescription = null, tint = CyberSafe, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Argon2id / bcrypt", style = MaterialTheme.typography.labelSmall, color = CyberSafe)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = analysis.slowHashCrackEstimate,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isHi) "10K अनुमान/सेकंड (डेमो)" else "10K guesses/sec (demo)",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Character Breakdown Pills
        item {
            GlassCard {
                Text(
                    text = if (isHi) "चरित्र विविधता विवरण" else "Character Composition",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CharStatChip("UPPER (A–Z)", analysis.upperCount, analysis.hasUpper, Modifier.weight(1f))
                    CharStatChip("lower (a–z)", analysis.lowerCount, analysis.hasLower, Modifier.weight(1f))
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    CharStatChip("Digits (0–9)", analysis.digitCount, analysis.hasDigit, Modifier.weight(1f))
                    CharStatChip("Symbols (!@#)", analysis.symbolCount, analysis.hasSymbol, Modifier.weight(1f))
                }
            }
        }

        // Instant Detected Pattern Warnings
        item {
            val warnings = if (isHi) analysis.detectedWarningsHi else analysis.detectedWarningsEn
            AnimatedVisibility(visible = warnings.isNotEmpty()) {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = CyberTheme.colors.dangerContainer,
                    border = BorderStroke(1.dp, CyberDanger.copy(alpha = 0.5f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Warning, contentDescription = null, tint = CyberDanger, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isHi) "पहचाने गए कमजोर पैटर्न" else "Weak Patterns Detected",
                                style = MaterialTheme.typography.titleSmall,
                                color = CyberDanger,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        warnings.forEach { w ->
                            Text("• $w", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground, modifier = Modifier.padding(vertical = 2.dp))
                        }
                    }
                }
            }
        }

        // Instant Improvement Feedback
        item {
            GlassCard {
                Text(
                    text = if (isHi) "तुरंत सुधार सुझाव" else "Instant Security Feedback",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                val tips = if (isHi) analysis.suggestionsHi else analysis.suggestionsEn
                tips.forEach { tip ->
                    Row(modifier = Modifier.padding(vertical = 3.dp), verticalAlignment = Alignment.Top) {
                        Text("•", color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(tip, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground)
                    }
                }
            }
        }

        // Safe Local Password / Passphrase Generator
        item {
            GlassCard(borderColor = CyberViolet.copy(alpha = 0.4f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = CyberViolet, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isHi) "लोकल मजबूत पासवर्ड जनरेटर" else "Local Strong Password Generator",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (isHi) "SecureRandom से तुरंत डेमो पासवर्ड बनाएं और ऊपर टेस्ट करें।"
                    else "Uses on-device SecureRandom — never leaves your phone.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Length: $genLength characters",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary
                )
                Slider(
                    value = genLength.toFloat(),
                    onValueChange = { genLength = it.toInt().coerceIn(12, 24) },
                    valueRange = 12f..24f
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            password = SecurityLabsEngine.generateRandomPassword(genLength)
                            visible = true
                        },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CyberViolet, contentColor = Color.White),
                        modifier = Modifier.weight(1f).height(48.dp).testTag("generate_random_password")
                    ) {
                        Text(if (isHi) "रैंडम बनाएं" else "Random", fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = {
                            password = SecurityLabsEngine.generatePassphrase()
                            visible = true
                        },
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, ElectricCyan),
                        modifier = Modifier.weight(1f).height(48.dp).testTag("generate_passphrase")
                    ) {
                        Text(if (isHi) "पासफ़्रेज़" else "Passphrase", color = ElectricCyan, fontWeight = FontWeight.Bold)
                    }
                }
                if (password.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = {
                            clipboard.setText(AnnotatedString(password))
                            onMessage("Copied sample password locally.")
                        },
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) {
                        Icon(Icons.Filled.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(if (isHi) "क्लिपबोर्ड पर कॉपी करें" else "Copy Demo Password")
                    }
                }
            }
        }

        // Password Reuse Education
        item {
            GlassCard(borderColor = CyberWarning.copy(alpha = 0.35f)) {
                Text(
                    text = if (isHi) "पासवर्ड दोबारा उपयोग का खतरा (Credential Stuffing)" else "Why Password Reuse Is Risky",
                    style = MaterialTheme.typography.titleMedium,
                    color = CyberWarning
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (isHi) "जब किसी एक वेबसाइट का डेटा लीक होता है, तो हमलावर उसी ईमेल-पासवर्ड को आपके ईमेल, बैंकिंग और सोशल मीडिया खातों में स्वचालित रूप से आज़माते हैं। हमेशा हर खाते के लिए अलग पासफ़्रेज़ और 2FA रखें।"
                    else "When one shopping or forum site is breached, attackers run automated credential-stuffing bots testing that exact email and password on banks, email, and social accounts. Use a unique passphrase per account plus 2FA.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Claim Lab Credit
        if (analysis.score >= 70) {
            item {
                Button(
                    onClick = { onCompleteLab("password_lab", "Password Security Lab", 50) },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CyberSafe, contentColor = Color(0xFF02140D)),
                    modifier = Modifier.fillMaxWidth().height(52.dp).testTag("complete_password_lab")
                ) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (isHi) "पासवर्ड रक्षक बैज पाएं (+50 अंक)" else "Claim Password Guardian (+50 pts)", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun MetricMini(label: String, value: String, color: Color) {
    Column {
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, fontFamily = JetBrainsMonoFontFamily, style = MaterialTheme.typography.titleSmall, color = color, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun CharStatChip(label: String, count: Int, passed: Boolean, modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = if (passed) CyberTheme.colors.safeContainer else MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, if (passed) CyberSafe.copy(alpha = 0.7f) else MaterialTheme.colorScheme.outlineVariant)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = (if (passed) "✓ " else "○ ") + label,
                style = MaterialTheme.typography.labelSmall,
                color = if (passed) CyberSafe else MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = count.toString(),
                fontFamily = JetBrainsMonoFontFamily,
                style = MaterialTheme.typography.labelMedium,
                color = if (passed) CyberSafe else MaterialTheme.colorScheme.onSurfaceVariant,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

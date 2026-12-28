package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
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
import com.example.data.CyberScenarios
import com.example.data.DetailedPhishingScenario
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
fun PhishingLabScreen(
    isHi: Boolean,
    onCompleteLab: (String, String, Int) -> Unit,
    onMessage: (String) -> Unit,
) {
    var channelFilter by remember { mutableStateOf("All") } // All, Email, SMS
    val userVerdicts = remember { mutableStateMapOf<String, Boolean>() } // id -> flagged as phishing?
    val userSelectedClues = remember { mutableStateMapOf<String, Set<String>>() }

    val allScenarios = CyberScenarios.detailedPhishingScenarios
    val filtered = remember(channelFilter) {
        if (channelFilter == "All") allScenarios
        else allScenarios.filter { it.channel.equals(channelFilter, ignoreCase = true) }
    }

    val answeredCount = userVerdicts.size
    val correctCount = allScenarios.count { userVerdicts[it.id] == it.isPhishing }
    val accuracyPct = if (answeredCount == 0) 0 else ((correctCount * 100f) / answeredCount).toInt()
    val totalFlagsHit = allScenarios.sumOf { sc ->
        val picked = userSelectedClues[sc.id].orEmpty()
        picked.intersect(sc.correctClueIds).size
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 6.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionHeader(
                title = if (isHi) "फिशिंग डिटेक्शन लैब" else "Phishing Detection Lab",
                subtitle = if (isHi) "Module 2 • ईमेल व SMS थ्रेट विश्लेषण"
                else "Module 2 • Inspect clues in fictional emails & SMS",
                actionLabel = if (answeredCount > 0) (if (isHi) "रीसेट" else "Reset") else null,
                onAction = {
                    userVerdicts.clear()
                    userSelectedClues.clear()
                }
            )
        }

        // Live Scoreboard Card
        item {
            GlassCard(borderColor = ElectricCyan.copy(alpha = 0.35f)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    ScoreBlock("Analyzed", "$answeredCount / ${allScenarios.size}", ElectricCyan)
                    ScoreBlock("Accuracy", "$accuracyPct%", if (accuracyPct >= 75) CyberSafe else CyberWarning)
                    ScoreBlock("Clues Found", "$totalFlagsHit", CyberViolet)
                }
                Spacer(modifier = Modifier.height(10.dp))
                LinearProgressIndicator(
                    progress = { (answeredCount.toFloat() / allScenarios.size).coerceIn(0f, 1f) },
                    color = ElectricCyan,
                    trackColor = MaterialTheme.colorScheme.outlineVariant,
                    modifier = Modifier.fillMaxWidth().height(7.dp).clip(RoundedCornerShape(4.dp))
                )
            }
        }

        // Channel Filters
        item {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    "All" to "All (${allScenarios.size})",
                    "Email" to "Email (${allScenarios.count { it.channel == "Email" }})",
                    "SMS" to "SMS (${allScenarios.count { it.channel == "SMS" }})"
                ).forEach { (key, label) ->
                    FilterChip(
                        selected = channelFilter == key,
                        onClick = { channelFilter = key },
                        label = { Text(label) },
                        modifier = Modifier.testTag("phishing_filter_${key.lowercase()}")
                    )
                }
            }
        }

        // Scenario Cards with Realistic Email / SMS Chrome + Clue Spotter
        itemsIndexed(filtered, key = { _, s -> s.id }) { idx, scenario ->
            PhishingScenarioCard(
                index = idx + 1,
                scenario = scenario,
                isHi = isHi,
                selectedClues = userSelectedClues[scenario.id].orEmpty(),
                userVerdict = userVerdicts[scenario.id],
                onToggleClue = { clueId ->
                    val current = userSelectedClues[scenario.id].orEmpty()
                    userSelectedClues[scenario.id] = if (clueId in current) current - clueId else current + clueId
                },
                onClassify = { isPhish -> userVerdicts[scenario.id] = isPhish },
                onTapDemoLink = {
                    onMessage("Safe Lab Notice: Demo link only — never tap suspicious links in real messages!")
                }
            )
        }

        // Interactive URL Domain Anatomy Mini-Inspector
        item {
            GlassCard(borderColor = CyberWarning.copy(alpha = 0.4f)) {
                Text(
                    text = if (isHi) "URL डोमेन पहचान ट्रिक" else "How to Read a Suspicious URL",
                    style = MaterialTheme.typography.titleMedium,
                    color = CyberWarning
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (isHi) "हमेशा पहले सिंगल `/` से पहले दाईं से बाईं ओर असली डोमेन पढ़ें:"
                    else "Always read the real registrable domain right before the first single slash `/`:",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = CyberTheme.colors.dangerContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(
                            text = "http://mybank.com.verify-login.example/otp",
                            fontFamily = JetBrainsMonoFontFamily,
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberDanger
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Fake owner: verify-login.example (mybank.com is only a trick subdomain!)",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = CyberTheme.colors.safeContainer,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(10.dp)) {
                        Text(
                            text = "https://cybercrime.gov.in/",
                            fontFamily = JetBrainsMonoFontFamily,
                            style = MaterialTheme.typography.bodySmall,
                            color = CyberSafe
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Official Government of India domain ending in .gov.in",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }
        }

        // Complete Lab CTA
        if (answeredCount == allScenarios.size) {
            item {
                Button(
                    onClick = { onCompleteLab("phishing_lab", "Phishing Detection Lab", 60) },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CyberSafe, contentColor = Color(0xFF02140D)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .testTag("complete_phishing_lab")
                ) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isHi) "फिशिंग डिटेक्टर बैज पाएं (+60 अंक)" else "Claim Phish Spotter (+60 pts • $accuracyPct%)",
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedButton(
                    onClick = {
                        userVerdicts.clear()
                        userSelectedClues.clear()
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (isHi) "सभी फिर से जांचें" else "Retry All Scenarios")
                }
            }
        }
    }
}

@Composable
private fun PhishingScenarioCard(
    index: Int,
    scenario: DetailedPhishingScenario,
    isHi: Boolean,
    selectedClues: Set<String>,
    userVerdict: Boolean?,
    onToggleClue: (String) -> Unit,
    onClassify: (Boolean) -> Unit,
    onTapDemoLink: () -> Unit,
) {
    val revealed = userVerdict != null
    val isCorrect = userVerdict == scenario.isPhishing
    val isEmail = scenario.channel == "Email"
    val replyMismatch = scenario.replyTo != null && scenario.replyTo != scenario.sender

    GlassCard(
        borderColor = when {
            !revealed -> CyberTheme.colors.glassBorder
            isCorrect -> CyberSafe.copy(alpha = 0.6f)
            else -> CyberDanger.copy(alpha = 0.6f)
        }
    ) {
        // Header Row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(if (isEmail) ElectricCyan.copy(alpha = 0.18f) else CyberViolet.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = if (isEmail) Icons.Filled.Email else Icons.Filled.Sms,
                        contentDescription = scenario.channel,
                        tint = if (isEmail) ElectricCyan else CyberViolet,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                CyberPill(
                    text = "${scenario.channel.uppercase()} #$index • ${scenario.timestampLabel}",
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                    contentColor = MaterialTheme.colorScheme.onBackground
                )
            }
            if (revealed) {
                CyberPill(
                    text = if (isCorrect) (if (isHi) "सही" else "CORRECT") else (if (isHi) "गलत" else "MISSED"),
                    containerColor = if (isCorrect) CyberTheme.colors.safeContainer else CyberTheme.colors.dangerContainer,
                    contentColor = if (isCorrect) CyberSafe else CyberDanger
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Simulated Email / SMS Message Container
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "From: ${scenario.sender}",
                    fontFamily = JetBrainsMonoFontFamily,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (revealed && "sender" in scenario.correctClueIds) CyberDanger else MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (scenario.replyTo != null) {
                    Text(
                        text = "Reply-To: ${scenario.replyTo}" + if (revealed && replyMismatch) "  ⚠ MISMATCH" else "",
                        fontFamily = JetBrainsMonoFontFamily,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (revealed && replyMismatch) CyberDanger else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = scenario.subject,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = scenario.body,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )

                if (scenario.suspiciousUrl != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (revealed && scenario.isPhishing) CyberTheme.colors.dangerContainer else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(8.dp))
                            .clickable(onClick = onTapDemoLink)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Filled.Link,
                                contentDescription = "Demo link",
                                tint = if (revealed && scenario.isPhishing) CyberDanger else ElectricCyan,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = scenario.suspiciousUrl,
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.bodySmall,
                                color = if (revealed && scenario.isPhishing) CyberDanger else ElectricCyan
                            )
                        }
                    }
                }

                if (scenario.attachmentName != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = CyberTheme.colors.warningContainer,
                        border = BorderStroke(1.dp, CyberWarning.copy(alpha = 0.45f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Filled.AttachFile, contentDescription = null, tint = CyberWarning, modifier = Modifier.size(15.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Attachment (demo): ${scenario.attachmentName}",
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.labelSmall,
                                color = CyberWarning
                            )
                        }
                    }
                }
            }
        }

        // Interactive Red-Flag Clue Spotter
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = if (isHi) "संदिग्ध संकेत चुनें (वैकल्पिक):" else "Spot warning clues in this message:",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            CyberScenarios.threatClues.forEach { clue ->
                val isPicked = clue.id in selectedClues
                val isActual = clue.id in scenario.correctClueIds
                val chipBorder = when {
                    !revealed && isPicked -> ElectricCyan
                    revealed && isPicked && isActual -> CyberSafe
                    revealed && !isPicked && isActual -> CyberWarning
                    revealed && isPicked && !isActual -> CyberDanger
                    else -> MaterialTheme.colorScheme.outlineVariant
                }
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (isPicked || (revealed && isActual)) chipBorder.copy(alpha = 0.14f) else Color.Transparent,
                    border = BorderStroke(1.dp, chipBorder),
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .clickable(enabled = !revealed) { onToggleClue(clue.id) }
                ) {
                    Text(
                        text = (when {
                            revealed && isPicked && isActual -> "✓ "
                            revealed && !isPicked && isActual -> "! "
                            revealed && isPicked && !isActual -> "✗ "
                            else -> ""
                        }) + (if (isHi) clue.labelHi else clue.labelEn),
                        style = MaterialTheme.typography.labelSmall,
                        color = if (revealed || isPicked) chipBorder else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 10.dp)
                    )
                }
            }
        }

        // Verdict Action Buttons
        Spacer(modifier = Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = { onClassify(true) },
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, if (userVerdict == true) CyberDanger else MaterialTheme.colorScheme.outline),
                modifier = Modifier.weight(1f).height(48.dp).testTag("phish_btn_${scenario.id}_phish")
            ) {
                Icon(Icons.Filled.Warning, contentDescription = null, tint = CyberDanger, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(if (isHi) "फिशिंग / ठगी" else "Phishing", color = CyberDanger, fontWeight = FontWeight.Bold)
            }
            OutlinedButton(
                onClick = { onClassify(false) },
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, if (userVerdict == false) CyberSafe else MaterialTheme.colorScheme.outline),
                modifier = Modifier.weight(1f).height(48.dp).testTag("phish_btn_${scenario.id}_safe")
            ) {
                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = CyberSafe, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(if (isHi) "सुरक्षित संदेश" else "Legitimate", color = CyberSafe, fontWeight = FontWeight.Bold)
            }
        }

        // Instant Explanation Reveal
        AnimatedVisibility(visible = revealed) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                modifier = Modifier.fillMaxWidth().padding(top = 10.dp)
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = if (scenario.isPhishing) "THREAT ANALYSIS: PHISHING / SCAM" else "THREAT ANALYSIS: LEGITIMATE STYLE",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (scenario.isPhishing) CyberDanger else CyberSafe,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (isHi) scenario.explanationHi else scenario.explanationEn,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    val points = if (isHi) scenario.analysisPointsHi else scenario.analysisPointsEn
                    points.forEach { pt ->
                        Text("• $pt", style = MaterialTheme.typography.bodySmall, color = if (scenario.isPhishing) CyberWarning else CyberSafe)
                    }
                }
            }
        }
    }
}

@Composable
private fun ScoreBlock(label: String, value: String, accent: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.titleLarge, color = accent, fontWeight = FontWeight.Bold)
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

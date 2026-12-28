package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MarkEmailUnread
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.PhoneInTalk
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.AppLanguage
import com.example.data.CyberCurriculum
import com.example.data.LearningActivityRecord
import com.example.data.QuizAttemptRecord
import com.example.data.UserProfile
import com.example.ui.components.BadgeIconTile
import com.example.ui.components.CyberPill
import com.example.ui.components.CyberScoreRing
import com.example.ui.components.GlassCard
import com.example.ui.components.MetricStatChip
import com.example.ui.components.SectionHeader
import com.example.ui.theme.CyberBlue
import com.example.ui.theme.CyberDanger
import com.example.ui.theme.CyberSafe
import com.example.ui.theme.CyberTheme
import com.example.ui.theme.CyberViolet
import com.example.ui.theme.CyberWarning
import com.example.ui.theme.ElectricCyan
import java.util.Calendar

@Composable
fun DashboardScreen(
    profile: UserProfile,
    activities: List<LearningActivityRecord>,
    quizAttempts: List<QuizAttemptRecord>,
    language: AppLanguage,
    onOpenLearn: (String?) -> Unit,
    onOpenLab: (String) -> Unit,
    onOpenArena: () -> Unit,
    onOpenAi: () -> Unit,
    onOpenEmergency: () -> Unit,
    onOpenAbout: () -> Unit,
) {
    val isHi = language == AppLanguage.HI
    val dayIndex = remember {
        Calendar.getInstance().get(Calendar.DAY_OF_YEAR) % CyberCurriculum.dailyTips.size
    }
    val dailyTip = CyberCurriculum.dailyTips[dayIndex]
    val completedModules = profile.completedModuleIds.size
    val totalModules = CyberCurriculum.modules.size
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_cyber_hero_1798434596046)
    } else null

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Hero Welcome & Cyber Safety Score Card
        item {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, CyberTheme.colors.glassBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(modifier = Modifier.fillMaxWidth()) {
                    AsyncImage(
                        model = R.drawable.img_cyber_hero_1798434596046,
                        contentDescription = "CyberShield protection artwork",
                        placeholder = previewPainter,
                        error = previewPainter,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp)
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(210.dp)
                            .background(
                                Brush.horizontalGradient(
                                    listOf(
                                        Color(0xF0060B18),
                                        Color(0xCC060B18),
                                        Color(0x66060B18)
                                    )
                                )
                            )
                    )
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(18.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            CyberPill(
                                text = if (isHi) "आपकी डिजिटल ढाल" else "YOUR LEARNING SCORE",
                                containerColor = ElectricCyan.copy(alpha = 0.22f),
                                contentColor = ElectricCyan
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = if (isHi) "नमस्ते, ${profile.displayName.substringBefore(' ')}"
                                else "Hi, ${profile.displayName.substringBefore(' ')}",
                                style = MaterialTheme.typography.headlineLarge,
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (isHi) "सीखें • पहचानें • समझें • सुरक्षित रहें"
                                else "Learn. Detect. Understand. Protect.",
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFCBD5E1)
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            LinearProgressIndicator(
                                progress = { (completedModules.toFloat() / totalModules).coerceIn(0f, 1f) },
                                color = ElectricCyan,
                                trackColor = Color.White.copy(alpha = 0.18f),
                                modifier = Modifier
                                    .fillMaxWidth(0.9f)
                                    .height(7.dp)
                                    .clip(RoundedCornerShape(4.dp))
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = if (isHi) "$completedModules / $totalModules मॉड्यूल पूर्ण"
                                else "$completedModules / $totalModules modules completed",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFE2E8F0)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        CyberScoreRing(
                            score = profile.totalScore.toInt(),
                            maxScore = 1000,
                            size = 106.dp
                        )
                    }
                }
            }
        }

        // 2. Quick Stats Row (explicitly labeled as personal user data)
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                MetricStatChip(
                    label = if (isHi) "मॉड्यूल" else "Modules",
                    value = "$completedModules/$totalModules",
                    accent = ElectricCyan,
                    modifier = Modifier.weight(1f)
                )
                MetricStatChip(
                    label = if (isHi) "सर्वश्रेष्ठ क्विज़" else "Best Quiz",
                    value = "${profile.bestQuizPercent}%",
                    accent = CyberSafe,
                    modifier = Modifier.weight(1f)
                )
                MetricStatChip(
                    label = if (isHi) "बैज" else "Badges",
                    value = "${profile.unlockedBadgeIds.size}/${CyberCurriculum.badges.size}",
                    accent = CyberViolet,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // 3. Emergency 1930 Banner
        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = CyberTheme.colors.dangerContainer,
                border = BorderStroke(1.dp, CyberDanger.copy(alpha = 0.45f)),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .clickable(onClick = onOpenEmergency)
                    .testTag("dashboard_1930_card")
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(CyberDanger.copy(alpha = 0.22f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.PhoneInTalk,
                            contentDescription = "Helpline 1930",
                            tint = CyberDanger,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isHi) "साइबर फ्रॉड हेल्पलाइन: 1930" else "Emergency Cyber Helpline: 1930",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (isHi) "UPI/वित्तीय ठगी होने पर तुरंत 1930 पर कॉल करें और cybercrime.gov.in पर रिपोर्ट करें।"
                            else "Report financial cyber fraud promptly. Official portal: cybercrime.gov.in",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 2
                        )
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Open 1930 guide",
                        tint = CyberDanger
                    )
                }
            }
        }

        // 4. Quick Security Tools Grid
        item {
            SectionHeader(
                title = if (isHi) "त्वरित सुरक्षा टूल्स" else "Security Labs & Tools",
                subtitle = if (isHi) "इंटरैक्टिव सुरक्षित अभ्यास" else "Hands-on safe simulators",
                modifier = Modifier.padding(top = 4.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickToolCard(
                    title = if (isHi) "पासवर्ड लैब" else "Password Lab",
                    subtitle = if (isHi) "लोकल जांच" else "100% Local",
                    icon = Icons.Filled.Lock,
                    accent = ElectricCyan,
                    onClick = { onOpenLab("password") },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("quick_password_lab")
                )
                QuickToolCard(
                    title = if (isHi) "फिशिंग लैब" else "Phishing Lab",
                    subtitle = if (isHi) "8 परिदृश्य" else "8 Scenarios",
                    icon = Icons.Filled.MarkEmailUnread,
                    accent = CyberWarning,
                    onClick = { onOpenLab("phishing") },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("quick_phishing_lab")
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                QuickToolCard(
                    title = if (isHi) "UPI सुरक्षा" else "UPI Safety",
                    subtitle = if (isHi) "QR व OTP" else "QR & OTP Sim",
                    icon = Icons.Filled.Payment,
                    accent = CyberSafe,
                    onClick = { onOpenLab("payment") },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("quick_payment_lab")
                )
                QuickToolCard(
                    title = if (isHi) "एन्क्रिप्शन" else "Crypto Lab",
                    subtitle = if (isHi) "डेमो लैब" else "Caesar/Base64",
                    icon = Icons.Filled.Code,
                    accent = CyberViolet,
                    onClick = { onOpenLab("crypto") },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("quick_crypto_lab")
                )
            }
        }

        // 5. Daily Cyber Safety Tip
        item {
            GlassCard(borderColor = CyberWarning.copy(alpha = 0.35f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Lightbulb,
                        contentDescription = "Daily tip",
                        tint = CyberWarning,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isHi) "आज का सुरक्षा सुझाव • ${dailyTip.categoryHi}"
                        else "DAILY SAFETY TIP • ${dailyTip.categoryEn.uppercase()}",
                        style = MaterialTheme.typography.labelSmall,
                        color = CyberWarning
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = if (isHi) dailyTip.tipHi else dailyTip.tipEn,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        // 6. Quiz Performance Chart (strictly real user attempts)
        item {
            GlassCard {
                SectionHeader(
                    title = if (isHi) "क्विज़ प्रदर्शन ग्राफ" else "Quiz Performance Trend",
                    subtitle = if (isHi) "आपके वास्तविक प्रयास (${quizAttempts.size})"
                    else "Your recorded quiz attempts (${quizAttempts.size})",
                    actionLabel = if (isHi) "खेलें" else "Play Arena",
                    onAction = onOpenArena
                )
                Spacer(modifier = Modifier.height(14.dp))
                if (quizAttempts.isEmpty()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(110.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(MaterialTheme.colorScheme.surfaceContainerLow),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                Icons.Filled.EmojiEvents,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(28.dp)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = if (isHi) "अपना पहला क्विज़ पूरा करें!" else "Complete your first Arena quiz to see your trend.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                } else {
                    val chartBars = quizAttempts.take(8).reversed()
                    QuizTrendBarChart(
                        percentages = chartBars.map { it.percentage.toInt() },
                        labels = chartBars.map { it.level.take(3).uppercase() },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                    )
                }
            }
        }

        // 7. Recommended Next Module
        item {
            val nextModule = CyberCurriculum.modules.firstOrNull { it.id !in profile.completedModuleIds }
                ?: CyberCurriculum.modules.first()
            SectionHeader(
                title = if (isHi) "अनुशंसित पाठ" else "Recommended Lesson",
                actionLabel = if (isHi) "सभी देखें" else "View All",
                onAction = { onOpenLearn(null) }
            )
            Spacer(modifier = Modifier.height(8.dp))
            GlassCard(onClick = { onOpenLearn(nextModule.id) }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CyberPill(nextModule.accentTag)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "${nextModule.durationMin} min • +${nextModule.points} pts",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = if (isHi) nextModule.titleHi else nextModule.titleEn,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isHi) nextModule.subtitleHi else nextModule.subtitleEn,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // 8. Badges Carousel
        item {
            SectionHeader(
                title = if (isHi) "उपलब्धि बैज" else "Achievement Badges",
                subtitle = "${profile.unlockedBadgeIds.size} / ${CyberCurriculum.badges.size} unlocked"
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                CyberCurriculum.badges.forEach { badge ->
                    val unlocked = badge.id in profile.unlockedBadgeIds
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainer,
                        border = BorderStroke(
                            1.dp,
                            if (unlocked) ElectricCyan.copy(alpha = 0.4f) else MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier.width(122.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            BadgeIconTile(iconKey = badge.iconKey, unlocked = unlocked)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = if (isHi) badge.titleHi else badge.titleEn,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (unlocked) MaterialTheme.colorScheme.onBackground
                                else MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = if (unlocked) (if (isHi) "अनलॉक" else "Unlocked") else (if (isHi) "लॉक" else "Locked"),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (unlocked) CyberSafe else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                            )
                        }
                    }
                }
            }
        }

        // 9. Recent Learning Activity
        item {
            SectionHeader(
                title = if (isHi) "हाल की गतिविधियाँ" else "Recent Activity",
                subtitle = if (isHi) "आपका वास्तविक लर्निंग लॉग" else "Your saved progress log"
            )
            Spacer(modifier = Modifier.height(8.dp))
            GlassCard {
                if (activities.isEmpty()) {
                    Text(
                        text = if (isHi) "अभी कोई गतिविधि नहीं है। एक मॉड्यूल या लैब शुरू करें!"
                        else "No activity logged yet. Complete a module, lab, or quiz to start tracking.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                } else {
                    activities.take(5).forEachIndexed { idx, act ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Filled.CheckCircle,
                                contentDescription = null,
                                tint = ElectricCyan,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = act.title,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f)
                            )
                            if (act.scoreDelta > 0) {
                                CyberPill(
                                    text = "+${act.scoreDelta}",
                                    containerColor = CyberTheme.colors.safeContainer,
                                    contentColor = CyberSafe
                                )
                            }
                        }
                        if (idx < minOf(activities.size, 5) - 1) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(1.dp)
                                    .background(MaterialTheme.colorScheme.outlineVariant)
                            )
                        }
                    }
                }
            }
        }

        // 10. Ask AI & About Project Footer CTA
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onOpenAi,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CyberViolet,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .testTag("dashboard_ask_ai_button")
                ) {
                    Icon(Icons.Filled.Psychology, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(if (isHi) "AI से पूछें" else "Ask AI Tutor", maxLines = 1)
                }
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, CyberTheme.colors.glassBorder),
                    modifier = Modifier
                        .weight(1f)
                        .height(50.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .clickable(onClick = onOpenAbout)
                        .testTag("dashboard_about_button")
                ) {
                    Row(
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Filled.Shield,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isHi) "प्रोजेक्ट विवरण" else "About & FAQ",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun QuickToolCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    GlassCard(
        onClick = onClick,
        borderColor = accent.copy(alpha = 0.35f),
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(accent.copy(alpha = 0.16f)),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = icon, contentDescription = title, tint = accent, modifier = Modifier.size(22.dp))
        }
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            maxLines = 1
        )
    }
}

@Composable
private fun QuizTrendBarChart(
    percentages: List<Int>,
    labels: List<String>,
    modifier: Modifier = Modifier
) {
    val gridColor = MaterialTheme.colorScheme.outlineVariant
    val primary = MaterialTheme.colorScheme.primary
    val secondary = CyberBlue
    Column(modifier = modifier) {
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            val count = percentages.size.coerceAtLeast(1)
            val gap = 14.dp.toPx()
            val barWidth = ((size.width - gap * (count + 1)) / count).coerceAtLeast(12f)
            // subtle horizontal guide lines
            for (step in listOf(0.25f, 0.5f, 0.75f, 1f)) {
                val y = size.height * (1f - step)
                drawLine(
                    color = gridColor,
                    start = Offset(0f, y),
                    end = Offset(size.width, y),
                    strokeWidth = 1.dp.toPx()
                )
            }
            percentages.forEachIndexed { i, pct ->
                val ratio = (pct / 100f).coerceIn(0.05f, 1f)
                val barHeight = size.height * ratio
                val left = gap + i * (barWidth + gap)
                drawRoundRect(
                    brush = Brush.verticalGradient(listOf(primary, secondary)),
                    topLeft = Offset(left, size.height - barHeight),
                    size = Size(barWidth, barHeight),
                    cornerRadius = CornerRadius(6.dp.toPx(), 6.dp.toPx())
                )
            }
        }
        Spacer(modifier = Modifier.height(6.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            percentages.forEachIndexed { i, pct ->
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "$pct%",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = labels.getOrElse(i) { "" },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

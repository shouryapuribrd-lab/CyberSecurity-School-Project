package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.AppLanguage
import com.example.data.CyberCurriculum
import com.example.data.LearningModule
import com.example.data.UserProfile
import com.example.ui.components.CyberPill
import com.example.ui.components.GlassCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.CyberSafe
import com.example.ui.theme.CyberTheme
import com.example.ui.theme.ElectricCyan

@Composable
fun LearnScreen(
    profile: UserProfile,
    language: AppLanguage,
    selectedModuleId: String?,
    onSelectModule: (String?) -> Unit,
    onCompleteModule: (LearningModule) -> Unit,
    onOpenEmergency: () -> Unit,
) {
    val selectedModule = remember(selectedModuleId) {
        CyberCurriculum.modules.firstOrNull { it.id == selectedModuleId }
    }

    if (selectedModule != null) {
        BackHandler { onSelectModule(null) }
        ModuleDetailScreen(
            module = selectedModule,
            completed = selectedModule.id in profile.completedModuleIds,
            language = language,
            onBack = { onSelectModule(null) },
            onComplete = { onCompleteModule(selectedModule) },
            onOpenEmergency = onOpenEmergency
        )
        return
    }

    val isHi = language == AppLanguage.HI
    var searchQuery by remember { mutableStateOf("") }
    val filteredModules = remember(searchQuery, isHi) {
        val q = searchQuery.trim().lowercase()
        if (q.isEmpty()) CyberCurriculum.modules
        else CyberCurriculum.modules.filter { m ->
            m.titleEn.lowercase().contains(q) ||
                m.titleHi.lowercase().contains(q) ||
                m.subtitleEn.lowercase().contains(q) ||
                m.accentTag.lowercase().contains(q)
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionHeader(
                title = if (isHi) "साइबर सुरक्षा पाठ" else "Learning Academy",
                subtitle = if (isHi) "4 मुख्य विषय और सुरक्षा कौशल" else "4 core academic topics + hands-on knowledge"
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = { Text(if (isHi) "विषय खोजें..." else "Search modules, UPI, 1930, encryption...") },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = "Search modules") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("learn_search_input")
            )
        }

        items(filteredModules, key = { it.id }) { module ->
            val done = module.id in profile.completedModuleIds
            GlassCard(
                onClick = { onSelectModule(module.id) },
                borderColor = if (done) CyberSafe.copy(alpha = 0.45f) else CyberTheme.colors.glassBorder,
                modifier = Modifier.testTag("module_card_${module.id}")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    CyberPill(
                        text = "${if (isHi) module.categoryHi else module.categoryEn} • ${module.accentTag}",
                        containerColor = if (done) CyberTheme.colors.safeContainer else MaterialTheme.colorScheme.primaryContainer,
                        contentColor = if (done) CyberSafe else MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    if (done) {
                        Icon(
                            imageVector = Icons.Filled.CheckCircle,
                            contentDescription = "Completed",
                            tint = CyberSafe,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = if (isHi) module.titleHi else module.titleEn,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isHi) module.subtitleHi else module.subtitleEn,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Schedule, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(15.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("${module.durationMin} min", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Spacer(modifier = Modifier.width(12.dp))
                    Icon(Icons.Filled.MenuBook, contentDescription = null, tint = ElectricCyan, modifier = Modifier.size(15.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("+${module.points} pts", style = MaterialTheme.typography.labelSmall, color = ElectricCyan)
                }
            }
        }
    }
}

@Composable
private fun ModuleDetailScreen(
    module: LearningModule,
    completed: Boolean,
    language: AppLanguage,
    onBack: () -> Unit,
    onComplete: () -> Unit,
    onOpenEmergency: () -> Unit,
) {
    val isHi = language == AppLanguage.HI
    val bannerRes = when (module.id) {
        "digital_payments" -> R.drawable.img_upi_safety_1798434595730
        "helpline_1930" -> R.drawable.img_emergency_shield_1798434597972
        else -> null
    }
    val previewPainter = if (LocalInspectionMode.current && bannerRes != null) {
        painterResource(bannerRes)
    } else null

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("module_back_button")) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back to modules")
                }
                Spacer(modifier = Modifier.width(4.dp))
                CyberPill(module.accentTag)
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = if (isHi) module.titleHi else module.titleEn,
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = if (isHi) module.subtitleHi else module.subtitleEn,
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        if (bannerRes != null) {
            item {
                AsyncImage(
                    model = bannerRes,
                    contentDescription = module.titleEn,
                    placeholder = previewPainter,
                    error = previewPainter,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f)
                        .clip(RoundedCornerShape(20.dp))
                )
            }
        }

        items(module.sections) { sec ->
            GlassCard {
                Text(
                    text = if (isHi) sec.headingHi else sec.headingEn,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = if (isHi) sec.bodyHi else sec.bodyEn,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                val bullets = if (isHi) sec.bulletPointsHi else sec.bulletPointsEn
                if (bullets.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(10.dp))
                    bullets.forEach { bullet ->
                        Row(
                            modifier = Modifier.padding(vertical = 4.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Box(
                                modifier = Modifier
                                    .padding(top = 7.dp)
                                    .size(6.dp)
                                    .clip(RoundedCornerShape(3.dp))
                                    .background(MaterialTheme.colorScheme.primary)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = bullet,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                    }
                }
            }
        }

        // Key Takeaway
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (isHi) "मुख्य सीख" else "KEY TAKEAWAY",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (isHi) module.keyTakeawayHi else module.keyTakeawayEn,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        if (module.id == "helpline_1930") {
            item {
                Button(
                    onClick = onOpenEmergency,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth().height(50.dp)
                ) {
                    Text(if (isHi) "1930 आपातकालीन गाइड खोलें" else "Open Interactive 1930 Emergency Guide")
                }
            }
        }

        item {
            Button(
                onClick = onComplete,
                enabled = !completed,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (completed) CyberSafe else ElectricCyan,
                    contentColor = Color(0xFF03141E),
                    disabledContainerColor = CyberTheme.colors.safeContainer,
                    disabledContentColor = CyberSafe
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("complete_module_button")
            ) {
                Icon(
                    imageVector = Icons.Filled.Verified,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (completed) {
                        if (isHi) "मॉड्यूल पूर्ण हुआ" else "Module Completed"
                    } else {
                        if (isHi) "पूर्ण चिह्नित करें (+${module.points} अंक)" else "Mark Complete (+${module.points} pts)"
                    },
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

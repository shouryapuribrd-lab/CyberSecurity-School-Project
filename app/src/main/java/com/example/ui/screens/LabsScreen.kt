package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Code
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MarkEmailUnread
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.core.SecurityLabsEngine
import com.example.data.AppLanguage
import com.example.data.CyberScenarios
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
fun LabsScreen(
    activeLab: String,
    language: AppLanguage,
    onSelectLab: (String) -> Unit,
    onCompleteLab: (labId: String, title: String, points: Int) -> Unit,
    onMessage: (String) -> Unit,
) {
    val isHi = language == AppLanguage.HI

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val labs = listOf(
                Triple("password", if (isHi) "पासवर्ड लैब" else "Password Lab", Icons.Filled.Lock),
                Triple("phishing", if (isHi) "फिशिंग लैब" else "Phishing Lab", Icons.Filled.MarkEmailUnread),
                Triple("payment", if (isHi) "UPI सुरक्षा" else "UPI Safety", Icons.Filled.Payment),
                Triple("crypto", if (isHi) "एन्क्रिप्शन" else "Encryption", Icons.Filled.Code),
            )
            labs.forEach { (id, label, icon) ->
                FilterChip(
                    selected = activeLab == id,
                    onClick = { onSelectLab(id) },
                    label = { Text(label) },
                    leadingIcon = { Icon(icon, contentDescription = null, modifier = Modifier.size(16.dp)) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        selectedLeadingIconColor = MaterialTheme.colorScheme.primary
                    ),
                    modifier = Modifier.testTag("lab_tab_$id")
                )
            }
        }

        when (activeLab) {
            "phishing" -> PhishingLabScreen(isHi, onCompleteLab, onMessage)
            "payment" -> PaymentSafetyLabContent(isHi, onCompleteLab)
            "crypto" -> EncryptionLabContent(isHi, onCompleteLab, onMessage)
            else -> PasswordLabScreen(isHi, onCompleteLab, onMessage)
        }
    }
}

@Composable
private fun PaymentSafetyLabContent(
    isHi: Boolean,
    onCompleteLab: (String, String, Int) -> Unit,
) {
    val selections = remember { mutableStateMapOf<String, Int>() }
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_upi_safety_1798434595730)
    } else null

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 6.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionHeader(
                title = if (isHi) "डिजिटल भुगतान सुरक्षा लैब" else "Digital Payment Safety Lab",
                subtitle = if (isHi) "UPI, QR कोड, OTP और स्क्रीन-शेयरिंग परिदृश्य" else "Interactive UPI, QR, OTP & screenshot scenarios"
            )
            Spacer(modifier = Modifier.height(10.dp))
            AsyncImage(
                model = R.drawable.img_upi_safety_1798434595730,
                contentDescription = "Digital payment protection illustration",
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .clip(RoundedCornerShape(20.dp))
            )
        }

        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = CyberTheme.colors.warningContainer,
                border = BorderStroke(1.dp, CyberWarning.copy(alpha = 0.55f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                    Icon(Icons.Filled.Warning, contentDescription = null, tint = CyberWarning, modifier = Modifier.size(22.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = if (isHi) "महत्वपूर्ण चेतावनी: UPI से पैसे प्राप्त करने के लिए सामान्यतः आपका UPI PIN डालने की आवश्यकता नहीं होती। अपना PIN या OTP कभी किसी को न बताएं।"
                        else "IMPORTANT: Receiving money through UPI generally does NOT require entering your UPI PIN. Never disclose your PIN or OTP.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }

        items(CyberScenarios.paymentScenarios.size) { index ->
            val sc = CyberScenarios.paymentScenarios[index]
            val chosen = selections[sc.id]
            val choices = if (isHi) sc.choicesHi else sc.choicesEn

            GlassCard {
                CyberPill("SCENARIO ${index + 1}", CyberTheme.colors.safeContainer, CyberSafe)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = if (isHi) sc.titleHi else sc.titleEn,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (isHi) sc.situationHi else sc.situationEn,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))
                choices.forEachIndexed { cIdx, text ->
                    val isSelected = chosen == cIdx
                    val isSafe = cIdx == sc.safeChoiceIndex
                    val borderCol = when {
                        chosen == null -> MaterialTheme.colorScheme.outlineVariant
                        isSelected && isSafe -> CyberSafe
                        isSelected && !isSafe -> CyberDanger
                        isSafe -> CyberSafe.copy(alpha = 0.6f)
                        else -> MaterialTheme.colorScheme.outlineVariant
                    }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isSelected) borderCol.copy(alpha = 0.14f) else MaterialTheme.colorScheme.surfaceContainerLow,
                        border = BorderStroke(1.dp, borderCol),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { selections[sc.id] = cIdx }
                    ) {
                        Text(
                            text = text,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }

                if (chosen != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    val right = chosen == sc.safeChoiceIndex
                    Text(
                        text = (if (right) "✓ Safe choice! " else "✗ Risky choice! ") +
                            (if (isHi) sc.explanationHi else sc.explanationEn),
                        style = MaterialTheme.typography.bodySmall,
                        color = if (right) CyberSafe else CyberDanger
                    )
                }
            }
        }

        if (selections.size == CyberScenarios.paymentScenarios.size) {
            item {
                Button(
                    onClick = { onCompleteLab("payment_lab", "UPI Payment Safety Lab", 60) },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CyberSafe, contentColor = Color(0xFF02140D)),
                    modifier = Modifier.fillMaxWidth().height(52.dp).testTag("complete_payment_lab")
                ) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (isHi) "UPI लैब पूर्ण (+60 अंक)" else "Claim UPI Defender (+60 pts)", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun EncryptionLabContent(
    isHi: Boolean,
    onCompleteLab: (String, String, Int) -> Unit,
    onMessage: (String) -> Unit,
) {
    val clipboard = LocalClipboardManager.current
    var inputText by remember { mutableStateOf("CyberShield 2026") }
    var shift by remember { mutableIntStateOf(3) }
    var mode by remember { mutableStateOf("caesar_enc") }

    val outputText = remember(inputText, shift, mode) {
        when (mode) {
            "caesar_enc" -> SecurityLabsEngine.caesarTransform(inputText, shift, decrypt = false)
            "caesar_dec" -> SecurityLabsEngine.caesarTransform(inputText, shift, decrypt = true)
            "b64_enc" -> SecurityLabsEngine.base64Encode(inputText)
            "b64_dec" -> SecurityLabsEngine.base64Decode(inputText)
            else -> SecurityLabsEngine.sha256Hex(inputText)
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 6.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            SectionHeader(
                title = if (isHi) "एन्क्रिप्शन डेमो लैब" else "Encryption Demonstration Lab",
                subtitle = if (isHi) "शैक्षिक प्रदर्शन — असली संचार सुरक्षा के लिए नहीं"
                else "Educational demonstrations only — NOT real-world secure encryption"
            )
            Spacer(modifier = Modifier.height(8.dp))
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = CyberTheme.colors.warningContainer,
                border = BorderStroke(1.dp, CyberWarning.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (isHi) "चेतावनी: Caesar Cipher और Base64 केवल सीखने के उदाहरण हैं। असली ऐप्स AES-256 और TLS 1.3 का उपयोग करते हैं।"
                    else "Demo Notice: Caesar Cipher and Base64 are NOT secure for private data. Real messaging uses AES-256-GCM / ChaCha20 & TLS 1.3.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(12.dp)
                )
            }
        }

        item {
            GlassCard {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    val modes = listOf(
                        "caesar_enc" to "Caesar Encrypt",
                        "caesar_dec" to "Caesar Decrypt",
                        "b64_enc" to "Base64 Encode",
                        "b64_dec" to "Base64 Decode",
                        "sha256" to "SHA-256 Hash"
                    )
                    modes.forEach { (id, label) ->
                        FilterChip(
                            selected = mode == id,
                            onClick = { mode = id },
                            label = { Text(label) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    label = { Text(if (isHi) "इनपुट टेक्स्ट" else "Input text") },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth().testTag("crypto_input")
                )

                if (mode.startsWith("caesar")) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Shift Key: $shift",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Slider(
                        value = shift.toFloat(),
                        onValueChange = { shift = it.toInt().coerceIn(1, 25) },
                        valueRange = 1f..25f
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text("OUTPUT", style = MaterialTheme.typography.labelSmall, color = ElectricCyan)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = outputText.ifEmpty { "—" },
                                fontFamily = JetBrainsMonoFontFamily,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onBackground
                            )
                        }
                        IconButton(onClick = {
                            clipboard.setText(AnnotatedString(outputText))
                            onMessage("Output copied to clipboard")
                        }) {
                            Icon(Icons.Filled.ContentCopy, contentDescription = "Copy output", tint = ElectricCyan)
                        }
                    }
                }
            }
        }

        item {
            GlassCard {
                Text(
                    text = if (isHi) "एन्कोडिंग बनाम एन्क्रिप्शन बनाम हैशिंग" else "Encoding vs Encryption vs Hashing",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(10.dp))
                CompareRow("ENCODING", "Base64", "Reversible by anyone • ZERO secrecy • Safe transport format", ElectricCyan)
                Spacer(modifier = Modifier.height(8.dp))
                CompareRow("ENCRYPTION", "AES-256 / RSA", "Reversible ONLY with secret key • Protects confidentiality", CyberViolet)
                Spacer(modifier = Modifier.height(8.dp))
                CompareRow("HASHING", "SHA-256", "One-way fixed fingerprint • Verifies integrity & passwords", CyberSafe)
            }
        }

        item {
            Button(
                onClick = { onCompleteLab("encryption_lab", "Encryption Demo Lab", 50) },
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = CyberViolet, contentColor = Color.White),
                modifier = Modifier.fillMaxWidth().height(52.dp).testTag("complete_crypto_lab")
            ) {
                Icon(Icons.Filled.CheckCircle, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(if (isHi) "क्रिप्टो बैज प्राप्त करें (+50 अंक)" else "Claim Crypto Explorer (+50 pts)", fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun CompareRow(tag: String, example: String, desc: String, accent: Color) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = accent.copy(alpha = 0.08f),
        border = BorderStroke(1.dp, accent.copy(alpha = 0.3f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                CyberPill(tag, accent.copy(alpha = 0.2f), accent)
                Spacer(modifier = Modifier.width(8.dp))
                Text(example, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onBackground)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

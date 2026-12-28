package com.example.ui.screens

import android.content.Intent
import android.net.Uri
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PhoneInTalk
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.AppLanguage
import com.example.ui.components.CyberPill
import com.example.ui.components.GlassCard
import com.example.ui.theme.CyberDanger
import com.example.ui.theme.CyberSafe
import com.example.ui.theme.CyberTheme
import com.example.ui.theme.CyberWarning
import com.example.ui.theme.ElectricCyan

@Composable
fun Emergency1930Screen(
    language: AppLanguage,
    onBack: () -> Unit,
    onMessage: (String) -> Unit,
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    val isHi = language == AppLanguage.HI
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(R.drawable.img_emergency_shield_1798434597972)
    } else null

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 100.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack, modifier = Modifier.testTag("emergency_back_button")) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Spacer(modifier = Modifier.width(4.dp))
                CyberPill(
                    text = "INDIA OFFICIAL GUIDE",
                    containerColor = CyberTheme.colors.dangerContainer,
                    contentColor = CyberDanger
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = if (isHi) "साइबर क्राइम हेल्पलाइन 1930" else "Cybercrime Helpline 1930",
                style = MaterialTheme.typography.headlineLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (isHi) "वित्तीय साइबर धोखाधड़ी की त्वरित रिपोर्टिंग गाइड (भारत सरकार)"
                else "India's national toll-free financial cyber fraud reporting helpline.",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        item {
            AsyncImage(
                model = R.drawable.img_emergency_shield_1798434597972,
                contentDescription = "Emergency cyber protection beacon shield",
                placeholder = previewPainter,
                error = previewPainter,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
                    .clip(RoundedCornerShape(20.dp))
            )
        }

        // Primary Call 1930 & Official Portal actions
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = {
                        try {
                            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:1930"))
                            context.startActivity(intent)
                        } catch (_: Exception) {
                            onMessage("Dialer unavailable. Please dial 1930 manually.")
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = CyberDanger,
                        contentColor = Color.White
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp)
                        .testTag("dial_1930_button")
                ) {
                    Icon(Icons.Filled.PhoneInTalk, contentDescription = null, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (isHi) "कॉल 1930" else "Call 1930", fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = {
                        try {
                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://cybercrime.gov.in/"))
                            context.startActivity(intent)
                        } catch (_: Exception) {
                            onMessage("Browser unavailable. Visit https://cybercrime.gov.in/")
                        }
                    },
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, ElectricCyan),
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp)
                        .testTag("open_cybercrime_portal_button")
                ) {
                    Icon(Icons.AutoMirrored.Filled.OpenInNew, contentDescription = null, tint = ElectricCyan, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Portal", color = ElectricCyan, fontWeight = FontWeight.Bold)
                }
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Official Portal: https://cybercrime.gov.in/",
                style = MaterialTheme.typography.labelSmall,
                color = ElectricCyan
            )
        }

        // Important disclaimer
        item {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = CyberTheme.colors.warningContainer,
                border = BorderStroke(1.dp, CyberWarning.copy(alpha = 0.5f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                    Icon(Icons.Filled.Warning, contentDescription = null, tint = CyberWarning, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = if (isHi) "महत्वपूर्ण: तुरंत रिपोर्ट करने से ठगी गई राशि फ्रीज़ होने की संभावना बढ़ती है, लेकिन रिपोर्टिंग से पैसे वापस मिलने की गारंटी नहीं होती। यह ऐप कोई बैंकिंग जानकारी, OTP या PIN एकत्र नहीं करता।"
                        else "Important: Prompt reporting is critical to help banks attempt freezing stolen funds, though reporting does NOT guarantee recovery of lost money. CyberShield AI never collects real banking credentials, OTPs, or UPI PINs.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }

        // When to call
        item {
            GlassCard {
                Text(
                    text = if (isHi) "1930 पर कब संपर्क करें?" else "When Should You Call 1930?",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                val itemsList = if (isHi) listOf(
                    "UPI, QR कोड या फर्जी कलेक्ट रिक्वेस्ट से पैसे कट जाने पर।",
                    "क्रेडिट/डेबिट कार्ड या नेट बैंकिंग से अनधिकृत लेनदेन होने पर।",
                    "OTP धोखाधड़ी, KYC स्कैम या स्क्रीन-शेयरिंग ठगी के तुरंत बाद।",
                    "फर्जी ऑनलाइन शॉपिंग या नौकरी के नाम पर वित्तीय धोखाधड़ी होने पर।"
                ) else listOf(
                    "Immediately after unauthorized UPI, QR code, or collect-request debits.",
                    "Unauthorized credit/debit card or net banking transactions.",
                    "After falling for OTP, KYC, or screen-sharing fraud calls.",
                    "Online shopping, investment, or job-offer financial scams."
                )
                itemsList.forEach { line ->
                    Row(modifier = Modifier.padding(vertical = 4.dp), verticalAlignment = Alignment.Top) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = CyberSafe, modifier = Modifier.size(16.dp).padding(top = 2.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(line, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground)
                    }
                }
            }
        }

        // What info to keep ready
        item {
            GlassCard {
                Text(
                    text = if (isHi) "रिपोर्ट के लिए क्या तैयार रखें?" else "Information to Keep Ready",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(8.dp))
                val checklist = if (isHi) listOf(
                    "आपका नाम, पता और पंजीकृत मोबाइल नंबर।",
                    "बैंक / वॉलेट / UPI ऐप का नाम।",
                    "ट्रांज़ैक्शन / UTR नंबर, तारीख, समय और सही राशि।",
                    "ठग का फोन नंबर, UPI ID, वेबसाइट लिंक या ईमेल।",
                    "SMS अलर्ट, चैट और पेमेंट स्क्रीनशॉट (PIN/CVV छोड़कर)।"
                ) else listOf(
                    "Your name, contact details, and registered mobile number.",
                    "Bank, wallet, or UPI app name involved.",
                    "12-digit UTR / Transaction reference number, exact amount, date & time.",
                    "Suspect's phone number, UPI ID, suspicious link, or email.",
                    "Screenshots of SMS alerts, chats, and receipts (never share your PIN/CVV)."
                )
                checklist.forEachIndexed { idx, line ->
                    Row(modifier = Modifier.padding(vertical = 5.dp), verticalAlignment = Alignment.Top) {
                        Box(
                            modifier = Modifier
                                .size(22.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.primaryContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("${idx + 1}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(line, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground)
                    }
                }
            }
        }

        // Step-by-step after fraud
        item {
            GlassCard {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.Info, contentDescription = null, tint = ElectricCyan, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isHi) "ठगी के बाद सुरक्षा कदम" else "Immediate Safety Precautions",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                val steps = if (isHi) listOf(
                    "1. तुरंत अपने बैंक को कॉल करके कार्ड/खाता/UPI अस्थायी रूप से ब्लॉक करें।",
                    "2. 1930 पर कॉल करें और अपना शिकायत (Acknowledgement) नंबर सुरक्षित रखें।",
                    "3. https://cybercrime.gov.in/ पर पूरी जानकारी के साथ लिखित शिकायत दर्ज करें।",
                    "4. प्रभावित ईमेल/बैंकिंग के पासवर्ड तुरंत बदलें और 2FA चालू करें।",
                    "5. सोशल मीडिया पर 'पैसे वापस दिलाने वाले एजेंट' से सावधान रहें — वे दोबारा ठग सकते हैं।"
                ) else listOf(
                    "1. Contact your bank right away to freeze compromised cards, UPI, or net banking.",
                    "2. Call 1930 and save your Acknowledgement Number safely.",
                    "3. Submit supporting details at https://cybercrime.gov.in/.",
                    "4. Change passwords immediately and enable 2FA on affected accounts.",
                    "5. Beware of fake 'recovery agents' online charging fees or asking for OTPs."
                )
                steps.forEach { step ->
                    Text(
                        text = step,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.padding(vertical = 4.dp)
                    )
                }
            }
        }
    }
}

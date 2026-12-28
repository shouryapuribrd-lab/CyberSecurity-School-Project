package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SuggestionChip
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import com.example.data.ChatMessage
import com.example.ui.components.CyberPill
import com.example.ui.theme.CyberDanger
import com.example.ui.theme.CyberTheme
import com.example.ui.theme.CyberViolet
import com.example.ui.theme.ElectricCyan

@Composable
fun AiAssistantScreen(
    messages: List<ChatMessage>,
    isGenerating: Boolean,
    highThinkingMode: Boolean,
    language: AppLanguage,
    onToggleHighThinking: (Boolean) -> Unit,
    onSendMessage: (String) -> Unit,
    onClearChat: () -> Unit,
) {
    val isHi = language == AppLanguage.HI
    var input by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size, messages.lastOrNull()?.text?.length) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    val suggestions = if (isHi) listOf(
        "UPI PIN क्यों सुरक्षित रखें?",
        "1930 पर रिपोर्ट कैसे करें?",
        "फिशिंग ईमेल कैसे पहचानें?",
        "E2EE और हैशिंग में अंतर समझाएं"
    ) else listOf(
        "Why never share UPI PIN for refunds?",
        "Step-by-step guide to call 1930",
        "Analyze a tricky phishing email scenario",
        "Difference between encoding, encryption & hashing"
    )

    Column(modifier = Modifier.fillMaxSize()) {
        // High Thinking Mode Header Bar
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainer,
            border = BorderStroke(
                1.dp,
                if (highThinkingMode) CyberViolet.copy(alpha = 0.6f) else CyberTheme.colors.glassBorder
            ),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(36.dp)
                            .clip(CircleShape)
                            .background(
                                if (highThinkingMode) CyberViolet.copy(alpha = 0.25f)
                                else ElectricCyan.copy(alpha = 0.16f)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Psychology,
                            contentDescription = "AI mode",
                            tint = if (highThinkingMode) CyberViolet else ElectricCyan,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = if (highThinkingMode) "High Thinking Mode" else "Fast Learning Mode",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onBackground,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (highThinkingMode) "Gemini 4 Carbon • Deep reasoning"
                            else "Gemini 4 Hydrogen • Quick answers",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (highThinkingMode) CyberViolet else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Switch(
                    checked = highThinkingMode,
                    onCheckedChange = onToggleHighThinking,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        checkedTrackColor = CyberViolet
                    ),
                    modifier = Modifier.testTag("high_thinking_toggle")
                )
                IconButton(onClick = onClearChat, modifier = Modifier.testTag("clear_ai_chat_button")) {
                    Icon(Icons.Filled.DeleteOutline, contentDescription = "Clear chat")
                }
            }
        }

        // Messages List
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(messages, key = { it.id }) { msg ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = if (msg.isFromUser) Arrangement.End else Arrangement.Start
                ) {
                    Surface(
                        shape = RoundedCornerShape(
                            topStart = 18.dp,
                            topEnd = 18.dp,
                            bottomStart = if (msg.isFromUser) 18.dp else 4.dp,
                            bottomEnd = if (msg.isFromUser) 4.dp else 18.dp
                        ),
                        color = when {
                            msg.isError -> CyberTheme.colors.dangerContainer
                            msg.isFromUser -> MaterialTheme.colorScheme.primaryContainer
                            else -> MaterialTheme.colorScheme.surfaceContainer
                        },
                        border = BorderStroke(
                            1.dp,
                            when {
                                msg.isError -> CyberDanger.copy(alpha = 0.5f)
                                msg.isFromUser -> ElectricCyan.copy(alpha = 0.35f)
                                msg.usedHighThinking -> CyberViolet.copy(alpha = 0.45f)
                                else -> MaterialTheme.colorScheme.outlineVariant
                            }
                        ),
                        modifier = Modifier.widthIn(max = 310.dp)
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            if (!msg.isFromUser) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        Icons.Filled.Shield,
                                        contentDescription = null,
                                        tint = if (msg.usedHighThinking) CyberViolet else ElectricCyan,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = if (msg.usedHighThinking) "CYBERSHIELD AI • DEEP" else "CYBERSHIELD AI",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (msg.usedHighThinking) CyberViolet else ElectricCyan
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                            }
                            if (msg.text.isEmpty() && isGenerating && !msg.isFromUser) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(16.dp),
                                        strokeWidth = 2.dp,
                                        color = if (msg.usedHighThinking) CyberViolet else ElectricCyan
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = if (msg.usedHighThinking) (if (isHi) "गहराई से विश्लेषण जारी..." else "Deep reasoning in progress...")
                                        else (if (isHi) "सोच रहा है..." else "Thinking..."),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            } else {
                                Text(
                                    text = msg.text,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (msg.isError) CyberDanger else MaterialTheme.colorScheme.onBackground
                                )
                            }
                        }
                    }
                }
            }
        }

        // Suggested Prompts
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            suggestions.forEach { prompt ->
                SuggestionChip(
                    onClick = { if (!isGenerating) onSendMessage(prompt) },
                    label = { Text(prompt, maxLines = 1) }
                )
            }
        }

        // Composer Row
        Surface(
            color = MaterialTheme.colorScheme.surface,
            tonalElevation = 4.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(start = 16.dp, end = 12.dp, top = 8.dp, bottom = 12.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedTextField(
                        value = input,
                        onValueChange = { input = it },
                        placeholder = {
                            Text(
                                if (isHi) "साइबर सुरक्षा प्रश्न पूछें..." else "Ask a cybersecurity question...",
                                maxLines = 1
                            )
                        },
                        maxLines = 3,
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("ai_chat_input")
                    )
                    IconButton(
                        onClick = {
                            val prompt = input
                            input = ""
                            onSendMessage(prompt)
                        },
                        enabled = !isGenerating && input.isNotBlank(),
                        modifier = Modifier
                            .size(50.dp)
                            .clip(CircleShape)
                            .background(
                                if (!isGenerating && input.isNotBlank()) ElectricCyan
                                else MaterialTheme.colorScheme.surfaceContainerHigh
                            )
                            .testTag("ai_send_button")
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.Send,
                            contentDescription = "Send question",
                            tint = if (!isGenerating && input.isNotBlank()) Color(0xFF03141E)
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (isHi) "कभी भी पासवर्ड, OTP या UPI PIN साझा न करें।"
                    else "Never share real passwords, OTPs, or UPI PINs with any AI assistant.",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

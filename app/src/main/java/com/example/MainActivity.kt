package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PhoneInTalk
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.Science
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.core.UiState
import com.example.core.authStateFlow
import com.example.core.configureAppCheck
import com.example.core.performSignOut
import com.example.data.AppLanguage
import com.example.data.CyberAiService
import com.example.data.CyberCurriculum
import com.example.data.CyberRepository
import com.example.data.UserProfile
import com.example.ui.CyberViewModel
import com.example.ui.screens.AboutAndFaqScreen
import com.example.ui.screens.AiAssistantScreen
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.Emergency1930Screen
import com.example.ui.screens.LabsScreen
import com.example.ui.screens.LearnScreen
import com.example.ui.screens.QuizArenaScreen
import com.example.ui.theme.CyberDanger
import com.example.ui.theme.CyberShieldTheme
import com.example.ui.theme.CyberTheme
import com.example.ui.theme.ElectricCyan
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Step 1: Configure App Check with launch intent before any UI, ViewModels, or Firebase operations.
        configureAppCheck(this, intent)

        // Step 2: Enable edge-to-edge rendering.
        enableEdgeToEdge()

        setContent {
            AppRoot()
        }
    }
}

private enum class MainTab(
    val route: String,
    val labelEn: String,
    val labelHi: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
) {
    HOME("home", "Home", "होम", Icons.Filled.Dashboard, Icons.Outlined.Dashboard),
    LEARN("learn", "Learn", "सीखें", Icons.Filled.MenuBook, Icons.Outlined.MenuBook),
    LABS("labs", "Labs", "लैब्स", Icons.Filled.Science, Icons.Outlined.Science),
    ARENA("arena", "Arena", "क्विज़", Icons.Filled.EmojiEvents, Icons.Outlined.EmojiEvents),
    AI("ai", "AI", "AI", Icons.Filled.Psychology, Icons.Outlined.Psychology),
}

@Composable
private fun AppRoot() {
    val auth = Firebase.auth
    val currentUser by auth.authStateFlow().collectAsStateWithLifecycle(initialValue = auth.currentUser)
    val user = currentUser

    if (user == null) {
        CyberShieldTheme(darkTheme = true) {
            AuthScreen(onAuthSuccess = {})
        }
    } else {
        key(user.uid) {
            val vm: CyberViewModel = viewModel(
                key = user.uid,
                factory = viewModelFactory {
                    initializer {
                        val app = checkNotNull(this[APPLICATION_KEY])
                        val dbId = app.getString(R.string.firestore_database_id)
                        val db = FirebaseFirestore.getInstance(dbId)
                        CyberViewModel(
                            repository = CyberRepository(db),
                            aiService = CyberAiService(),
                            currentUserId = user.uid,
                            initialDisplayName = user.displayName ?: user.email?.substringBefore('@')
                        )
                    }
                }
            )
            CyberShieldApp(viewModel = vm, userEmail = user.email)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun CyberShieldApp(
    viewModel: CyberViewModel,
    userEmail: String?,
) {
    val profileState by viewModel.profileState.collectAsStateWithLifecycle()
    val attemptsState by viewModel.quizAttemptsState.collectAsStateWithLifecycle()
    val activitiesState by viewModel.activitiesState.collectAsStateWithLifecycle()
    val statusMessage by viewModel.statusMessage.collectAsStateWithLifecycle()
    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()
    val aiGenerating by viewModel.aiGenerating.collectAsStateWithLifecycle()
    val highThinking by viewModel.highThinkingMode.collectAsStateWithLifecycle()

    val profile = when (val s = profileState) {
        is UiState.Success -> s.data ?: UserProfile(userId = viewModel.currentUserId, displayName = "Cyber Learner")
        else -> UserProfile(userId = viewModel.currentUserId, displayName = "Cyber Learner")
    }
    val attempts = (attemptsState as? UiState.Success)?.data ?: emptyList()
    val activities = (activitiesState as? UiState.Success)?.data ?: emptyList()
    val language = AppLanguage.fromCode(profile.preferredLanguage)
    val isHi = language == AppLanguage.HI

    var currentTab by remember { mutableStateOf(MainTab.HOME) }
    var activeModuleId by remember { mutableStateOf<String?>(null) }
    var activeLab by remember { mutableStateOf("password") }
    var showEmergency by remember { mutableStateOf(false) }
    var showAbout by remember { mutableStateOf(false) }
    var showSearch by remember { mutableStateOf(false) }
    var showNotifications by remember { mutableStateOf(false) }
    var showProfileMenu by remember { mutableStateOf(false) }

    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }

    LaunchedEffect(statusMessage) {
        val msg = statusMessage
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusMessage()
        }
    }

    CyberShieldTheme(darkTheme = profile.darkModeEnabled) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 600.dp

            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                snackbarHost = { SnackbarHost(snackbarHostState) },
                topBar = {
                    TopAppBar(
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                            titleContentColor = MaterialTheme.colorScheme.onSurface
                        ),
                        title = {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(34.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(MaterialTheme.colorScheme.primaryContainer),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.Shield,
                                        contentDescription = "CyberShield AI",
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = "CyberShield AI",
                                        style = MaterialTheme.typography.titleLarge,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = if (isHi) "सुरक्षित डिजिटल दुनिया" else "Learn • Detect • Protect",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        },
                        actions = {
                            IconButton(
                                onClick = { showSearch = true },
                                modifier = Modifier.testTag("topbar_search_button")
                            ) {
                                Icon(Icons.Filled.Search, contentDescription = "Search knowledge base")
                            }
                            IconButton(
                                onClick = { showNotifications = true },
                                modifier = Modifier.testTag("topbar_notifications_button")
                            ) {
                                Icon(Icons.Filled.Notifications, contentDescription = "Safety alerts")
                            }
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.primaryContainer,
                                border = BorderStroke(1.dp, CyberTheme.colors.glassBorder),
                                modifier = Modifier
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { viewModel.toggleLanguage() }
                                    .padding(horizontal = 2.dp)
                                    .testTag("topbar_language_toggle")
                            ) {
                                Text(
                                    text = language.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                                )
                            }
                            Box {
                                IconButton(
                                    onClick = { showProfileMenu = true },
                                    modifier = Modifier.testTag("topbar_profile_button")
                                ) {
                                    Icon(Icons.Filled.AccountCircle, contentDescription = "Account menu")
                                }
                                DropdownMenu(
                                    expanded = showProfileMenu,
                                    onDismissRequest = { showProfileMenu = false }
                                ) {
                                    DropdownMenuItem(
                                        text = {
                                            Column {
                                                Text(profile.displayName, fontWeight = FontWeight.Bold)
                                                if (!userEmail.isNullOrBlank()) {
                                                    Text(userEmail, style = MaterialTheme.typography.bodySmall)
                                                }
                                            }
                                        },
                                        onClick = { showProfileMenu = false }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(if (profile.darkModeEnabled) "Light Mode" else "Dark Mode") },
                                        leadingIcon = {
                                            Icon(
                                                if (profile.darkModeEnabled) Icons.Filled.LightMode else Icons.Filled.DarkMode,
                                                contentDescription = null
                                            )
                                        },
                                        onClick = {
                                            showProfileMenu = false
                                            viewModel.toggleDarkTheme()
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text("1930 Emergency Guide") },
                                        leadingIcon = {
                                            Icon(Icons.Filled.PhoneInTalk, contentDescription = null, tint = CyberDanger)
                                        },
                                        onClick = {
                                            showProfileMenu = false
                                            showAbout = false
                                            showEmergency = true
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text("About Project & FAQ") },
                                        leadingIcon = { Icon(Icons.Filled.Info, contentDescription = null) },
                                        onClick = {
                                            showProfileMenu = false
                                            showEmergency = false
                                            showAbout = true
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text("Sign Out") },
                                        leadingIcon = {
                                            Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null)
                                        },
                                        onClick = {
                                            showProfileMenu = false
                                            performSignOut(credentialManager, scope)
                                        }
                                    )
                                }
                            }
                        }
                    )
                },
                bottomBar = {
                    if (!useRail && !showEmergency && !showAbout) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface,
                            tonalElevation = 6.dp
                        ) {
                            MainTab.entries.forEach { tab ->
                                val selected = currentTab == tab
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = {
                                        currentTab = tab
                                        showEmergency = false
                                        showAbout = false
                                        if (tab != MainTab.LEARN) activeModuleId = null
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.labelEn
                                        )
                                    },
                                    label = { Text(if (isHi) tab.labelHi else tab.labelEn) },
                                    modifier = Modifier.testTag("nav_${tab.route}")
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface,
                            modifier = Modifier.fillMaxHeight()
                        ) {
                            Spacer(modifier = Modifier.height(12.dp))
                            MainTab.entries.forEach { tab ->
                                val selected = !showEmergency && !showAbout && currentTab == tab
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = {
                                        currentTab = tab
                                        showEmergency = false
                                        showAbout = false
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = tab.labelEn
                                        )
                                    },
                                    label = { Text(if (isHi) tab.labelHi else tab.labelEn) }
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxSize(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .widthIn(max = 840.dp)
                        ) {
                            when {
                                showEmergency -> Emergency1930Screen(
                                    language = language,
                                    onBack = { showEmergency = false },
                                    onMessage = viewModel::showMessage
                                )
                                showAbout -> AboutAndFaqScreen(
                                    language = language,
                                    onBack = { showAbout = false },
                                    onSubmitFeedback = viewModel::submitFeedback
                                )
                                else -> when (currentTab) {
                                    MainTab.HOME -> DashboardScreen(
                                        profile = profile,
                                        activities = activities,
                                        quizAttempts = attempts,
                                        language = language,
                                        onOpenLearn = { modId ->
                                            activeModuleId = modId
                                            currentTab = MainTab.LEARN
                                        },
                                        onOpenLab = { labId ->
                                            activeLab = labId
                                            currentTab = MainTab.LABS
                                        },
                                        onOpenArena = { currentTab = MainTab.ARENA },
                                        onOpenAi = { currentTab = MainTab.AI },
                                        onOpenEmergency = { showEmergency = true },
                                        onOpenAbout = { showAbout = true }
                                    )
                                    MainTab.LEARN -> LearnScreen(
                                        profile = profile,
                                        language = language,
                                        selectedModuleId = activeModuleId,
                                        onSelectModule = { activeModuleId = it },
                                        onCompleteModule = { viewModel.completeModule(it, language) },
                                        onOpenEmergency = { showEmergency = true }
                                    )
                                    MainTab.LABS -> LabsScreen(
                                        activeLab = activeLab,
                                        language = language,
                                        onSelectLab = { activeLab = it },
                                        onCompleteLab = { id, title, pts -> viewModel.completeLab(id, title, pts) },
                                        onMessage = viewModel::showMessage
                                    )
                                    MainTab.ARENA -> QuizArenaScreen(
                                        language = language,
                                        attempts = attempts,
                                        onFinishQuiz = { level, score, total, duration ->
                                            viewModel.recordQuizAttempt(level, score, total, duration)
                                        }
                                    )
                                    MainTab.AI -> AiAssistantScreen(
                                        messages = chatMessages,
                                        isGenerating = aiGenerating,
                                        highThinkingMode = highThinking,
                                        language = language,
                                        onToggleHighThinking = viewModel::setHighThinkingMode,
                                        onSendMessage = { viewModel.sendAiMessage(it, language) },
                                        onClearChat = viewModel::clearAiChat
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Global Search Knowledge Base Dialog
            if (showSearch) {
                var query by remember { mutableStateOf("") }
                val q = query.trim().lowercase()
                val modHits = CyberCurriculum.modules.filter {
                    q.isEmpty() || it.titleEn.lowercase().contains(q) || it.subtitleEn.lowercase().contains(q)
                }
                val faqHits = CyberCurriculum.faqs.filter {
                    q.isNotEmpty() && (it.questionEn.lowercase().contains(q) || it.answerEn.lowercase().contains(q))
                }
                AlertDialog(
                    onDismissRequest = { showSearch = false },
                    title = { Text(if (isHi) "ज्ञानकोश खोजें" else "Search CyberShield") },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            OutlinedTextField(
                                value = query,
                                onValueChange = { query = it },
                                placeholder = { Text("UPI, 1930, phishing, Base64...") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            LazyColumn(
                                modifier = Modifier.height(260.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                items(modHits) { mod ->
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                showSearch = false
                                                showEmergency = false
                                                showAbout = false
                                                activeModuleId = mod.id
                                                currentTab = MainTab.LEARN
                                            }
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp)) {
                                            Text(if (isHi) mod.titleHi else mod.titleEn, fontWeight = FontWeight.SemiBold)
                                            Text(if (isHi) mod.subtitleHi else mod.subtitleEn, style = MaterialTheme.typography.bodySmall)
                                        }
                                    }
                                }
                                items(faqHits) { faq ->
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.surfaceContainerLow,
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable {
                                                showSearch = false
                                                showEmergency = false
                                                showAbout = true
                                            }
                                    ) {
                                        Column(modifier = Modifier.padding(12.dp)) {
                                            Text(if (isHi) faq.questionHi else faq.questionEn, fontWeight = FontWeight.SemiBold)
                                            Text(if (isHi) faq.answerHi else faq.answerEn, style = MaterialTheme.typography.bodySmall)
                                        }
                                    }
                                }
                            }
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = { showSearch = false }) { Text("Close") }
                    }
                )
            }

            // Educational Alerts Dialog
            if (showNotifications) {
                AlertDialog(
                    onDismissRequest = { showNotifications = false },
                    title = { Text(if (isHi) "सुरक्षा सूचनाएँ" else "Safety Alerts & Updates") },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            CyberCurriculum.notifications.forEach { (title, body) ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                                    border = BorderStroke(1.dp, ElectricCyan.copy(alpha = 0.2f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(title, style = MaterialTheme.typography.titleSmall, color = ElectricCyan, fontWeight = FontWeight.Bold)
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(body, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground)
                                    }
                                }
                            }
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = { showNotifications = false }) { Text("Done") }
                    }
                )
            }
        }
    }
}

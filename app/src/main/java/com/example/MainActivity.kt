package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Style
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.audio.TtsSpeaker
import com.example.notifications.NotificationHelper
import com.example.ui.navigation.BerandaRoute
import com.example.ui.navigation.GramatikaRoute
import com.example.ui.navigation.KartuRoute
import com.example.ui.navigation.KuisRoute
import com.example.ui.navigation.ProgresRoute
import com.example.ui.screens.FlashcardScreen
import com.example.ui.screens.GrammarScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.QuizScreen
import com.example.ui.theme.SoraLingoTheme
import com.example.ui.viewmodel.SoraLingoViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        NotificationHelper.ensureNotificationChannel(this)
        setContent {
            SoraLingoTheme {
                SoraLingoApp()
            }
        }
    }
}

private data class TopLevelDestination<T : Any>(
    val route: T,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

@Composable
fun SoraLingoApp(
    viewModel: SoraLingoViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val quizState by viewModel.quizState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current

    val showMessage: (String) -> Unit = remember(snackbarHostState, coroutineScope) {
        { message ->
            coroutineScope.launch {
                snackbarHostState.currentSnackbarData?.dismiss()
                snackbarHostState.showSnackbar(message)
            }
        }
    }

    val ttsSpeaker = remember(context) {
        TtsSpeaker(context) { unavailableMsg ->
            showMessage(unavailableMsg)
        }
    }

    DisposableEffect(ttsSpeaker) {
        onDispose { ttsSpeaker.shutdown() }
    }

    val destinations = remember {
        listOf(
            TopLevelDestination(
                route = BerandaRoute,
                label = "Beranda",
                selectedIcon = Icons.Rounded.Home,
                unselectedIcon = Icons.Outlined.Home,
                testTag = "nav_home"
            ),
            TopLevelDestination(
                route = KartuRoute,
                label = "Kartu",
                selectedIcon = Icons.Rounded.Style,
                unselectedIcon = Icons.Outlined.Style,
                testTag = "nav_cards"
            ),
            TopLevelDestination(
                route = GramatikaRoute,
                label = "Gramatika",
                selectedIcon = Icons.Rounded.AutoStories,
                unselectedIcon = Icons.Outlined.AutoStories,
                testTag = "nav_grammar"
            ),
            TopLevelDestination(
                route = KuisRoute,
                label = "Kuis",
                selectedIcon = Icons.Rounded.Quiz,
                unselectedIcon = Icons.Outlined.Quiz,
                testTag = "nav_quiz"
            ),
            TopLevelDestination(
                route = ProgresRoute,
                label = "Progres",
                selectedIcon = Icons.Rounded.BarChart,
                unselectedIcon = Icons.Outlined.BarChart,
                testTag = "nav_progress"
            ),
        )
    }

    fun navigateToTopLevel(route: Any) {
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useNavRail = maxWidth >= 600.dp

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = MaterialTheme.colorScheme.background,
            contentWindowInsets = WindowInsets.statusBars,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (!useNavRail) {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surface,
                        tonalElevation = 2.dp,
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        destinations.forEach { dest ->
                            val selected = currentDestination?.hasRoute(dest.route::class) == true
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateToTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = {
                                    Text(
                                        text = dest.label,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag(dest.testTag)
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
                if (useNavRail) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface,
                    ) {
                        destinations.forEach { dest ->
                            val selected = currentDestination?.hasRoute(dest.route::class) == true
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTopLevel(dest.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                        contentDescription = dest.label
                                    )
                                },
                                label = { Text(dest.label) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = MaterialTheme.colorScheme.primary,
                                    selectedTextColor = MaterialTheme.colorScheme.primary,
                                    indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                ),
                                modifier = Modifier.testTag(dest.testTag)
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = BerandaRoute,
                    modifier = Modifier.weight(1f)
                ) {
                    composable<BerandaRoute> {
                        HomeScreen(
                            uiState = uiState,
                            onSelectLanguage = viewModel::selectLanguage,
                            onSelectLevel = { level -> viewModel.selectLevel(level, showMessage) },
                            onStartPromotionExam = {
                                viewModel.startQuiz(com.example.data.model.QuizMode.LEVEL_EXAM)
                                navigateToTopLevel(KuisRoute)
                            },
                            onNavigateToCards = { navigateToTopLevel(KartuRoute) },
                            onNavigateToGrammar = { navigateToTopLevel(GramatikaRoute) },
                            onNavigateToQuiz = { navigateToTopLevel(KuisRoute) },
                            onNavigateToProgress = { navigateToTopLevel(ProgresRoute) },
                        )
                    }
                    composable<KartuRoute> {
                        FlashcardScreen(
                            uiState = uiState,
                            onSelectLanguage = viewModel::selectLanguage,
                            onSelectLevel = { level -> viewModel.selectLevel(level, showMessage) },
                            onSelectCategory = viewModel::selectCategory,
                            onSelectFilter = viewModel::selectFlashcardFilter,
                            onToggleRomaji = viewModel::toggleRomaji,
                            onRateCard = viewModel::rateFlashcard,
                            onSpeak = { text, lang -> ttsSpeaker.speak(text, lang) },
                        )
                    }
                    composable<GramatikaRoute> {
                        GrammarScreen(
                            uiState = uiState,
                            onSelectLanguage = viewModel::selectLanguage,
                            onSelectLevel = { level -> viewModel.selectLevel(level, showMessage) },
                            parseExamples = viewModel::parseGrammarExamples,
                            parseExercises = viewModel::parseGrammarExercises,
                            onCompleteLesson = viewModel::completeGrammarLesson,
                            onSpeak = { text, lang -> ttsSpeaker.speak(text, lang) },
                        )
                    }
                    composable<KuisRoute> {
                        QuizScreen(
                            uiState = uiState,
                            quizState = quizState,
                            onSelectLanguage = viewModel::selectLanguage,
                            onSelectLevel = { level -> viewModel.selectLevel(level, showMessage) },
                            onStartQuiz = { mode -> viewModel.startQuiz(mode) },
                            onSelectOption = viewModel::selectQuizOption,
                            onToggleToken = viewModel::toggleSentenceToken,
                            onRemoveTokenAt = viewModel::removeBuiltTokenAt,
                            onCheckAnswer = viewModel::checkQuizAnswer,
                            onAdvanceQuiz = viewModel::advanceQuiz,
                            onSwitchToUnlockedLevel = viewModel::switchToNewlyUnlockedLevel,
                            onExitQuiz = viewModel::exitQuiz,
                            onSpeak = { text, lang -> ttsSpeaker.speak(text, lang) },
                        )
                    }
                    composable<ProgresRoute> {
                        ProgressScreen(
                            uiState = uiState,
                            onSetDailyGoalXp = viewModel::setDailyGoalXp,
                            onUpdateReminder = viewModel::updateReminder,
                            onShowMessage = showMessage,
                        )
                    }
                }
            }
        }
    }
}

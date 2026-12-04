package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.AppDestination
import com.example.ui.screens.CanvaQuickResponseScreen
import com.example.ui.screens.MaterialsScreen
import com.example.ui.screens.PremiumPrepaidDialog
import com.example.ui.screens.QuizScreen
import com.example.ui.screens.SimulationsScreen
import com.example.ui.screens.SupportAndSettingsScreen
import com.example.ui.screens.WelcomeAuthScreen
import com.example.ui.theme.AllStudyTheme
import com.example.ui.viewmodel.AllStudyViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: AllStudyViewModel = viewModel()
            AllStudyRoot(viewModel = viewModel)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllStudyRoot(viewModel: AllStudyViewModel) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val quizState by viewModel.quizState.collectAsStateWithLifecycle()
    val qrState by viewModel.quickResponseState.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.statusBanner) {
        val msg = uiState.statusBanner
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusBanner()
        }
    }

    AllStudyTheme(
        darkTheme = uiState.preferences.darkTheme,
        fontScale = uiState.preferences.fontScale
    ) {
        if (uiState.isLoading) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            return@AllStudyTheme
        }

        val activeStudent = uiState.activeStudent
        if (activeStudent == null) {
            WelcomeAuthScreen(
                authFeedback = uiState.authFeedback,
                authIsError = uiState.authIsError,
                onLogin = viewModel::loginStudent,
                onRegister = viewModel::registerStudent
            )
            return@AllStudyTheme
        }

        if (uiState.currentDestination != AppDestination.MATERIALS) {
            BackHandler {
                viewModel.navigateTo(AppDestination.MATERIALS)
            }
        }

        if (quizState.showPremiumDialog && uiState.currentDestination != AppDestination.QUIZ) {
            PremiumPrepaidDialog(
                onDismiss = { viewModel.setShowPremiumDialog(false) },
                onActivate = viewModel::activatePremium
            )
        }

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 600.dp

            Image(
                painter = painterResource(id = R.drawable.img_library_3d_bg_1796369134517),
                contentDescription = "Latar ruang perpustakaan 3D modern dengan murid dan guru",
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        MaterialTheme.colorScheme.background.copy(
                            alpha = if (uiState.preferences.darkTheme) 0.78f else 0.58f
                        )
                    )
            )

            Scaffold(
                containerColor = Color.Transparent,
                contentWindowInsets = WindowInsets.safeDrawing,
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                topBar = {
                    CenterAlignedTopAppBar(
                        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f)
                        ),
                        title = {
                            Text(
                                text = "Media Damar • ${uiState.currentDestination.label}",
                                style = MaterialTheme.typography.titleLarge
                            )
                        },
                        actions = {
                            IconButton(
                                onClick = { viewModel.setShowPremiumDialog(true) },
                                modifier = Modifier.testTag("topbar_premium_button")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.WorkspacePremium,
                                    contentDescription = "Status Premium",
                                    tint = if (activeStudent.isPremium) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    )
                },
                bottomBar = {
                    if (!useRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f)
                        ) {
                            AppDestination.entries.forEach { dest ->
                                NavigationBarItem(
                                    selected = uiState.currentDestination == dest,
                                    onClick = { viewModel.navigateTo(dest) },
                                    icon = { Icon(destinationIcon(dest), contentDescription = dest.label) },
                                    label = { Text(dest.label) },
                                    modifier = Modifier.testTag("nav_${dest.route}")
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
                            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.92f),
                            modifier = Modifier.fillMaxHeight()
                        ) {
                            AppDestination.entries.forEach { dest ->
                                NavigationRailItem(
                                    selected = uiState.currentDestination == dest,
                                    onClick = { viewModel.navigateTo(dest) },
                                    icon = { Icon(destinationIcon(dest), contentDescription = dest.label) },
                                    label = { Text(dest.label) },
                                    modifier = Modifier.testTag("rail_${dest.route}")
                                )
                            }
                        }
                    }

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        contentAlignment = Alignment.TopCenter
                    ) {
                        Box(modifier = Modifier.widthIn(max = 880.dp).fillMaxSize()) {
                            when (uiState.currentDestination) {
                                AppDestination.MATERIALS -> {
                                    val totalXp = uiState.preferences.bonusXp +
                                        (activeStudent.lastScore / 2) +
                                        (uiState.quizHistory.size * 20)
                                    MaterialsScreen(
                                        studentName = activeStudent.displayName,
                                        preferredLevel = uiState.preferences.preferredLevel,
                                        contentViewMode = uiState.preferences.contentViewMode,
                                        totalXp = totalXp,
                                        watchedVideoIds = uiState.preferences.watchedVideoIds,
                                        quizAttemptsCount = uiState.quizHistory.size,
                                        bestQuickResponseMs = activeStudent.quickResponseBestMs,
                                        isPremiumUser = activeStudent.isPremium,
                                        onSelectLevel = viewModel::setPreferredLevel,
                                        onSelectViewMode = viewModel::setContentViewMode,
                                        onWatchVideoCompleted = viewModel::markVideoWatched,
                                        onOpenPremiumDialog = { viewModel.setShowPremiumDialog(true) }
                                    )
                                }

                                AppDestination.SIMULATIONS -> SimulationsScreen()

                                AppDestination.QUIZ -> QuizScreen(
                                    quizState = quizState,
                                    isPremiumUser = activeStudent.isPremium,
                                    instantFeedback = uiState.preferences.instantFeedback,
                                    onSelectSubjectFilter = viewModel::selectSubjectFilter,
                                    onSelectMcq = viewModel::selectMcqAnswer,
                                    onUpdateEssay = viewModel::updateEssayAnswer,
                                    onAutoSolveAll = viewModel::autoSolveAllQuestions,
                                    onSubmitQuiz = { viewModel.submitQuiz() },
                                    onResetQuiz = viewModel::resetQuiz,
                                    onShowPremiumDialog = viewModel::setShowPremiumDialog,
                                    onActivatePremium = viewModel::activatePremium
                                )

                                AppDestination.CANVA_RESPONSE -> CanvaQuickResponseScreen(
                                    qrState = qrState,
                                    bestTimeMs = activeStudent.quickResponseBestMs,
                                    onStartDrill = viewModel::startQuickResponseDrill,
                                    onAnswerDrill = viewModel::answerQuickResponse,
                                    onCopiedMessage = viewModel::showMessage
                                )

                                AppDestination.SUPPORT_SETTINGS -> SupportAndSettingsScreen(
                                    activeStudent = activeStudent,
                                    preferences = uiState.preferences,
                                    quizHistory = uiState.quizHistory,
                                    tickets = uiState.supportTickets,
                                    onSetDarkTheme = viewModel::setDarkTheme,
                                    onSetFontScale = viewModel::setFontScale,
                                    onSetDefaultPage = viewModel::setDefaultPage,
                                    onSetPreferredLevel = viewModel::setPreferredLevel,
                                    onSetInstantFeedback = viewModel::setInstantFeedback,
                                    onUpdatePassword = viewModel::updatePassword,
                                    onLogout = viewModel::logoutStudent,
                                    onOpenPremiumDialog = { viewModel.setShowPremiumDialog(true) },
                                    onDeactivatePremium = viewModel::deactivatePremium,
                                    onSubmitTicket = viewModel::submitSupportTicket,
                                    onCopiedMessage = viewModel::showMessage
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun destinationIcon(dest: AppDestination) = when (dest) {
    AppDestination.MATERIALS -> Icons.Default.MenuBook
    AppDestination.SIMULATIONS -> Icons.Default.Science
    AppDestination.QUIZ -> Icons.Default.Quiz
    AppDestination.CANVA_RESPONSE -> Icons.Default.Bolt
    AppDestination.SUPPORT_SETTINGS -> Icons.Default.Settings
}

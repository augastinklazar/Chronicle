package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.outlined.Archive
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Timeline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.ChronicleRepository
import com.example.data.cloud.CloudSyncDataSource
import com.example.data.cloud.attemptSilentGoogleSignIn
import com.example.data.cloud.authStateFlow
import com.example.data.curriculum.ContentPackLoader
import com.example.data.local.ChronicleDatabase
import com.example.ui.components.vintagePaperBackdrop
import com.example.ui.screens.ArchiveScreen
import com.example.ui.screens.JourneyMapScreen
import com.example.ui.screens.LessonFlowScreen
import com.example.ui.screens.ThesisDefenseScreen
import com.example.ui.screens.TimelineScreen
import com.example.ui.theme.ChronicleTheme
import com.example.ui.theme.DeepExhibitionCharcoal
import com.example.ui.theme.ExhibitionMarigold
import com.example.ui.theme.LuminousMarigold
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.viewmodel.ChronicleViewModel
import com.example.viewmodel.LessonSessionViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch

private const val ROUTE_JOURNEY = "journey"
private const val ROUTE_TIMELINE = "timeline"
private const val ROUTE_ARCHIVE = "archive"
private const val ROUTE_LESSON = "lesson/{lessonId}"
private const val ROUTE_THESIS = "thesis/{eraId}?preview={preview}"

private data class TopLevelDestination(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

private val TopDestinations = listOf(
    TopLevelDestination(ROUTE_JOURNEY, "Journey", Icons.Filled.Explore, Icons.Outlined.Explore),
    TopLevelDestination(ROUTE_TIMELINE, "Atlas", Icons.Filled.Timeline, Icons.Outlined.Timeline),
    TopLevelDestination(ROUTE_ARCHIVE, "Codex", Icons.Filled.Archive, Icons.Outlined.Archive)
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val appContext = applicationContext
        val contentPack = ContentPackLoader.getPack(appContext)
        val repository = ChronicleRepository(
            dao = ChronicleDatabase.getInstance(appContext).chronicleDao(),
            cloudSync = CloudSyncDataSource(appContext),
            contentPack = contentPack
        )

        setContent {
            ChronicleAppRoot(repository = repository)
        }
    }
}

@Composable
fun ChronicleAppRoot(repository: ChronicleRepository) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val chronicleViewModel: ChronicleViewModel = viewModel(
        key = "chronicle_main_vm",
        factory = viewModelFactory {
            initializer { ChronicleViewModel(repository) }
        }
    )

    val uiState by chronicleViewModel.chronicleState.collectAsStateWithLifecycle()
    val timelineState by chronicleViewModel.timelineState.collectAsStateWithLifecycle()
    val cloudState by chronicleViewModel.cloudState.collectAsStateWithLifecycle()
    val lastThesisResult by chronicleViewModel.lastThesisResult.collectAsStateWithLifecycle()

    val firebaseUser by Firebase.auth.authStateFlow()
        .collectAsStateWithLifecycle(initialValue = Firebase.auth.currentUser)

    LaunchedEffect(Unit) {
        val credentialManager = CredentialManager.create(context)
        attemptSilentGoogleSignIn(
            context = context,
            credentialManager = credentialManager,
            scope = scope,
            onAuthSuccess = { /* AuthStateListener triggers merge automatically */ },
            onUnauthenticated = { /* Stay seamlessly in offline local mode */ }
        )
    }

    LaunchedEffect(firebaseUser?.uid, firebaseUser?.displayName, firebaseUser?.email) {
        chronicleViewModel.onAuthUserChanged(
            uid = firebaseUser?.uid,
            displayName = firebaseUser?.displayName,
            email = firebaseUser?.email
        )
    }

    ChronicleTheme(polarity = uiState.themePolarity) {
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route
        val showPrimaryNav = currentRoute in setOf(ROUTE_JOURNEY, ROUTE_TIMELINE, ROUTE_ARCHIVE)

        val unlockedEraIds = remember(uiState.eras) {
            uiState.eras.filter { it.isUnlocked }.map { it.era.id }.toSet()
        }

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .vintagePaperBackdrop()
        ) {
            val useNavigationRail = maxWidth >= 600.dp

            val hasBottomDock = showPrimaryNav && !useNavigationRail
            Scaffold(
                containerColor = Color.Transparent,
                contentWindowInsets = if (hasBottomDock) {
                    WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Top)
                } else {
                    WindowInsets.safeDrawing
                },
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                bottomBar = {
                    if (hasBottomDock) {
                        ExhibitionNavigationDock(
                            currentRoute = currentRoute,
                            onNavigate = { route ->
                                navController.navigate(route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            }
                        )
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (showPrimaryNav && useNavigationRail) {
                        NavigationRail(containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)) {
                            TopDestinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = {
                                        navController.navigate(dest.route) {
                                            popUpTo(navController.graph.findStartDestination().id) {
                                                saveState = true
                                            }
                                            launchSingleTop = true
                                            restoreState = true
                                        }
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label
                                        )
                                    },
                                    label = { Text(dest.label) },
                                    modifier = Modifier.testTag("rail_${dest.route}")
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f)) {
                        NavHost(
                            navController = navController,
                            startDestination = ROUTE_JOURNEY
                        ) {
                            composable(ROUTE_JOURNEY) {
                                JourneyMapScreen(
                                    uiState = uiState,
                                    contentPack = chronicleViewModel.contentPack,
                                    cloudStatus = cloudState.syncStatus,
                                    onOpenLesson = { lessonId ->
                                        navController.navigate("lesson/$lessonId")
                                    },
                                    onOpenThesisDefense = { eraId, isPreview ->
                                        chronicleViewModel.clearLastThesisResult()
                                        navController.navigate("thesis/$eraId?preview=$isPreview")
                                    },
                                    onLockedEraClicked = { message ->
                                        scope.launch { snackbarHostState.showSnackbar(message) }
                                    }
                                )
                            }

                            composable(ROUTE_TIMELINE) {
                                TimelineScreen(
                                    state = timelineState,
                                    unlockedEraIds = unlockedEraIds,
                                    onToggleAtlasMode = chronicleViewModel::setTimelineAtlasMode,
                                    onTogglePinnedTrack = chronicleViewModel::togglePinnedTrack,
                                    onTimeSliceExplored = chronicleViewModel::onTimeSliceExplored,
                                    onSelectEra = chronicleViewModel::selectTimelineEra,
                                    onSelectRegion = chronicleViewModel::selectTimelineRegion,
                                    onSearchChange = chronicleViewModel::updateTimelineSearch,
                                    onOpenLesson = { lessonId ->
                                        navController.navigate("lesson/$lessonId")
                                    },
                                    onLockedLessonClicked = { message ->
                                        scope.launch { snackbarHostState.showSnackbar(message) }
                                    }
                                )
                            }

                            composable(ROUTE_ARCHIVE) {
                                ArchiveScreen(
                                    uiState = uiState,
                                    contentPack = chronicleViewModel.contentPack,
                                    cloudState = cloudState,
                                    onReviewCodex = chronicleViewModel::reviewCodexConcept,
                                    onDeleteAnnotation = chronicleViewModel::deleteSourceAnnotation,
                                    onSetThemePolarity = chronicleViewModel::setThemePolarity,
                                    onRemoveBookmark = chronicleViewModel::removeBookmark,
                                    onManualSync = { chronicleViewModel.triggerManualCloudSync() },
                                    onAuthError = { msg ->
                                        chronicleViewModel.reportAuthError(msg)
                                        scope.launch { snackbarHostState.showSnackbar(msg) }
                                    }
                                )
                            }

                            composable(
                                route = ROUTE_LESSON,
                                arguments = listOf(navArgument("lessonId") { type = NavType.StringType })
                            ) { entry ->
                                val lessonId = entry.arguments?.getString("lessonId") ?: "era1_neolithic"
                                val lessonVm: LessonSessionViewModel = viewModel(
                                    key = "lesson_session_$lessonId",
                                    factory = viewModelFactory {
                                        initializer {
                                            LessonSessionViewModel(
                                                lessonId = lessonId,
                                                repository = repository
                                            )
                                        }
                                    }
                                )
                                LessonFlowScreen(
                                    viewModel = lessonVm,
                                    onExitLesson = { navController.popBackStack() },
                                    onOpenNextLesson = { nextLessonId ->
                                        navController.navigate("lesson/$nextLessonId") {
                                            popUpTo(ROUTE_JOURNEY) { inclusive = false }
                                        }
                                    },
                                    onOpenThesisDefense = { eraId, isPreview ->
                                        chronicleViewModel.clearLastThesisResult()
                                        navController.navigate("thesis/$eraId?preview=$isPreview")
                                    }
                                )
                            }

                            composable(
                                route = ROUTE_THESIS,
                                arguments = listOf(
                                    navArgument("eraId") { type = NavType.StringType },
                                    navArgument("preview") {
                                        type = NavType.BoolType
                                        defaultValue = false
                                    }
                                )
                            ) { entry ->
                                val eraId = entry.arguments?.getString("eraId") ?: "era_1"
                                val isPreview = entry.arguments?.getBoolean("preview") ?: false
                                val unlockedCodexLessonIds = remember(uiState.codexItems) {
                                    uiState.codexItems.map { it.entity.lessonId }.toSet()
                                }
                                ThesisDefenseScreen(
                                    eraId = eraId,
                                    thesis = chronicleViewModel.contentPack.thesisByEraId[eraId],
                                    isPreviewMode = isPreview,
                                    unlockedCodexLessonIds = unlockedCodexLessonIds,
                                    existingDefense = uiState.thesisDefensesByEra[eraId],
                                    lastResult = lastThesisResult,
                                    onBack = {
                                        chronicleViewModel.clearLastThesisResult()
                                        navController.popBackStack()
                                    },
                                    onDefenseSubmitted = { defendedEraId, rigorScore, claimId, evidenceId, rebuttalId, previewFlag ->
                                        chronicleViewModel.submitThesisDefense(
                                            eraId = defendedEraId,
                                            rigorScore = rigorScore,
                                            selectedClaimId = claimId,
                                            selectedEvidenceId = evidenceId,
                                            selectedRebuttalId = rebuttalId,
                                            isPreviewMode = previewFlag
                                        )
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ExhibitionNavigationDock(
    currentRoute: String?,
    onNavigate: (String) -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val isDark = LocalChronicleDarkMode.current
    val marigold = if (isDark) LuminousMarigold else ExhibitionMarigold
    val activeInk = DeepExhibitionCharcoal

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 18.dp, vertical = 10.dp),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.surface.copy(alpha = 0.97f),
            border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.85f)),
            shadowElevation = 6.dp,
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 420.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 7.dp),
                horizontalArrangement = Arrangement.SpaceEvenly,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TopDestinations.forEach { dest ->
                    val selected = currentRoute == dest.route
                    val interactionSource = remember { MutableInteractionSource() }
                    val scale by animateFloatAsState(
                        targetValue = if (selected) 1.03f else 0.97f,
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioMediumBouncy,
                            stiffness = Spring.StiffnessMedium
                        ),
                        label = "dock_item_scale"
                    )
                    val contentColor by animateColorAsState(
                        targetValue = if (selected) activeInk else MaterialTheme.colorScheme.onSurfaceVariant,
                        label = "dock_item_color"
                    )

                    val pillMod = if (selected) {
                        Modifier
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                Brush.linearGradient(
                                    colors = listOf(
                                        marigold,
                                        marigold.copy(alpha = 0.88f)
                                    )
                                )
                            )
                    } else {
                        Modifier.clip(RoundedCornerShape(16.dp))
                    }

                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .graphicsLayer {
                                scaleX = scale
                                scaleY = scale
                            }
                            .then(pillMod)
                            .clickable(
                                interactionSource = interactionSource,
                                indication = null,
                                role = Role.Tab
                            ) {
                                if (!selected) {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    onNavigate(dest.route)
                                }
                            }
                            .testTag("nav_${dest.route}"),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                            contentDescription = dest.label,
                            tint = contentColor,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = dest.label,
                            style = MaterialTheme.typography.labelLarge,
                            color = contentColor,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                        )
                    }
                }
            }
        }
    }
}

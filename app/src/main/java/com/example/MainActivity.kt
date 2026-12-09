package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Archive
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.outlined.Archive
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Timeline
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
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
import com.example.data.curriculum.CourseRegistry
import com.example.data.local.ChronicleDatabase
import com.example.ui.components.tactileSpringPress
import com.example.ui.screens.ArchiveScreen
import com.example.ui.screens.CatalogScreen
import com.example.ui.screens.JourneyMapScreen
import com.example.ui.screens.LessonFlowScreen
import com.example.ui.screens.ThesisDefenseScreen
import com.example.ui.screens.TimelineScreen
import com.example.ui.theme.ChronicleMotion
import com.example.ui.theme.ChronicleTheme
import com.example.ui.theme.GoogleAmberDark
import com.example.ui.theme.GoogleBlueDarkContainer
import com.example.ui.theme.GoogleLavenderDarkContainer
import com.example.ui.theme.GoogleSkyDarkContainer
import com.example.ui.theme.LocalReducedMotion
import com.example.ui.theme.ObsidianContainer
import com.example.ui.theme.OnGoogleBlueDarkContainer
import com.example.ui.theme.OnGoogleLavenderDarkContainer
import com.example.ui.theme.OnGoogleSkyDarkContainer
import com.example.viewmodel.ChronicleViewModel
import com.example.viewmodel.LessonSessionViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import kotlinx.coroutines.launch

private const val ROUTE_CATALOG = "catalog"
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

private fun topTabOrder(route: String?): Int = when (route) {
    ROUTE_JOURNEY -> 0
    ROUTE_TIMELINE -> 1
    ROUTE_ARCHIVE -> 2
    else -> -1
}

private fun isImmersiveRoute(route: String?): Boolean =
    route == ROUTE_LESSON ||
        route == ROUTE_THESIS ||
        route?.startsWith("lesson/") == true ||
        route?.startsWith("thesis/") == true

private fun destinationPillColors(route: String): Pair<Color, Color> = when (route) {
    ROUTE_JOURNEY -> GoogleBlueDarkContainer to OnGoogleBlueDarkContainer
    ROUTE_TIMELINE -> GoogleSkyDarkContainer to OnGoogleSkyDarkContainer
    else -> GoogleLavenderDarkContainer to OnGoogleLavenderDarkContainer
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT)
        )

        val appContext = applicationContext
        val allPacks = ContentPackLoader.loadAllLivePacks(appContext)
        val worldPack = allPacks[CourseRegistry.COURSE_WORLD_HISTORY] ?: ContentPackLoader.getPack(appContext)
        val repository = ChronicleRepository(
            dao = ChronicleDatabase.getInstance(appContext).chronicleDao(),
            cloudSync = CloudSyncDataSource(appContext),
            contentPack = worldPack,
            packsByCourseId = allPacks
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

    ChronicleTheme(
        polarity = uiState.themePolarity,
        atmosphere = uiState.selectedAtmosphere
    ) {
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route
        val showPrimaryNav = currentRoute in setOf(ROUTE_JOURNEY, ROUTE_TIMELINE, ROUTE_ARCHIVE)
        val reducedMotion = LocalReducedMotion.current
        val haptic = LocalHapticFeedback.current

        val unlockedEraIds = remember(uiState.eras) {
            uiState.eras.filter { it.isUnlocked }.map { it.era.id }.toSet()
        }

        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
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
                            dueCodexCount = uiState.dueCodexCount,
                            onOpenCatalog = {
                                navController.navigate(ROUTE_CATALOG) {
                                    launchSingleTop = true
                                }
                            },
                            onNavigate = { route ->
                                navController.navigate(route) {
                                    popUpTo(ROUTE_JOURNEY) {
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
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surfaceContainer,
                            header = {
                                IconButton(
                                    onClick = {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        navController.navigate(ROUTE_CATALOG) {
                                            launchSingleTop = true
                                        }
                                    },
                                    modifier = Modifier.testTag("rail_catalog")
                                ) {
                                    Icon(
                                        imageVector = Icons.Filled.AutoStories,
                                        contentDescription = "Chronicle Library"
                                    )
                                }
                            }
                        ) {
                            TopDestinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                val (pillBg, pillFg) = destinationPillColors(dest.route)
                                val showDueDot = dest.route == ROUTE_ARCHIVE && uiState.dueCodexCount > 0
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = {
                                        if (!selected) {
                                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                            navController.navigate(dest.route) {
                                                popUpTo(ROUTE_JOURNEY) {
                                                    saveState = true
                                                }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        }
                                    },
                                    icon = {
                                        Box {
                                            Icon(
                                                imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                                contentDescription = dest.label
                                            )
                                            if (showDueDot) {
                                                Box(
                                                    modifier = Modifier
                                                        .align(Alignment.TopEnd)
                                                        .offset(x = 3.dp, y = (-2).dp)
                                                        .size(7.dp)
                                                        .clip(CircleShape)
                                                        .background(GoogleAmberDark)
                                                        .border(1.dp, ObsidianContainer, CircleShape)
                                                )
                                            }
                                        }
                                    },
                                    label = { Text(dest.label) },
                                    colors = NavigationRailItemDefaults.colors(
                                        indicatorColor = pillBg,
                                        selectedIconColor = pillFg,
                                        selectedTextColor = MaterialTheme.colorScheme.onSurface,
                                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                                    ),
                                    modifier = Modifier.testTag("rail_${dest.route}")
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f)) {
                        NavHost(
                            navController = navController,
                            startDestination = ROUTE_CATALOG,
                            enterTransition = {
                                val fromRoute = initialState.destination.route
                                val toRoute = targetState.destination.route
                                val fromTab = topTabOrder(fromRoute)
                                val toTab = topTabOrder(toRoute)
                                when {
                                    reducedMotion -> fadeIn(animationSpec = tween(140))
                                    isImmersiveRoute(toRoute) ->
                                        slideInVertically(animationSpec = ChronicleMotion.spatialSpring()) { it / 14 } +
                                            fadeIn(animationSpec = tween(280)) +
                                            scaleIn(
                                                initialScale = 0.97f,
                                                animationSpec = ChronicleMotion.spatialSpring()
                                            )
                                    fromTab >= 0 && toTab >= 0 -> {
                                        val dir = if (toTab >= fromTab) 1 else -1
                                        slideInHorizontally(animationSpec = ChronicleMotion.spatialSpring()) {
                                            dir * (it / 24)
                                        } + fadeIn(animationSpec = ChronicleMotion.effectStandard())
                                    }
                                    else ->
                                        fadeIn(animationSpec = tween(240)) +
                                            scaleIn(
                                                initialScale = 0.97f,
                                                animationSpec = ChronicleMotion.spatialSpring()
                                            )
                                }
                            },
                            exitTransition = {
                                val fromRoute = initialState.destination.route
                                val toRoute = targetState.destination.route
                                val fromTab = topTabOrder(fromRoute)
                                val toTab = topTabOrder(toRoute)
                                when {
                                    reducedMotion -> fadeOut(animationSpec = tween(100))
                                    isImmersiveRoute(toRoute) ->
                                        fadeOut(animationSpec = ChronicleMotion.effectFast()) +
                                            scaleOut(
                                                targetScale = 0.98f,
                                                animationSpec = ChronicleMotion.effectFast()
                                            )
                                    fromTab >= 0 && toTab >= 0 -> {
                                        val dir = if (toTab >= fromTab) 1 else -1
                                        slideOutHorizontally(animationSpec = ChronicleMotion.spatialSpring()) {
                                            -dir * (it / 24)
                                        } + fadeOut(animationSpec = ChronicleMotion.effectFast())
                                    }
                                    else -> fadeOut(animationSpec = tween(140))
                                }
                            },
                            popEnterTransition = {
                                val fromRoute = initialState.destination.route
                                val toRoute = targetState.destination.route
                                val fromTab = topTabOrder(fromRoute)
                                val toTab = topTabOrder(toRoute)
                                when {
                                    reducedMotion -> fadeIn(animationSpec = tween(140))
                                    isImmersiveRoute(fromRoute) ->
                                        fadeIn(animationSpec = ChronicleMotion.effectStandard()) +
                                            scaleIn(
                                                initialScale = 0.98f,
                                                animationSpec = ChronicleMotion.spatialSpring()
                                            )
                                    fromTab >= 0 && toTab >= 0 -> {
                                        val dir = if (toTab >= fromTab) 1 else -1
                                        slideInHorizontally(animationSpec = ChronicleMotion.spatialSpring()) {
                                            dir * (it / 24)
                                        } + fadeIn(animationSpec = ChronicleMotion.effectStandard())
                                    }
                                    else ->
                                        fadeIn(animationSpec = tween(240)) +
                                            scaleIn(
                                                initialScale = 0.97f,
                                                animationSpec = ChronicleMotion.spatialSpring()
                                            )
                                }
                            },
                            popExitTransition = {
                                val fromRoute = initialState.destination.route
                                val toRoute = targetState.destination.route
                                val fromTab = topTabOrder(fromRoute)
                                val toTab = topTabOrder(toRoute)
                                when {
                                    reducedMotion -> fadeOut(animationSpec = tween(100))
                                    isImmersiveRoute(fromRoute) ->
                                        slideOutVertically(animationSpec = ChronicleMotion.spatialSpring()) { it / 14 } +
                                            fadeOut(animationSpec = tween(220)) +
                                            scaleOut(
                                                targetScale = 0.97f,
                                                animationSpec = ChronicleMotion.effectFast()
                                            )
                                    fromTab >= 0 && toTab >= 0 -> {
                                        val dir = if (toTab >= fromTab) 1 else -1
                                        slideOutHorizontally(animationSpec = ChronicleMotion.spatialSpring()) {
                                            -dir * (it / 24)
                                        } + fadeOut(animationSpec = ChronicleMotion.effectFast())
                                    }
                                    else -> fadeOut(animationSpec = tween(140))
                                }
                            }
                        ) {
                            composable(ROUTE_CATALOG) {
                                CatalogScreen(
                                    uiState = uiState,
                                    cloudStatus = cloudState.syncStatus,
                                    onSelectCourse = { courseId ->
                                        chronicleViewModel.selectCourse(courseId)
                                        navController.navigate(ROUTE_JOURNEY) {
                                            launchSingleTop = true
                                        }
                                    },
                                    onSelectAtmosphere = chronicleViewModel::selectAtmosphere,
                                    onComingSoonClicked = { topicTitle ->
                                        scope.launch {
                                            snackbarHostState.showSnackbar(
                                                "$topicTitle is currently in archival curation — coming soon."
                                            )
                                        }
                                    }
                                )
                            }

                            composable(ROUTE_JOURNEY) {
                                JourneyMapScreen(
                                    uiState = uiState,
                                    contentPack = chronicleViewModel.packForCourse(uiState.activeCourseId),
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
                                    },
                                    onOpenCatalog = {
                                        navController.navigate(ROUTE_CATALOG) {
                                            launchSingleTop = true
                                        }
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
                                    contentPack = chronicleViewModel.packForCourse(uiState.activeCourseId),
                                    cloudState = cloudState,
                                    onReviewCodex = chronicleViewModel::reviewCodexConcept,
                                    onDeleteAnnotation = chronicleViewModel::deleteSourceAnnotation,
                                    onSetThemePolarity = chronicleViewModel::setThemePolarity,
                                    onRemoveBookmark = chronicleViewModel::removeBookmark,
                                    onManualSync = { chronicleViewModel.triggerManualCloudSync() },
                                    onAuthError = { msg ->
                                        chronicleViewModel.reportAuthError(msg)
                                        scope.launch { snackbarHostState.showSnackbar(msg) }
                                    },
                                    enrichmentLookup = repository::enrichmentForLesson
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
                                    thesis = chronicleViewModel.thesisForEra(eraId),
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
internal fun ExhibitionNavigationDock(
    currentRoute: String?,
    dueCodexCount: Int = 0,
    onOpenCatalog: () -> Unit = {},
    onNavigate: (String) -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val reducedMotion = LocalReducedMotion.current

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            color = ObsidianContainer.copy(alpha = 0.92f),
            shadowElevation = 10.dp,
            border = BorderStroke(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    colors = listOf(
                        Color.White.copy(alpha = 0.22f),
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.16f),
                        Color.White.copy(alpha = 0.06f)
                    )
                )
            )
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                val catalogInteraction = remember { MutableInteractionSource() }
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .tactileSpringPress(
                            interactionSource = catalogInteraction,
                            pressedScale = ChronicleMotion.PRESS_SCALE_CHIP
                        )
                        .clip(CircleShape)
                        .clickable(
                            interactionSource = catalogInteraction,
                            indication = LocalIndication.current,
                            role = Role.Button,
                            onClickLabel = "Open Chronicle Library"
                        ) {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onOpenCatalog()
                        }
                        .testTag("nav_catalog"),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.AutoStories,
                        contentDescription = "Chronicle Library",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(21.dp)
                    )
                }

                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(22.dp)
                        .background(Color.White.copy(alpha = 0.14f))
                )

                TopDestinations.forEach { dest ->
                    val selected = currentRoute == dest.route
                    val (pillBg, pillFg) = destinationPillColors(dest.route)
                    val showDueDot = dest.route == ROUTE_ARCHIVE && dueCodexCount > 0
                    val tabInteraction = remember(dest.route) { MutableInteractionSource() }

                    val containerColor by animateColorAsState(
                        targetValue = if (selected) pillBg else Color.Transparent,
                        animationSpec = ChronicleMotion.effectFast(),
                        label = "dock_pill_${dest.route}"
                    )
                    val iconTint by animateColorAsState(
                        targetValue = if (selected) pillFg else MaterialTheme.colorScheme.onSurfaceVariant,
                        animationSpec = ChronicleMotion.effectFast(),
                        label = "dock_icon_${dest.route}"
                    )
                    val textTint by animateColorAsState(
                        targetValue = if (selected) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                        animationSpec = ChronicleMotion.effectFast(),
                        label = "dock_text_${dest.route}"
                    )
                    val iconScale by animateFloatAsState(
                        targetValue = if (selected && !reducedMotion) 1.08f else 1.0f,
                        animationSpec = ChronicleMotion.snappySpring(),
                        label = "dock_scale_${dest.route}"
                    )

                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .tactileSpringPress(
                                interactionSource = tabInteraction,
                                pressedScale = ChronicleMotion.PRESS_SCALE_CHIP
                            )
                            .clip(RoundedCornerShape(22.dp))
                            .background(containerColor)
                            .clickable(
                                interactionSource = tabInteraction,
                                indication = LocalIndication.current,
                                role = Role.Tab,
                                onClickLabel = dest.label
                            ) {
                                if (!selected) {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    onNavigate(dest.route)
                                }
                            }
                            .padding(horizontal = 10.dp, vertical = 8.dp)
                            .testTag("nav_${dest.route}"),
                        horizontalArrangement = Arrangement.Center,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box {
                            Icon(
                                imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                contentDescription = dest.label,
                                tint = iconTint,
                                modifier = Modifier
                                    .size(20.dp)
                                    .graphicsLayer {
                                        scaleX = iconScale
                                        scaleY = iconScale
                                    }
                            )
                            if (showDueDot) {
                                Box(
                                    modifier = Modifier
                                        .align(Alignment.TopEnd)
                                        .offset(x = 3.dp, y = (-2).dp)
                                        .size(7.dp)
                                        .clip(CircleShape)
                                        .background(GoogleAmberDark)
                                        .border(1.dp, ObsidianContainer, CircleShape)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = dest.label,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
                            color = textTint,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

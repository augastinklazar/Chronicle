package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Route
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.CourseRegistry
import com.example.data.curriculum.LoadedContentPack
import com.example.data.local.LessonProgressEntity
import com.example.data.local.ThesisDefenseEntity
import com.example.model.EraProgressState
import com.example.model.HistoryLesson
import com.example.model.LessonEnrichment
import com.example.ui.components.AbsoluteBasicsPrimerSheet
import com.example.ui.components.AnimatedLivingPrismHero
import com.example.ui.components.ChronicleHaptics
import com.example.ui.components.CircularArchivalStamp
import com.example.ui.components.EditorialSpecRuleRow
import com.example.ui.components.EraIllustrationBanner
import com.example.ui.components.ExhibitionTicketFooter
import com.example.ui.components.GoogleFourColorDots
import com.example.ui.components.GradientProgressBar
import com.example.ui.components.HairlineCenterDotDivider
import com.example.ui.components.KineticCounterText
import com.example.ui.components.KineticHeadline
import com.example.ui.components.KnowledgeConstellationView
import com.example.ui.components.ManilaFolderTabItem
import com.example.ui.components.PremiumTemplateHeroCard
import com.example.ui.components.StackedManilaFolderTabs
import com.example.ui.components.TopographicContourCanvas
import com.example.ui.components.WaxSealBadge
import com.example.ui.components.premiumGradientTemplate
import com.example.ui.components.staggeredMotionReveal
import com.example.ui.components.tactileSpringPress
import com.example.ui.theme.ChronicleMotion
import com.example.ui.theme.CormorantDisplayFamily
import com.example.ui.theme.EraAccentPalette
import com.example.ui.theme.GoogleAmberDark
import com.example.ui.theme.GoogleCoralDark
import com.example.ui.theme.GoogleGreenDark
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalAtmosphereChoice
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.ui.theme.LocalReducedMotion
import com.example.ui.theme.ObsidianContainer
import com.example.ui.theme.coursePaletteFor
import com.example.ui.theme.eraAccentFor
import com.example.viewmodel.ChronicleUiState
import com.example.viewmodel.CloudSyncStatus
import com.example.viewmodel.CodexReviewItem

private sealed interface JourneyViewMode {
    data class FolderDossier(val eraId: String, val orderIndex: Int) : JourneyViewMode
    data object AllEras : JourneyViewMode
    data object Constellation : JourneyViewMode
}

@Composable
fun JourneyMapScreen(
    uiState: ChronicleUiState,
    contentPack: LoadedContentPack,
    cloudStatus: CloudSyncStatus,
    onOpenLesson: (String) -> Unit,
    onOpenThesisDefense: (eraId: String, isPreview: Boolean) -> Unit,
    onLockedEraClicked: (String) -> Unit,
    onOpenCatalog: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    val isDark = LocalChronicleDarkMode.current
    val reducedMotion = LocalReducedMotion.current
    val listState = rememberLazyListState()
    var showConstellation by remember { mutableStateOf(false) }
    var selectedConstellationTheme by remember { mutableStateOf("All Threads") }
    var showBeginnerPrimer by remember { mutableStateOf(false) }

    val activeCatalog = remember(uiState.activeCourseId) {
        CourseRegistry.catalogById(uiState.activeCourseId)
    }
    val nextLesson = uiState.nextRecommendedLessonId?.let {
        activeCatalog.lessonById(it) ?: CourseRegistry.findLesson(it)
    }
    val defaultEraId = nextLesson?.eraId ?: uiState.eras.firstOrNull()?.era?.id ?: activeCatalog.eras.first().id
    var selectedFolderEraId by rememberSaveable(uiState.activeCourseId) { mutableStateOf(defaultEraId) }
    var showAllErasStacked by rememberSaveable(uiState.activeCourseId) { mutableStateOf(false) }

    if (showBeginnerPrimer) {
        AbsoluteBasicsPrimerSheet(
            activeCourseId = uiState.activeCourseId,
            onDismiss = { showBeginnerPrimer = false },
            onStartFromBeginning = {
                onOpenLesson(activeCatalog.allLessons.first().id)
            }
        )
    }

    // Pre-index FSRS-4.5 retention cues once per codexItems change
    val codexByLessonId = remember(uiState.codexItems) {
        uiState.codexItems.groupBy { it.entity.lessonId }
    }
    val dueCountByEraId = remember(uiState.codexItems) {
        uiState.codexItems
            .filter { it.isDue }
            .groupingBy { it.entity.eraId }
            .eachCount()
    }

    val folderTabs = remember(uiState.eras, dueCountByEraId, isDark) {
        uiState.eras.map { eraState ->
            val accent = eraAccentFor(eraState.era.id, isDark)
            ManilaFolderTabItem(
                id = eraState.era.id,
                label = "ERA ${eraState.era.romanNumeral}",
                badge = "${eraState.completedLessons}/${eraState.totalLessons}",
                stockColor = accent.folderStock,
                gradientColors = accent.gradientColors,
                showDotIndicator = (dueCountByEraId[eraState.era.id] ?: 0) > 0,
                dotColor = GoogleAmberDark
            )
        }
    }

    val activeEraState = uiState.eras.firstOrNull { it.era.id == selectedFolderEraId }
        ?: uiState.eras.firstOrNull()
    val activeEraAccent = remember(activeEraState?.era?.id, isDark) {
        eraAccentFor(activeEraState?.era?.id ?: defaultEraId, isDark)
    }
    val atmosphere = LocalAtmosphereChoice.current
    val useEraTints = atmosphere.fixedTemplate == null

    val viewMode: JourneyViewMode = when {
        showConstellation -> JourneyViewMode.Constellation
        showAllErasStacked -> JourneyViewMode.AllEras
        else -> JourneyViewMode.FolderDossier(
            eraId = activeEraState?.era?.id ?: defaultEraId,
            orderIndex = activeEraState?.era?.orderIndex ?: 1
        )
    }

    val showFloatingMiniHeader by remember {
        derivedStateOf { listState.firstVisibleItemIndex >= 3 }
    }
    val mastheadScrollOffsetProvider: () -> Float = {
        if (listState.firstVisibleItemIndex == 0) {
            listState.firstVisibleItemScrollOffset.toFloat()
        } else {
            0f
        }
    }
    val eraBannerParallaxForKey: (String) -> (() -> Float) = { itemKey ->
        {
            val itemInfo = listState.layoutInfo.visibleItemsInfo.firstOrNull { it.key == itemKey }
            if (itemInfo != null) (-itemInfo.offset).toFloat() else 0f
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .premiumGradientTemplate(
                style = atmosphere.resolve(activeEraAccent.preferredTemplate),
                intensity = 0.42f,
                scrimOverlay = false,
                voidTint = if (useEraTints) activeEraAccent.voidColor else null,
                midTint = if (useEraTints) activeEraAccent.midColor else null,
                luminousTint = if (useEraTints) activeEraAccent.luminousColor else null,
                animate = !reducedMotion
            ),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .testTag("journey_map_list"),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            // 1. Deep Exhibition Charcoal Masthead + Parallax Contours & Stamp
            item(key = "masthead") {
                ExhibitionCharcoalMasthead(
                    courseId = uiState.activeCourseId,
                    courseTitle = uiState.activeCourseTitle,
                    courseSpanLabel = uiState.activeCourseSpanLabel,
                    streakDays = uiState.stats.currentStreakDays,
                    totalXp = uiState.stats.totalXp,
                    dueCodexCount = uiState.dueCodexCount,
                    completedLessons = uiState.totalCompletedLessons,
                    totalLessons = uiState.totalLessonsCount,
                    cloudStatus = cloudStatus,
                    activeTierLabel = "${uiState.activeTier.title} · ${uiState.activeTier.identity}",
                    scrollOffsetPxProvider = mastheadScrollOffsetProvider,
                    onOpenCatalog = {
                        ChronicleHaptics.tick(haptic)
                        onOpenCatalog()
                    },
                    onOpenBeginnerGuide = {
                        ChronicleHaptics.tick(haptic)
                        showBeginnerPrimer = true
                    },
                    modifier = Modifier.padding(bottom = 14.dp)
                )
            }

            // 2. Compact Above-the-Fold Featured Continue Hero Card
            if (!showConstellation && nextLesson != null) {
                item(key = "continue_card") {
                    ExhibitionFeaturedHeroCard(
                        lesson = nextLesson,
                        enrichment = contentPack.enrichmentsByLessonId[nextLesson.id],
                        isFirstLaunch = uiState.totalCompletedLessons == 0,
                        lessonNumber = (activeCatalog.allLessons.indexOfFirst { it.id == nextLesson.id } + 1)
                            .coerceAtLeast(1),
                        totalLessons = uiState.totalLessonsCount,
                        onOpenLesson = { onOpenLesson(nextLesson.id) },
                        modifier = Modifier.padding(bottom = 14.dp)
                    )
                }
            }

            // 3. Mode Switcher (Folder Dossiers | Constellation | All Eras)
            item(key = "map_mode_switcher") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilterChip(
                        selected = !showConstellation && !showAllErasStacked,
                        onClick = {
                            ChronicleHaptics.tick(haptic)
                            showConstellation = false
                            showAllErasStacked = false
                        },
                        label = { Text("Eras") },
                        leadingIcon = { Icon(Icons.Default.Route, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            selectedLeadingIconColor = MaterialTheme.colorScheme.onSecondaryContainer
                        ),
                        modifier = Modifier.testTag("map_mode_path")
                    )
                    FilterChip(
                        selected = showConstellation,
                        onClick = {
                            ChronicleHaptics.tick(haptic)
                            showConstellation = true
                        },
                        label = { Text("Constellation") },
                        leadingIcon = { Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
                            selectedLeadingIconColor = MaterialTheme.colorScheme.onSecondaryContainer
                        ),
                        modifier = Modifier.testTag("map_mode_constellation")
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    if (!showConstellation) {
                        Text(
                            text = if (showAllErasStacked) "Tab View" else "All ${uiState.eras.size} Eras",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier
                                .clip(RoundedCornerShape(16.dp))
                                .clickable {
                                    ChronicleHaptics.tick(haptic)
                                    showAllErasStacked = !showAllErasStacked
                                }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                                .testTag("toggle_all_eras_view")
                        )
                    }
                }
            }

            // 4. Era Folder Tabs (kept stationary above the AnimatedContent body when in FolderDossier mode)
            if (!showConstellation && !showAllErasStacked && activeEraState != null) {
                item(key = "era_folder_tabs_strip") {
                    StackedManilaFolderTabs(
                        tabs = folderTabs,
                        selectedId = activeEraState.era.id,
                        onSelect = { selectedFolderEraId = it },
                        testTagPrefix = "era_folder_tab",
                        modifier = Modifier.padding(bottom = 10.dp)
                    )
                }
            }

            // 5. Animated Mode / Era Body Transition
            item(key = "journey_view_mode_stage") {
                AnimatedContent(
                    targetState = viewMode,
                    transitionSpec = {
                        when {
                            reducedMotion -> fadeIn(ChronicleMotion.effectFast()) togetherWith
                                fadeOut(ChronicleMotion.effectFast())
                            initialState is JourneyViewMode.FolderDossier && targetState is JourneyViewMode.FolderDossier -> {
                                val fromOrder = (initialState as JourneyViewMode.FolderDossier).orderIndex
                                val toOrder = (targetState as JourneyViewMode.FolderDossier).orderIndex
                                val dir = if (toOrder >= fromOrder) 1 else -1
                                (slideInHorizontally(ChronicleMotion.spatialSpring()) { width -> dir * (width / 10) } +
                                    fadeIn(ChronicleMotion.effectStandard())) togetherWith
                                    (slideOutHorizontally(ChronicleMotion.spatialSpring()) { width -> -dir * (width / 10) } +
                                        fadeOut(ChronicleMotion.effectFast()))
                            }
                            targetState is JourneyViewMode.Constellation -> {
                                (scaleIn(
                                    initialScale = 0.97f,
                                    animationSpec = ChronicleMotion.spatialSpring()
                                ) + fadeIn(ChronicleMotion.effectStandard())) togetherWith
                                    fadeOut(ChronicleMotion.effectFast())
                            }
                            else -> {
                                fadeIn(ChronicleMotion.effectStandard()) togetherWith
                                    fadeOut(ChronicleMotion.effectFast())
                            }
                        }
                    },
                    label = "journey_mode_transition"
                ) { mode ->
                    when (mode) {
                        JourneyViewMode.Constellation -> {
                            KnowledgeConstellationView(
                                selectedTheme = selectedConstellationTheme,
                                contentPack = contentPack,
                                progressMap = uiState.progressByLessonId,
                                causalLinks = uiState.causalLinks,
                                recommendedLessonId = uiState.nextRecommendedLessonId,
                                onSelectTheme = { selectedConstellationTheme = it },
                                onOpenLesson = onOpenLesson,
                                activeCourseId = uiState.activeCourseId,
                                modifier = Modifier.padding(bottom = 16.dp)
                            )
                        }

                        is JourneyViewMode.FolderDossier -> {
                            val dossierEra = uiState.eras.firstOrNull { it.era.id == mode.eraId }
                                ?: activeEraState
                            if (dossierEra != null) {
                                EraDossierCard(
                                    eraState = dossierEra,
                                    contentPack = contentPack,
                                    progressMap = uiState.progressByLessonId,
                                    codexByLessonId = codexByLessonId,
                                    thesisDefense = uiState.thesisDefensesByEra[dossierEra.era.id],
                                    recommendedLessonId = uiState.nextRecommendedLessonId,
                                    parallaxOffsetPxProvider = eraBannerParallaxForKey("journey_view_mode_stage"),
                                    onOpenLesson = onOpenLesson,
                                    onOpenThesisDefense = onOpenThesisDefense,
                                    onLockedEraClicked = onLockedEraClicked,
                                    modifier = Modifier.padding(bottom = 16.dp)
                                )
                            }
                        }

                        JourneyViewMode.AllEras -> {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "COMPLETE CURRICULUM · ${uiState.eras.size} ERAS",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontFamily = JetBrainsMonoFamily,
                                    color = MaterialTheme.colorScheme.secondary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${uiState.totalCompletedLessons}/${uiState.totalLessonsCount} sealed",
                                    style = MaterialTheme.typography.labelSmall,
                                    fontFamily = JetBrainsMonoFamily,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }

            // 6. Flattened Lazy Chapter Path in "All Eras" mode (true LazyColumn recycling + animateItem)
            if (viewMode is JourneyViewMode.AllEras) {
                uiState.eras.forEach { eraState ->
                    val era = eraState.era
                    val headerKey = "all_era_header_${era.id}"
                    item(key = headerKey) {
                        FlattenedEraDossierHeader(
                            eraState = eraState,
                            parallaxOffsetPxProvider = eraBannerParallaxForKey(headerKey),
                            modifier = Modifier.animateItem()
                        )
                    }

                    itemsIndexed(
                        items = era.lessons,
                        key = { _, lesson -> "all_era_node_${era.id}_${lesson.id}" }
                    ) { index, lesson ->
                        val accent = eraAccentFor(era.id, isDark)
                        val isCompleted = uiState.progressByLessonId[lesson.id]?.completed == true
                        val isOpenEntry = lesson.orderInEra == 1 && !eraState.isUnlocked
                        val isPlayable = eraState.isUnlocked || lesson.orderInEra == 1
                        val isRecommended = lesson.id == uiState.nextRecommendedLessonId
                        val alignRight = index % 2 == 1

                        FlattenedEraDossierMiddleSlice(
                            modifier = Modifier.animateItem()
                        ) {
                            ExhibitionChapterNodeRow(
                                chapterNumber = index + 1,
                                lesson = lesson,
                                enrichment = contentPack.enrichmentsByLessonId[lesson.id],
                                lessonCodexItems = codexByLessonId[lesson.id].orEmpty(),
                                eraAccent = accent,
                                isUnlocked = isPlayable,
                                isCompleted = isCompleted,
                                isRecommended = isRecommended,
                                isOpenEntry = isOpenEntry,
                                alignRight = alignRight,
                                onClick = {
                                    if (isPlayable) onOpenLesson(lesson.id)
                                    else onLockedEraClicked(
                                        eraState.unlockRequirementText
                                            ?: "Complete Chapter 1 of Era ${era.romanNumeral} or finish the prior era to unlock."
                                    )
                                }
                            )
                            if (index < era.lessons.lastIndex) {
                                CartographicPathConnector(
                                    fromRightToLeft = alignRight,
                                    isCompletedTrail = isCompleted && isPlayable,
                                    accent = accent
                                )
                            }
                        }
                    }

                    item(key = "all_era_footer_${era.id}") {
                        FlattenedEraDossierFooter(
                            eraState = eraState,
                            hasThesis = contentPack.thesisByEraId.containsKey(era.id),
                            thesisDefense = uiState.thesisDefensesByEra[era.id],
                            onOpenThesisDefense = onOpenThesisDefense,
                            modifier = Modifier
                                .animateItem()
                                .padding(bottom = 16.dp)
                        )
                    }
                }
            }

            item(key = "footer_colophon") {
                OpenScholarshipColophon(
                    packVersion = uiState.contentPackVersion,
                    totalLessons = uiState.totalLessonsCount,
                    courseSpanLabel = uiState.activeCourseSpanLabel
                )
            }
        }

        // Frosted Obsidian Floating Mini-Header when scrolled past masthead & hero
        AnimatedVisibility(
            visible = showFloatingMiniHeader,
            enter = if (reducedMotion) {
                fadeIn(ChronicleMotion.effectFast())
            } else {
                slideInVertically(ChronicleMotion.spatialSpring()) { -it } + fadeIn(ChronicleMotion.effectFast())
            },
            exit = if (reducedMotion) {
                fadeOut(ChronicleMotion.effectFast())
            } else {
                slideOutVertically(ChronicleMotion.spatialSpring()) { -it } + fadeOut(ChronicleMotion.effectFast())
            },
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .widthIn(max = 680.dp)
                .padding(horizontal = 16.dp, vertical = 10.dp)
        ) {
            JourneyFloatingMiniHeader(
                courseTitle = uiState.activeCourseTitle,
                activeEraRoman = activeEraState?.era?.romanNumeral,
                activeEraColor = activeEraAccent.primary,
                dueCodexCount = uiState.dueCodexCount,
                onOpenCatalog = {
                    ChronicleHaptics.tick(haptic)
                    onOpenCatalog()
                }
            )
        }
    }
}

@Composable
private fun JourneyFloatingMiniHeader(
    courseTitle: String,
    activeEraRoman: String?,
    activeEraColor: Color,
    dueCodexCount: Int,
    onOpenCatalog: () -> Unit
) {
    val catalogInteraction = remember { MutableInteractionSource() }
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = ObsidianContainer.copy(alpha = 0.92f),
        shadowElevation = 8.dp,
        border = BorderStroke(
            width = 1.dp,
            brush = Brush.verticalGradient(
                listOf(
                    Color.White.copy(alpha = 0.22f),
                    activeEraColor.copy(alpha = 0.24f),
                    Color.White.copy(alpha = 0.06f)
                )
            )
        ),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("journey_floating_mini_header")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 14.dp, end = 6.dp, top = 4.dp, bottom = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = courseTitle,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )

            if (!activeEraRoman.isNullOrBlank()) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = activeEraColor.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, activeEraColor.copy(alpha = 0.36f))
                ) {
                    Text(
                        text = "ERA $activeEraRoman",
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = JetBrainsMonoFamily,
                        color = activeEraColor,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

            if (dueCodexCount > 0) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = GoogleAmberDark.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, GoogleAmberDark.copy(alpha = 0.42f))
                ) {
                    Text(
                        text = "$dueCodexCount due",
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = JetBrainsMonoFamily,
                        color = GoogleAmberDark,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
            }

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
                        onClick = onOpenCatalog
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.AutoStories,
                    contentDescription = "Switch course in Chronicle Library",
                    tint = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.size(19.dp)
                )
            }
        }
    }
}

@Composable
private fun ExhibitionCharcoalMasthead(
    courseId: String,
    courseTitle: String,
    courseSpanLabel: String,
    streakDays: Int,
    totalXp: Int,
    dueCodexCount: Int,
    completedLessons: Int,
    totalLessons: Int,
    cloudStatus: CloudSyncStatus,
    activeTierLabel: String,
    scrollOffsetPxProvider: () -> Float,
    onOpenCatalog: () -> Unit,
    onOpenBeginnerGuide: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isIndianCourse = courseId == CourseRegistry.COURSE_INDIAN_HISTORY
    val isDark = LocalChronicleDarkMode.current
    val reducedMotion = LocalReducedMotion.current
    val atmosphere = LocalAtmosphereChoice.current
    val coursePalette = remember(courseId, isDark) { coursePaletteFor(courseId, isDark) }
    val headerShape = RoundedCornerShape(28.dp)
    val useCourseTints = atmosphere.fixedTemplate == null

    PremiumTemplateHeroCard(
        style = atmosphere.resolve(coursePalette.preferredTemplate),
        shape = headerShape,
        intensity = 0.72f,
        scrimOverlay = true,
        voidTint = if (useCourseTints) coursePalette.voidColor else null,
        midTint = if (useCourseTints) coursePalette.midColor else null,
        luminousTint = if (useCourseTints) coursePalette.luminousColor else null,
        accentGlowColor = coursePalette.primary,
        animate = !reducedMotion,
        showContours = false,
        modifier = modifier
            .fillMaxWidth()
            .staggeredMotionReveal(index = 0, key = courseId)
    ) {
        TopographicContourCanvas(
            lineColor = coursePalette.primary,
            ridgeCount = 5,
            alphaBase = 0.16f,
            modifier = Modifier
                .fillMaxWidth()
                .height(140.dp)
                .align(Alignment.BottomCenter)
                .graphicsLayer {
                    translationY = if (reducedMotion) 0f else (scrollOffsetPxProvider() * 0.25f).coerceIn(-36f, 36f)
                }
        )

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Color(0xFF090B0F).copy(alpha = 0.52f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.20f)),
                    modifier = Modifier
                        .clickable(role = Role.Button, onClick = onOpenCatalog)
                        .testTag("switch_course_library_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoStories,
                            contentDescription = "Open Chronicle Library",
                            tint = Color.White,
                            modifier = Modifier.size(15.dp)
                        )
                        Text(
                            text = "Library · Switch",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }

                GoogleFourColorDots(dotSize = 5.dp)
            }

            Spacer(modifier = Modifier.height(9.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = courseSpanLabel,
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = JetBrainsMonoFamily,
                        color = coursePalette.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    KineticHeadline(
                        text = courseTitle,
                        style = MaterialTheme.typography.displayMedium,
                        color = Color.White,
                        staggerDelayMs = 40L
                    )
                }

                Spacer(modifier = Modifier.width(8.dp))

                val isPolityCourse = courseId == CourseRegistry.COURSE_INDIAN_POLITY
                val isComparativePolity = courseId == CourseRegistry.COURSE_COMPARATIVE_POLITY
                val isConstitutionalTheory = courseId == CourseRegistry.COURSE_CONSTITUTIONAL_THEORY
                val isGovernanceGlobal = courseId == CourseRegistry.COURSE_GOVERNANCE_GLOBAL
                val isLogicEpistemology = courseId == CourseRegistry.COURSE_LOGIC_EPISTEMOLOGY
                val isEthicsMoral = courseId == CourseRegistry.COURSE_ETHICS_MORAL
                val isMetaphysicsMind = courseId == CourseRegistry.COURSE_METAPHYSICS_MIND
                val isGlobalPhilosophy = courseId == CourseRegistry.COURSE_GLOBAL_PHILOSOPHY
                CircularArchivalStamp(
                    topLabel = when {
                        isGlobalPhilosophy -> "GLB"
                        isMetaphysicsMind -> "MND"
                        isEthicsMoral -> "ETH"
                        isLogicEpistemology -> "PHI"
                        isGovernanceGlobal -> "GOV"
                        isConstitutionalTheory -> "LAW"
                        isComparativePolity -> "CMP"
                        isPolityCourse -> "POL"
                        isIndianCourse -> "IND"
                        else -> "WLD"
                    },
                    bottomLabel = when {
                        isGlobalPhilosophy -> "600B"
                        isMetaphysicsMind -> "480B"
                        isEthicsMoral -> "350B"
                        isLogicEpistemology -> "395B"
                        isGovernanceGlobal -> "1854"
                        isConstitutionalTheory -> "1215"
                        isComparativePolity -> "1648"
                        isPolityCourse -> "1950"
                        isIndianCourse -> "30K+"
                        else -> "70K"
                    },
                    inkColor = Color.White,
                    accentColor = Color.White,
                    size = 54.dp,
                    modifier = Modifier.graphicsLayer {
                        translationY = if (reducedMotion) 0f else (scrollOffsetPxProvider() * 0.25f).coerceIn(-30f, 30f)
                    }
                )
            }

            Spacer(modifier = Modifier.height(9.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Color(0xFF090B0F).copy(alpha = 0.50f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.16f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocalFireDepartment,
                            contentDescription = "Streak",
                            tint = GoogleAmberDark,
                            modifier = Modifier.size(13.dp)
                        )
                        KineticCounterText(
                            targetValue = streakDays,
                            suffix = "d",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.SemiBold
                            ),
                            color = Color.White
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Color(0xFF090B0F).copy(alpha = 0.50f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.16f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Stars,
                            contentDescription = "Scholar XP",
                            tint = GoogleGreenDark,
                            modifier = Modifier.size(13.dp)
                        )
                        KineticCounterText(
                            targetValue = totalXp,
                            suffix = " XP",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontWeight = FontWeight.SemiBold
                            ),
                            color = Color.White
                        )
                    }
                }

                if (dueCodexCount > 0) {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = GoogleAmberDark.copy(alpha = 0.18f),
                        border = BorderStroke(1.dp, GoogleAmberDark.copy(alpha = 0.55f)),
                        modifier = Modifier.testTag("masthead_due_codex_pill")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Psychology,
                                contentDescription = "FSRS reviews due",
                                tint = GoogleAmberDark,
                                modifier = Modifier.size(13.dp)
                            )
                            Text(
                                text = "$dueCodexCount due",
                                style = MaterialTheme.typography.labelSmall,
                                fontFamily = JetBrainsMonoFamily,
                                color = GoogleAmberDark,
                                fontWeight = FontWeight.Bold,
                                maxLines = 1
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.weight(1f))

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = Color(0xFF090B0F).copy(alpha = 0.64f),
                    border = BorderStroke(1.dp, coursePalette.primary.copy(alpha = 0.52f)),
                    modifier = Modifier
                        .clickable(role = Role.Button, onClick = onOpenBeginnerGuide)
                        .testTag("open_beginner_primer_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.HelpOutline,
                            contentDescription = "History in 60 seconds starter guide",
                            tint = coursePalette.primary,
                            modifier = Modifier.size(13.dp)
                        )
                        Text(
                            text = "60s Guide",
                            style = MaterialTheme.typography.labelMedium,
                            color = Color.White,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Merged single mono rule bar: Sync status · Tier · Sealed count
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(1.dp)
                    .background(Color.White.copy(alpha = 0.14f))
            )
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    val syncIcon = if (cloudStatus == CloudSyncStatus.SYNCED) Icons.Default.CloudDone else Icons.Default.OfflinePin
                    Icon(
                        imageVector = syncIcon,
                        contentDescription = null,
                        tint = GoogleGreenDark,
                        modifier = Modifier.size(13.dp)
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    Text(
                        text = activeTierLabel,
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = JetBrainsMonoFamily,
                        color = Color.White.copy(alpha = 0.86f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "$completedLessons / $totalLessons sealed",
                    style = MaterialTheme.typography.labelSmall,
                    fontFamily = JetBrainsMonoFamily,
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1
                )
            }
        }
    }
}

/**
 * Compact Living Prism Featured Continue Card tuned so mode switcher and folder tabs stay visible above the fold.
 */
@Composable
private fun ExhibitionFeaturedHeroCard(
    lesson: HistoryLesson,
    enrichment: LessonEnrichment?,
    isFirstLaunch: Boolean,
    lessonNumber: Int,
    totalLessons: Int,
    onOpenLesson: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = LocalChronicleDarkMode.current
    val eraAccent = remember(lesson.eraId, isDark) { eraAccentFor(lesson.eraId, isDark) }
    val folioIndex = lessonNumber.toString().padStart(2, '0')

    AnimatedLivingPrismHero(
        shape = RoundedCornerShape(26.dp),
        overrideColors = listOf(eraAccent.voidColor, eraAccent.midColor, eraAccent.luminousColor),
        templateStyle = eraAccent.preferredTemplate,
        intensity = 0.95f,
        showContours = true,
        modifier = modifier
            .fillMaxWidth()
            .staggeredMotionReveal(index = 1, key = lesson.id)
            .testTag("continue_story_card")
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(20.dp),
                        color = Color.White.copy(alpha = 0.20f)
                    ) {
                        Text(
                            text = if (isFirstLaunch) "START FROM ZERO" else "CONTINUE LEARNING",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 3.dp)
                        )
                    }
                    if (enrichment != null) {
                        Text(
                            text = "${lesson.readMinutes}m · 90s audio",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = JetBrainsMonoFamily,
                            color = Color.White.copy(alpha = 0.80f),
                            maxLines = 1
                        )
                    }
                }
                Text(
                    text = folioIndex,
                    fontFamily = CormorantDisplayFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 28.sp,
                    lineHeight = 30.sp,
                    color = Color.White.copy(alpha = 0.86f)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))
            KineticHeadline(
                text = lesson.title,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                staggerDelayMs = 34L
            )

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = lesson.hookQuestion,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White.copy(alpha = 0.92f),
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(12.dp))

            ExhibitionTicketFooter(
                catalogCode = "Chapter $folioIndex of $totalLessons · ${lesson.region}",
                dateStamp = lesson.dateLabel,
                ctaText = if (isFirstLaunch) "Begin First Story" else "Continue Story",
                ticketColor = Color(0xFF0B0E16).copy(alpha = 0.88f),
                inkColor = Color.White,
                onClick = onOpenLesson,
                modifier = Modifier.testTag("open_next_story_button")
            )
        }
    }
}

@Composable
private fun EraDossierCard(
    eraState: EraProgressState,
    contentPack: LoadedContentPack,
    progressMap: Map<String, LessonProgressEntity>,
    codexByLessonId: Map<String, List<CodexReviewItem>>,
    thesisDefense: ThesisDefenseEntity?,
    recommendedLessonId: String?,
    parallaxOffsetPxProvider: () -> Float,
    onOpenLesson: (String) -> Unit,
    onOpenThesisDefense: (eraId: String, isPreview: Boolean) -> Unit,
    onLockedEraClicked: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val era = eraState.era
    val accent = eraAccentFor(era.id, LocalChronicleDarkMode.current)

    Surface(
        shape = RoundedCornerShape(26.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)),
        tonalElevation = 1.dp,
        modifier = modifier
            .fillMaxWidth()
            .testTag("era_card_${era.id}")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            EraDossierHeaderContent(
                eraState = eraState,
                parallaxOffsetPxProvider = parallaxOffsetPxProvider
            )

            Column(modifier = Modifier.padding(horizontal = 18.dp)) {
                era.lessons.forEachIndexed { index, lesson ->
                    val isCompleted = progressMap[lesson.id]?.completed == true
                    val isOpenEntry = lesson.orderInEra == 1 && !eraState.isUnlocked
                    val isPlayable = eraState.isUnlocked || lesson.orderInEra == 1
                    val isRecommended = lesson.id == recommendedLessonId
                    val alignRight = index % 2 == 1

                    ExhibitionChapterNodeRow(
                        chapterNumber = index + 1,
                        lesson = lesson,
                        enrichment = contentPack.enrichmentsByLessonId[lesson.id],
                        lessonCodexItems = codexByLessonId[lesson.id].orEmpty(),
                        eraAccent = accent,
                        isUnlocked = isPlayable,
                        isCompleted = isCompleted,
                        isRecommended = isRecommended,
                        isOpenEntry = isOpenEntry,
                        alignRight = alignRight,
                        onClick = {
                            if (isPlayable) onOpenLesson(lesson.id)
                            else onLockedEraClicked(
                                eraState.unlockRequirementText
                                    ?: "Complete Chapter 1 of Era ${era.romanNumeral} or finish the prior era to unlock."
                            )
                        }
                    )

                    if (index < era.lessons.lastIndex) {
                        CartographicPathConnector(
                            fromRightToLeft = alignRight,
                            isCompletedTrail = isCompleted && isPlayable,
                            accent = accent
                        )
                    }
                }
            }

            EraDossierFooterContent(
                eraState = eraState,
                hasThesis = contentPack.thesisByEraId.containsKey(era.id),
                thesisDefense = thesisDefense,
                onOpenThesisDefense = onOpenThesisDefense
            )
        }
    }
}

@Composable
private fun FlattenedEraDossierHeader(
    eraState: EraProgressState,
    parallaxOffsetPxProvider: () -> Float,
    modifier: Modifier = Modifier
) {
    val topShape = RoundedCornerShape(topStart = 26.dp, topEnd = 26.dp)
    Surface(
        shape = topShape,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)),
        tonalElevation = 1.dp,
        modifier = modifier
            .fillMaxWidth()
            .testTag("era_card_${eraState.era.id}")
    ) {
        EraDossierHeaderContent(
            eraState = eraState,
            parallaxOffsetPxProvider = parallaxOffsetPxProvider
        )
    }
}

@Composable
private fun FlattenedEraDossierMiddleSlice(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val borderColor = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
            .drawWithCache {
                val strokeW = 1.dp.toPx()
                onDrawBehind {
                    drawLine(
                        color = borderColor,
                        start = Offset(strokeW / 2f, 0f),
                        end = Offset(strokeW / 2f, size.height),
                        strokeWidth = strokeW
                    )
                    drawLine(
                        color = borderColor,
                        start = Offset(size.width - strokeW / 2f, 0f),
                        end = Offset(size.width - strokeW / 2f, size.height),
                        strokeWidth = strokeW
                    )
                }
            }
            .padding(horizontal = 18.dp)
    ) {
        content()
    }
}

@Composable
private fun FlattenedEraDossierFooter(
    eraState: EraProgressState,
    hasThesis: Boolean,
    thesisDefense: ThesisDefenseEntity?,
    onOpenThesisDefense: (eraId: String, isPreview: Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val bottomShape = RoundedCornerShape(bottomStart = 26.dp, bottomEnd = 26.dp)
    Surface(
        shape = bottomShape,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f)),
        tonalElevation = 1.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        EraDossierFooterContent(
            eraState = eraState,
            hasThesis = hasThesis,
            thesisDefense = thesisDefense,
            onOpenThesisDefense = onOpenThesisDefense
        )
    }
}

@Composable
private fun EraDossierHeaderContent(
    eraState: EraProgressState,
    parallaxOffsetPxProvider: () -> Float
) {
    val era = eraState.era
    val accent = eraAccentFor(era.id, LocalChronicleDarkMode.current)
    val progressFraction = if (eraState.totalLessons > 0) {
        eraState.completedLessons.toFloat() / eraState.totalLessons.toFloat()
    } else 0f

    Column(modifier = Modifier.fillMaxWidth()) {
        EraIllustrationBanner(
            era = era,
            isUnlocked = true,
            isMastered = eraState.isMastered,
            parallaxOffsetPxProvider = parallaxOffsetPxProvider
        )

        Column(modifier = Modifier.padding(start = 18.dp, end = 18.dp, top = 16.dp, bottom = 14.dp)) {
            Text(
                text = era.title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = era.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(10.dp))
            HairlineCenterDotDivider(
                lineColor = MaterialTheme.colorScheme.outline,
                dotColor = accent.primary
            )
            Spacer(modifier = Modifier.height(10.dp))

            EditorialSpecRuleRow(
                label = "Dossier Progress",
                value = "${eraState.completedLessons} of ${eraState.totalLessons} chapters",
                valueColor = accent.primary
            )
            EditorialSpecRuleRow(
                label = "Artifact Reward",
                value = era.artifactName
            )

            Spacer(modifier = Modifier.height(8.dp))
            GradientProgressBar(
                progress = progressFraction,
                gradientColors = listOf(accent.primary, accent.secondary, accent.gradientEnd),
                height = 6.dp
            )

            if (!eraState.isUnlocked) {
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = accent.folderStock.copy(alpha = 0.60f),
                    border = BorderStroke(1.dp, accent.primary.copy(alpha = 0.30f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(modifier = Modifier.padding(11.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Explore, contentDescription = null, tint = accent.primary, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Chapter 1 is open anytime — complete it to unseal the rest of Era ${era.romanNumeral}.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EraDossierFooterContent(
    eraState: EraProgressState,
    hasThesis: Boolean,
    thesisDefense: ThesisDefenseEntity?,
    onOpenThesisDefense: (eraId: String, isPreview: Boolean) -> Unit
) {
    val era = eraState.era
    val accent = eraAccentFor(era.id, LocalChronicleDarkMode.current)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 18.dp, end = 18.dp, top = 16.dp, bottom = 18.dp)
    ) {
        // Tier 5 Socratic Thesis Defense
        if (hasThesis) {
            if (eraState.isMastered) {
                ExhibitionTicketFooter(
                    catalogCode = "Tier 5 Capstone · Era ${era.romanNumeral}",
                    dateStamp = if (thesisDefense != null) "Best ${thesisDefense.bestRigorScore}/100" else "Unlocked",
                    ctaText = "Socratic Thesis Defense",
                    ticketColor = MaterialTheme.colorScheme.primary,
                    inkColor = Color.White,
                    gradientColors = accent.gradientColors,
                    leadingIcon = Icons.Default.Gavel,
                    onClick = { onOpenThesisDefense(era.id, false) },
                    modifier = Modifier.testTag("thesis_capstone_${era.id}")
                )
            } else {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("thesis_locked_${era.id}")
                ) {
                    Column(
                        modifier = Modifier.padding(13.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = "Thesis defense locked",
                                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = "TIER 5 SOCRATIC THESIS · LOCKED",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = "${eraState.completedLessons}/${eraState.totalLessons}",
                                style = MaterialTheme.typography.labelSmall,
                                fontFamily = JetBrainsMonoFamily,
                                color = accent.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        // Segmented chapter-completion mini-progress bar
                        val segmentCount = eraState.totalLessons.coerceAtLeast(1)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            repeat(segmentCount) { segIdx ->
                                val filled = segIdx < eraState.completedLessons
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(4.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (filled) accent.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)
                                        )
                                )
                            }
                        }

                        Text(
                            text = "Complete all ${eraState.totalLessons} chapters in Era ${era.romanNumeral} to unlock graded Thesis Defense & Synthesis XP.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        OutlinedButton(
                            onClick = { onOpenThesisDefense(era.id, true) },
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, accent.primary.copy(alpha = 0.55f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("thesis_preview_${era.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Visibility,
                                contentDescription = null,
                                tint = accent.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Preview Mode (No XP)",
                                style = MaterialTheme.typography.labelMedium,
                                color = accent.primary
                            )
                        }
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
        }

        // Era Artifact Stamp Footer
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = if (eraState.isMastered) MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f) else accent.folderStock.copy(alpha = 0.45f),
            border = BorderStroke(1.dp, if (eraState.isMastered) MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(modifier = Modifier.padding(horizontal = 13.dp, vertical = 11.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.WorkspacePremium,
                    contentDescription = "Era Artifact",
                    tint = if (eraState.isMastered) MaterialTheme.colorScheme.tertiary else accent.primary,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (eraState.isMastered) "ARTIFACT COLLECTED · ${era.artifactName}" else "DOSSIER ARTIFACT · ${era.artifactName}",
                        style = MaterialTheme.typography.labelSmall,
                        color = if (eraState.isMastered) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                    Text(era.artifactOrigin, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }
    }
}

@Composable
private fun ExhibitionChapterNodeRow(
    chapterNumber: Int,
    lesson: HistoryLesson,
    enrichment: LessonEnrichment?,
    lessonCodexItems: List<CodexReviewItem>,
    eraAccent: EraAccentPalette,
    isUnlocked: Boolean,
    isCompleted: Boolean,
    isRecommended: Boolean,
    isOpenEntry: Boolean,
    alignRight: Boolean,
    onClick: () -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val sealBg = when {
        isCompleted -> MaterialTheme.colorScheme.tertiary
        isRecommended -> MaterialTheme.colorScheme.primary
        isUnlocked -> MaterialTheme.colorScheme.surfaceContainerLowest
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val sealFg = when {
        isCompleted -> MaterialTheme.colorScheme.onTertiary
        isRecommended -> MaterialTheme.colorScheme.onPrimary
        isUnlocked -> MaterialTheme.colorScheme.onSurface
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    val sealRing = when {
        isCompleted -> MaterialTheme.colorScheme.tertiary
        isRecommended -> eraAccent.primary
        isUnlocked -> eraAccent.primary.copy(alpha = 0.42f)
        else -> MaterialTheme.colorScheme.outlineVariant
    }
    val sealIcon = when {
        isCompleted -> Icons.Default.Check
        isUnlocked -> Icons.Default.Explore
        else -> Icons.Default.Lock
    }
    val labBadge = when {
        enrichment?.forensicLab != null -> "Forensic Lab"
        enrichment?.causalDomino != null -> "Causal Domino"
        enrichment?.rashomon != null -> "Rashomon Mode"
        enrichment?.dilemma != null -> "Dilemma Sim"
        else -> "Bridge to Today"
    }

    val avgRetrievability = remember(lessonCodexItems) {
        if (lessonCodexItems.isEmpty()) null
        else lessonCodexItems.map { it.retrievabilityPercent }.average().toInt().coerceIn(0, 100)
    }
    val hasDueReview = remember(lessonCodexItems) {
        lessonCodexItems.any { it.isDue }
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .tactileSpringPress(interactionSource)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick
            )
            .testTag("lesson_node_${lesson.id}"),
        shape = RoundedCornerShape(20.dp),
        color = when {
            isRecommended -> eraAccent.container.copy(alpha = 0.58f)
            isCompleted -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.36f)
            else -> MaterialTheme.colorScheme.surface
        },
        border = BorderStroke(
            width = if (isRecommended) 1.5.dp else 1.dp,
            color = when {
                isRecommended -> eraAccent.primary
                isCompleted -> MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f)
                else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f)
            }
        )
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (!alignRight) {
                    WaxSealBadge(
                        icon = sealIcon,
                        contentDescription = if (isCompleted) "Completed story" else if (isUnlocked) "Open story" else "Locked story",
                        backgroundColor = sealBg,
                        contentColor = sealFg,
                        ringColor = sealRing,
                        size = 48.dp,
                        pulseHalo = isRecommended
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(
                            text = chapterNumber.toString().padStart(2, '0'),
                            fontFamily = CormorantDisplayFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = eraAccent.primary
                        )
                        Text(
                            text = "${lesson.region} · $labBadge",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f, fill = false)
                        )
                    }
                    if (isRecommended || isOpenEntry || (isCompleted && hasDueReview)) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            if (isRecommended || isOpenEntry) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = if (isRecommended) MaterialTheme.colorScheme.primary else eraAccent.container
                                ) {
                                    Text(
                                        text = if (isRecommended) "Recommended next" else "Open preview",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isRecommended) MaterialTheme.colorScheme.onPrimary else eraAccent.onContainer,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                    )
                                }
                            }
                            if (isCompleted && hasDueReview) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = GoogleAmberDark.copy(alpha = 0.16f),
                                    border = BorderStroke(1.dp, GoogleAmberDark.copy(alpha = 0.45f))
                                ) {
                                    Text(
                                        text = "Review due",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontFamily = JetBrainsMonoFamily,
                                        color = GoogleAmberDark,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                    )
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = lesson.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = if (isUnlocked) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = lesson.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    // Thin 3dp FSRS-4.5 retrievability hairline on completed chapters
                    if (isCompleted && avgRetrievability != null) {
                        val fsrsColor = when {
                            avgRetrievability >= 80 -> GoogleGreenDark
                            avgRetrievability >= 50 -> GoogleAmberDark
                            else -> GoogleCoralDark
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .height(3.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.45f))
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth((avgRetrievability / 100f).coerceIn(0.06f, 1f))
                                        .fillMaxHeight()
                                        .clip(CircleShape)
                                        .background(fsrsColor)
                                )
                            }
                            Text(
                                text = "${avgRetrievability}%",
                                style = MaterialTheme.typography.labelSmall,
                                fontFamily = JetBrainsMonoFamily,
                                color = fsrsColor,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                if (alignRight) {
                    WaxSealBadge(
                        icon = sealIcon,
                        contentDescription = if (isCompleted) "Completed story" else if (isUnlocked) "Open story" else "Locked story",
                        backgroundColor = sealBg,
                        contentColor = sealFg,
                        ringColor = sealRing,
                        size = 48.dp,
                        pulseHalo = isRecommended
                    )
                }
            }
        }
    }
}

@Composable
private fun CartographicPathConnector(
    fromRightToLeft: Boolean,
    isCompletedTrail: Boolean,
    accent: EraAccentPalette
) {
    val outline = MaterialTheme.colorScheme.outline
    Spacer(
        modifier = Modifier
            .fillMaxWidth()
            .height(22.dp)
            .drawWithCache {
                val startX = if (fromRightToLeft) size.width * 0.84f else size.width * 0.16f
                val endX = if (fromRightToLeft) size.width * 0.16f else size.width * 0.84f
                val midPoint = Offset(size.width * 0.5f, size.height * 0.5f)
                val path = Path().apply {
                    moveTo(startX, 0f)
                    cubicTo(startX, size.height * 0.55f, endX, size.height * 0.45f, endX, size.height)
                }
                val completedBrush = Brush.linearGradient(listOf(accent.primary, accent.secondary))
                val completedStroke = Stroke(width = 3.dp.toPx())
                val completedDotRadius = 3.8.dp.toPx()
                val dashedStroke = Stroke(
                    width = 1.6.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(9f, 7f), 0f)
                )
                val uncompletedDotColor = accent.primary.copy(alpha = 0.5f)
                val uncompletedDotRadius = 2.5.dp.toPx()

                onDrawBehind {
                    if (isCompletedTrail) {
                        drawPath(
                            path = path,
                            brush = completedBrush,
                            style = completedStroke
                        )
                        drawCircle(color = accent.primary, radius = completedDotRadius, center = midPoint)
                    } else {
                        drawPath(
                            path = path,
                            color = outline,
                            style = dashedStroke
                        )
                        drawCircle(color = uncompletedDotColor, radius = uncompletedDotRadius, center = midPoint)
                    }
                }
            }
    )
}

@Composable
private fun OpenScholarshipColophon(
    packVersion: String,
    totalLessons: Int,
    courseSpanLabel: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        HairlineCenterDotDivider(
            lineColor = MaterialTheme.colorScheme.outline,
            dotColor = MaterialTheme.colorScheme.onBackground
        )
        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "CHRONICLE ARCHIVE v$packVersion · OPEN KNOWLEDGE · OFFLINE FIRST",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "$totalLessons curated chapters · $courseSpanLabel · Pro Labs, 90s audio briefings, and FSRS-4.5 retention.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

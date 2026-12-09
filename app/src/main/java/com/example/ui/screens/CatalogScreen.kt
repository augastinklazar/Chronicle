package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.util.lerp
import com.example.data.curriculum.CourseRegistry
import com.example.model.MainTopic
import com.example.model.SubtopicCourse
import com.example.ui.components.GradientProgressBar
import com.example.ui.components.KineticCounterText
import com.example.ui.components.PremiumTemplateHeroCard
import com.example.ui.components.everChangingHomeAuroraBackdrop
import com.example.ui.components.staggeredMotionReveal
import com.example.ui.components.tactileSpringPress
import com.example.ui.theme.AtmosphereChoice
import com.example.ui.theme.CatalogSessionPalettePlan
import com.example.ui.theme.CatalogSlotAppearance
import com.example.ui.theme.ChronicleMotion
import com.example.ui.theme.CormorantDisplayFamily
import com.example.ui.theme.FrauncesDisplayFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalAtmosphereChoice
import com.example.ui.theme.LocalReducedMotion
import com.example.ui.theme.ObsidianContainer
import com.example.ui.theme.ObsidianContainerHigh
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.PlusJakartaSansFamily
import com.example.ui.theme.selectCatalogSessionPalettes
import com.example.viewmodel.ChronicleUiState
import com.example.viewmodel.CloudSyncStatus
import kotlinx.coroutines.flow.drop
import kotlinx.coroutines.launch
import java.util.Calendar
import kotlin.math.abs

private enum class CatalogFilter(val label: String) {
    ALL("All"),
    LIVE("Available"),
    UPCOMING("Upcoming")
}

@Composable
fun CatalogScreen(
    uiState: ChronicleUiState,
    cloudStatus: CloudSyncStatus,
    onSelectCourse: (courseId: String) -> Unit,
    onComingSoonClicked: (topicTitle: String) -> Unit,
    onSelectAtmosphere: (AtmosphereChoice) -> Unit = {},
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    val activeAtmosphere = LocalAtmosphereChoice.current
    val reducedMotion = LocalReducedMotion.current
    var activeFilter by rememberSaveable { mutableStateOf(CatalogFilter.ALL) }
    var selectedDisciplineId by rememberSaveable { mutableStateOf<String?>(null) }
    var showAtmosphereStudio by rememberSaveable { mutableStateOf(false) }
    var previewedUpcomingTopic by remember { mutableStateOf<MainTopic?>(null) }

    // Session-stable curated non-repeating palette plan so every visible card has a distinct mood & motion phase
    val sessionSeed = rememberSaveable { (System.nanoTime() and 0x7FFFFFFFL).toInt() }
    val sessionPalettes = remember(sessionSeed) { selectCatalogSessionPalettes(sessionSeed) }

    val liveTopics = remember { CourseRegistry.mainTopics.filter { it.isAvailable } }
    val upcomingTopics = remember { CourseRegistry.mainTopics.filter { !it.isAvailable } }
    val totalLiveCoursesCount = remember(liveTopics) {
        liveTopics.sumOf { topic -> topic.subtopics.count { it.isAvailable } }
    }

    val activeCourseTitle = remember(uiState.activeCourseId, uiState.activeCourseTitle) {
        CourseRegistry.subtopicById(uiState.activeCourseId)?.title ?: uiState.activeCourseTitle
    }
    val nextRecommendedLessonTitle = remember(uiState.activeCourseId, uiState.nextRecommendedLessonId) {
        val resolved = uiState.nextRecommendedLessonId?.let { CourseRegistry.findLesson(it) }
        resolved?.title ?: CourseRegistry.catalogById(uiState.activeCourseId).allLessons.firstOrNull()?.title
            ?: "Chapter 1"
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .everChangingHomeAuroraBackdrop(),
        contentAlignment = Alignment.TopCenter
    ) {
        val isExpandedLayout = maxWidth >= 600.dp
        val shelfCardWidth = if (isExpandedLayout) 316.dp else 292.dp

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
                .testTag("catalog_library_list"),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Tier 1: Compact Masthead (~96dp) + Collapsible Atmosphere Picker + Slim Quick-Resume (~64dp)
            item(key = "catalog_masthead") {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(0.dp)
                ) {
                    CatalogLearnerHeader(
                        uiState = uiState,
                        cloudStatus = cloudStatus,
                        atmosphere = activeAtmosphere,
                        headerAppearance = sessionPalettes.header,
                        isAtmosphereStudioOpen = showAtmosphereStudio,
                        onToggleAtmosphereStudio = {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            showAtmosphereStudio = !showAtmosphereStudio
                        },
                        modifier = Modifier.staggeredMotionReveal(
                            index = 0,
                            key = "catalog_hero",
                            staggerMs = ChronicleMotion.STAGGER_ITEM_MS
                        )
                    )

                    AnimatedVisibility(
                        visible = showAtmosphereStudio,
                        enter = fadeIn(ChronicleMotion.effectStandard()) + expandVertically(ChronicleMotion.spatialSpring()),
                        exit = fadeOut(ChronicleMotion.effectFast()) + shrinkVertically(ChronicleMotion.spatialSpring())
                    ) {
                        Column {
                            Spacer(modifier = Modifier.height(8.dp))
                            AtmospherePickerStrip(
                                selected = activeAtmosphere,
                                onSelect = { choice ->
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    onSelectAtmosphere(choice)
                                }
                            )
                        }
                    }
                }
            }

            item(key = "quick_resume_dock") {
                ContinueExpeditionDock(
                    courseTitle = activeCourseTitle,
                    nextLessonTitle = nextRecommendedLessonTitle,
                    isFirstChapter = uiState.totalCompletedLessons == 0,
                    slotAppearance = sessionPalettes.forCourse(uiState.activeCourseId),
                    onResume = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelectCourse(uiState.activeCourseId)
                    },
                    modifier = Modifier.staggeredMotionReveal(
                        index = 1,
                        key = "quick_resume",
                        staggerMs = ChronicleMotion.STAGGER_ITEM_MS
                    )
                )
            }

            // Tier 2: Filter Bar + Magnetic Discipline Selector Dock (~96dp)
            item(key = "catalog_section_label") {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    CatalogSectionFilterHeader(
                        activeFilter = activeFilter,
                        onSelectFilter = { filter ->
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            activeFilter = filter
                        }
                    )

                    AnimatedVisibility(
                        visible = activeFilter != CatalogFilter.UPCOMING && liveTopics.isNotEmpty(),
                        enter = fadeIn(ChronicleMotion.effectFast()) + expandVertically(ChronicleMotion.spatialSpring()),
                        exit = fadeOut(ChronicleMotion.effectFast()) + shrinkVertically(ChronicleMotion.spatialSpring())
                    ) {
                        DisciplineSelectorDock(
                            liveTopics = liveTopics,
                            totalLiveCoursesCount = totalLiveCoursesCount,
                            selectedDisciplineId = selectedDisciplineId,
                            sessionPalettes = sessionPalettes,
                            onSelectDiscipline = { disciplineId ->
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                selectedDisciplineId = disciplineId
                            }
                        )
                    }
                }
            }

            // Tier 3: Adaptive Dual-Mode Exhibition Stage
            if (activeFilter != CatalogFilter.UPCOMING && liveTopics.isNotEmpty()) {
                if (selectedDisciplineId == null) {
                    // "All" Mode — Lazily composed Horizontal Snap-Fling Discipline Shelves
                    items(
                        items = liveTopics,
                        key = { "live_topic_${it.id}" }
                    ) { topic ->
                        val topicLiveCourses = remember(topic) {
                            topic.subtopics.filter { it.isAvailable }
                        }
                        val topicUpcomingSubtopics = remember(topic) {
                            topic.subtopics.filter { !it.isAvailable }
                        }
                        val topicSlot = sessionPalettes.forTopic(topic.id)

                        DisciplineExhibitionShelf(
                            topic = topic,
                            liveCourses = topicLiveCourses,
                            upcomingSubtopics = if (activeFilter != CatalogFilter.LIVE) topicUpcomingSubtopics else emptyList(),
                            uiState = uiState,
                            topicSlot = topicSlot,
                            sessionPalettes = sessionPalettes,
                            cardWidth = shelfCardWidth,
                            onFocusDiscipline = {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                selectedDisciplineId = topic.id
                            },
                            onSelectCourse = { courseId ->
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onSelectCourse(courseId)
                            },
                            onPreviewUpcomingSubtopic = { subtopicTitle ->
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onComingSoonClicked(subtopicTitle)
                                previewedUpcomingTopic = topic
                            },
                            modifier = Modifier.animateItem()
                        )
                    }
                } else {
                    // Focused Mode — Full-Stage HorizontalPager + Folio Rail + 2-Column Quick Index
                    item(key = "focused_discipline_stage") {
                        AnimatedContent(
                            targetState = selectedDisciplineId,
                            transitionSpec = {
                                if (reducedMotion) {
                                    fadeIn(tween(120)) togetherWith fadeOut(tween(100))
                                } else {
                                    (fadeIn(tween(240)) + slideInVertically(ChronicleMotion.spatialSpring()) { it / 18 }) togetherWith
                                        (fadeOut(tween(160)) + scaleOut(targetScale = 0.97f, animationSpec = tween(160)))
                                }
                            },
                            label = "focused_discipline_stage_swap",
                            modifier = Modifier.animateItem()
                        ) { targetDisciplineId ->
                            val focusedTopic = liveTopics.firstOrNull { it.id == targetDisciplineId }
                                ?: liveTopics.first()
                            val topicLiveCourses = remember(focusedTopic) {
                                focusedTopic.subtopics.filter { it.isAvailable }
                            }
                            val topicUpcomingSubtopics = remember(focusedTopic) {
                                focusedTopic.subtopics.filter { !it.isAvailable }
                            }
                            val topicSlot = sessionPalettes.forTopic(focusedTopic.id)

                            FocusedDisciplineExhibitionStage(
                                topic = focusedTopic,
                                liveCourses = topicLiveCourses,
                                upcomingSubtopics = if (activeFilter != CatalogFilter.LIVE) topicUpcomingSubtopics else emptyList(),
                                uiState = uiState,
                                topicSlot = topicSlot,
                                sessionPalettes = sessionPalettes,
                                onBackToAllShelves = {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    selectedDisciplineId = null
                                },
                                onSelectCourse = { courseId ->
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    onSelectCourse(courseId)
                                },
                                onPreviewUpcomingSubtopic = { subtopicTitle ->
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    onComingSoonClicked(subtopicTitle)
                                    previewedUpcomingTopic = focusedTopic
                                }
                            )
                        }
                    }
                }
            }

            // Tier 4: Sleek Coming Soon Teaser Strip (~128dp, zero AGSL overhead)
            if (activeFilter != CatalogFilter.LIVE && upcomingTopics.isNotEmpty()) {
                item(key = "upcoming_disciplines_shelf") {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .animateItem(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 4.dp, vertical = 2.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Coming next",
                                style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp),
                                fontFamily = PlusJakartaSansFamily,
                                color = MaterialTheme.colorScheme.onBackground,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "${upcomingTopics.size} subjects",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    fontFeatureSettings = "tnum"
                                ),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        LazyRow(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("catalog_upcoming_shelf"),
                            contentPadding = PaddingValues(horizontal = 2.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            itemsIndexed(
                                items = upcomingTopics,
                                key = { _, topic -> topic.id }
                            ) { idx, topic ->
                                val folioNumeral = (idx + liveTopics.size + 1).toString().padStart(2, '0')
                                UpcomingTeaserStripCard(
                                    folioNumeral = folioNumeral,
                                    topic = topic,
                                    slotAppearance = sessionPalettes.forTopic(topic.id),
                                    onClick = {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        onComingSoonClicked(topic.title)
                                        previewedUpcomingTopic = topic
                                    }
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    val activePreviewTopic = previewedUpcomingTopic
    if (activePreviewTopic != null) {
        UpcomingSyllabusPreviewSheet(
            topic = activePreviewTopic,
            slotAppearance = sessionPalettes.forTopic(activePreviewTopic.id),
            onDismiss = { previewedUpcomingTopic = null }
        )
    }
}

/**
 * Tier 1A: Tightened ~96dp learner masthead with rotating atmosphere orb toggle, single-line
 * Fraunces headline paired with right-aligned tabular chapter ratio, and 3dp progress rail.
 */
@Composable
private fun CatalogLearnerHeader(
    uiState: ChronicleUiState,
    cloudStatus: CloudSyncStatus,
    atmosphere: AtmosphereChoice,
    headerAppearance: CatalogSlotAppearance,
    isAtmosphereStudioOpen: Boolean,
    onToggleAtmosphereStudio: () -> Unit,
    modifier: Modifier = Modifier
) {
    val reducedMotion = LocalReducedMotion.current
    val totalSealedAcrossCourses = remember(uiState.courseProgressByCourseId) {
        uiState.courseProgressByCourseId.values.sumOf { it.first }
    }
    val totalAvailableAcrossCourses = remember(uiState.courseProgressByCourseId) {
        uiState.courseProgressByCourseId.values.sumOf { it.second }.coerceAtLeast(1)
    }
    val overallProgress = (totalSealedAcrossCourses.toFloat() / totalAvailableAcrossCourses.toFloat())
        .coerceIn(0f, 1f)

    val greeting = remember {
        when (Calendar.getInstance().get(Calendar.HOUR_OF_DAY)) {
            in 5..11 -> "Good morning"
            in 12..16 -> "Good afternoon"
            else -> "Good evening"
        }
    }

    val orbRotation by animateFloatAsState(
        targetValue = if (isAtmosphereStudioOpen && !reducedMotion) 180f else 0f,
        animationSpec = ChronicleMotion.snappySpring(),
        label = "atmosphere_orb_rotation"
    )

    val spec = headerAppearance.palette
    val useCustomPalette = atmosphere.fixedTemplate == null
    val resolvedTemplate = atmosphere.resolve(spec.template)

    PremiumTemplateHeroCard(
        style = resolvedTemplate,
        shape = RoundedCornerShape(24.dp),
        intensity = 0.84f,
        scrimOverlay = true,
        voidTint = if (useCustomPalette) spec.voidColor else null,
        midTint = if (useCustomPalette) spec.midColor else null,
        luminousTint = if (useCustomPalette) spec.luminousColor else null,
        phaseOffset = headerAppearance.phaseOffset,
        accentGlowColor = spec.luminousColor,
        showContours = false,
        modifier = modifier
            .fillMaxWidth()
            .testTag("catalog_masthead")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 16.dp, end = 12.dp, top = 8.dp, bottom = 12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            // Single compact top row: greeting + sync indicator left; Streak/XP/Due pills + rotating orb right
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    modifier = Modifier.weight(1f, fill = false)
                ) {
                    Text(
                        text = greeting,
                        style = MaterialTheme.typography.labelMedium,
                        fontFamily = PlusJakartaSansFamily,
                        color = Color.White.copy(alpha = 0.80f),
                        fontWeight = FontWeight.Medium,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    val syncIcon = if (cloudStatus == CloudSyncStatus.SYNCED) {
                        Icons.Default.CloudDone
                    } else {
                        Icons.Default.OfflinePin
                    }
                    Icon(
                        imageVector = syncIcon,
                        contentDescription = if (cloudStatus == CloudSyncStatus.SYNCED) "Synced" else "Saved on device",
                        tint = Color(0xFF6DD58C).copy(alpha = 0.88f),
                        modifier = Modifier.size(13.dp)
                    )
                }

                Row(
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TelemetryGlassPill(
                        icon = Icons.Default.LocalFireDepartment,
                        iconTint = Color(0xFFFDD663),
                        contentDescription = "Streak",
                        value = uiState.stats.currentStreakDays,
                        suffix = "d"
                    )

                    TelemetryGlassPill(
                        icon = Icons.Default.Stars,
                        iconTint = spec.luminousColor,
                        contentDescription = "XP",
                        value = uiState.stats.totalXp,
                        suffix = " XP"
                    )

                    if (uiState.dueCodexCount > 0) {
                        Surface(
                            shape = CircleShape,
                            color = ObsidianVoid.copy(alpha = 0.62f),
                            border = BorderStroke(1.dp, spec.luminousColor.copy(alpha = 0.48f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Psychology,
                                    contentDescription = "Reviews due",
                                    tint = spec.luminousColor,
                                    modifier = Modifier.size(12.dp)
                                )
                                Text(
                                    text = "${uiState.dueCodexCount}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontSize = 10.5.sp,
                                        fontFeatureSettings = "tnum"
                                    ),
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    // Rotating Atmosphere orb toggle button with 48dp M3 minimum touch target
                    Box(
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .semantics {
                                contentDescription = if (isAtmosphereStudioOpen) {
                                    "Hide atmosphere themes"
                                } else {
                                    "Show atmosphere themes"
                                }
                            }
                            .clip(CircleShape)
                            .clickable(role = Role.Button, onClick = onToggleAtmosphereStudio)
                            .testTag("atmosphere_toggle_button"),
                        contentAlignment = Alignment.Center
                    ) {
                        Surface(
                            shape = CircleShape,
                            color = if (isAtmosphereStudioOpen) {
                                Color.White.copy(alpha = 0.18f)
                            } else {
                                ObsidianVoid.copy(alpha = 0.44f)
                            },
                            border = BorderStroke(
                                width = 1.dp,
                                color = if (isAtmosphereStudioOpen) {
                                    Color.White.copy(alpha = 0.46f)
                                } else {
                                    Color.White.copy(alpha = 0.22f)
                                }
                            ),
                            modifier = Modifier
                                .size(28.dp)
                                .graphicsLayer { rotationZ = orbRotation }
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Box(
                                    modifier = Modifier
                                        .size(13.dp)
                                        .clip(CircleShape)
                                        .background(Brush.sweepGradient(atmosphere.swatchColors))
                                        .border(0.75.dp, Color.White.copy(alpha = 0.65f), CircleShape)
                                )
                            }
                        }
                    }
                }
            }

            // Single-line Fraunces headline paired horizontally with right-aligned tabular chapter ratio
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(end = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = if (totalSealedAcrossCourses > 0) {
                        "Ready to continue?"
                    } else {
                        "What will you explore?"
                    },
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = FrauncesDisplayFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 22.sp,
                        lineHeight = 27.sp
                    ),
                    color = Color.White,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 10.dp)
                )

                Text(
                    text = "$totalSealedAcrossCourses/$totalAvailableAcrossCourses ch",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 11.sp,
                        fontFeatureSettings = "tnum"
                    ),
                    color = Color.White.copy(alpha = 0.80f),
                    fontWeight = FontWeight.Medium,
                    maxLines = 1
                )
            }

            // Ultra-slim understated learner progress bar (3.dp)
            GradientProgressBar(
                progress = overallProgress,
                gradientColors = listOf(spec.luminousColor, Color(0xFF6DD58C), Color(0xFFFDD663)),
                trackColor = Color.White.copy(alpha = 0.15f),
                height = 3.dp,
                modifier = Modifier.padding(end = 4.dp)
            )
        }
    }
}

/**
 * Tier 2B: Magnetic Discipline Selector Pill Bar ("All (10)" + live MainTopics).
 */
@Composable
private fun DisciplineSelectorDock(
    liveTopics: List<MainTopic>,
    totalLiveCoursesCount: Int,
    selectedDisciplineId: String?,
    sessionPalettes: CatalogSessionPalettePlan,
    onSelectDiscipline: (String?) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier
            .fillMaxWidth()
            .testTag("catalog_discipline_dock"),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        item(key = "discipline_all") {
            DisciplineSelectorPill(
                label = "All",
                countText = "$totalLiveCoursesCount",
                icon = Icons.Default.GridView,
                accentColor = sessionPalettes.header.palette.luminousColor,
                isSelected = selectedDisciplineId == null,
                onClick = { onSelectDiscipline(null) },
                testTagName = "catalog_discipline_pill_all"
            )
        }

        items(items = liveTopics, key = { "discipline_${it.id}" }) { topic ->
            val liveCount = remember(topic) { topic.subtopics.count { it.isAvailable } }
            val topicSlot = sessionPalettes.forTopic(topic.id)
            DisciplineSelectorPill(
                label = topic.title,
                countText = "$liveCount",
                icon = iconForTopic(topic.iconKey),
                accentColor = topicSlot.palette.luminousColor,
                isSelected = selectedDisciplineId == topic.id,
                onClick = {
                    onSelectDiscipline(if (selectedDisciplineId == topic.id) null else topic.id)
                },
                testTagName = "catalog_discipline_pill_${topic.id}"
            )
        }
    }
}

@Composable
private fun DisciplineSelectorPill(
    label: String,
    countText: String,
    icon: ImageVector,
    accentColor: Color,
    isSelected: Boolean,
    onClick: () -> Unit,
    testTagName: String
) {
    val interactionSource = remember { MutableInteractionSource() }
    val borderColor by animateColorAsState(
        targetValue = if (isSelected) accentColor.copy(alpha = 0.78f) else Color.White.copy(alpha = 0.14f),
        animationSpec = ChronicleMotion.effectFast(),
        label = "discipline_border_$testTagName"
    )
    val bgColor by animateColorAsState(
        targetValue = if (isSelected) accentColor.copy(alpha = 0.16f) else ObsidianContainer.copy(alpha = 0.84f),
        animationSpec = ChronicleMotion.effectFast(),
        label = "discipline_bg_$testTagName"
    )
    val dotWidth by animateDpAsState(
        targetValue = if (isSelected) 14.dp else 0.dp,
        animationSpec = ChronicleMotion.snappySpring(),
        label = "discipline_dot_w_$testTagName"
    )
    val dotAlpha by animateFloatAsState(
        targetValue = if (isSelected) 1f else 0f,
        animationSpec = ChronicleMotion.snappySpring(),
        label = "discipline_dot_a_$testTagName"
    )

    Box(
        modifier = Modifier
            .heightIn(min = 48.dp)
            .tactileSpringPress(interactionSource, ChronicleMotion.PRESS_SCALE_CHIP)
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Tab,
                onClick = onClick
            )
            .testTag(testTagName),
        contentAlignment = Alignment.Center
    ) {
        Surface(
            shape = CircleShape,
            color = bgColor,
            border = BorderStroke(if (isSelected) 1.2.dp else 1.dp, borderColor),
            modifier = Modifier.height(36.dp)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = if (isSelected) accentColor else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(14.dp)
                    )
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelMedium,
                        fontFamily = PlusJakartaSansFamily,
                        color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                        maxLines = 1
                    )
                    Text(
                        text = countText,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontSize = 10.5.sp,
                            fontFeatureSettings = "tnum"
                        ),
                        color = if (isSelected) accentColor else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.78f),
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1
                    )
                }

                // Magnetic 14dp luminous bottom indicator dot
                if (dotWidth > 0.5.dp) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 2.dp)
                            .width(dotWidth)
                            .height(2.5.dp)
                            .graphicsLayer { alpha = dotAlpha }
                            .clip(CircleShape)
                            .background(accentColor)
                    )
                }
            }
        }
    }
}

/**
 * Tier 3 ("All" Mode): Horizontal Snap-Fling Shelf for a live MainTopic.
 */
@Composable
private fun DisciplineExhibitionShelf(
    topic: MainTopic,
    liveCourses: List<SubtopicCourse>,
    upcomingSubtopics: List<SubtopicCourse>,
    uiState: ChronicleUiState,
    topicSlot: CatalogSlotAppearance,
    sessionPalettes: CatalogSessionPalettePlan,
    cardWidth: androidx.compose.ui.unit.Dp,
    onFocusDiscipline: () -> Unit,
    onSelectCourse: (String) -> Unit,
    onPreviewUpcomingSubtopic: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val shelfListState = rememberLazyListState()
    val snapFlingBehavior = rememberSnapFlingBehavior(lazyListState = shelfListState)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .testTag("catalog_topic_${topic.id}"),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Compact discipline header with clickable Focus deck pill
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 2.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = CircleShape,
                    color = topicSlot.palette.midColor.copy(alpha = 0.28f),
                    border = BorderStroke(1.dp, topicSlot.palette.luminousColor.copy(alpha = 0.42f)),
                    modifier = Modifier.size(28.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = iconForTopic(topic.iconKey),
                            contentDescription = topic.title,
                            tint = topicSlot.palette.luminousColor,
                            modifier = Modifier.size(15.dp)
                        )
                    }
                }
                Text(
                    text = topic.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = FrauncesDisplayFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp
                    ),
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Box(
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .clip(CircleShape)
                    .clickable(role = Role.Button, onClick = onFocusDiscipline)
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        text = "${liveCourses.size} courses · Focus deck",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontSize = 10.5.sp,
                            fontFeatureSettings = "tnum"
                        ),
                        color = topicSlot.palette.luminousColor,
                        fontWeight = FontWeight.Medium
                    )
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Focus ${topic.title} deck",
                        tint = topicSlot.palette.luminousColor,
                        modifier = Modifier.size(12.dp)
                    )
                }
            }
        }

        // Horizontal Snap-Fling Exhibition Shelf so the next card peeks invitingly from the right edge
        LazyRow(
            state = shelfListState,
            flingBehavior = snapFlingBehavior,
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(end = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(
                items = liveCourses,
                key = { it.id }
            ) { course ->
                val progressPair = uiState.courseProgressByCourseId[course.id]
                    ?: (0 to course.lessonCount)
                ExhibitionShelfPosterCard(
                    course = course,
                    completedLessons = progressPair.first,
                    totalLessons = progressPair.second.coerceAtLeast(1),
                    isCurrentlyActive = course.id == uiState.activeCourseId,
                    slotAppearance = sessionPalettes.forCourse(course.id),
                    cardWidth = cardWidth,
                    onClick = { onSelectCourse(course.id) }
                )
            }
        }

        if (upcomingSubtopics.isNotEmpty()) {
            UpcomingSubtopicsChipStrip(
                topicId = topic.id,
                subtopics = upcomingSubtopics,
                topicSlot = topicSlot,
                onPreviewSubtopic = onPreviewUpcomingSubtopic
            )
        }
    }
}

/**
 * Tier 3 (Focused Mode): Full-Stage HorizontalPager with zero-recomposition graphicsLayer & AGSL
 * shader parallax, Cormorant Folio Rail, and 2-Column Quick Index when courses.size >= 4.
 */
@Composable
private fun FocusedDisciplineExhibitionStage(
    topic: MainTopic,
    liveCourses: List<SubtopicCourse>,
    upcomingSubtopics: List<SubtopicCourse>,
    uiState: ChronicleUiState,
    topicSlot: CatalogSlotAppearance,
    sessionPalettes: CatalogSessionPalettePlan,
    onBackToAllShelves: () -> Unit,
    onSelectCourse: (String) -> Unit,
    onPreviewUpcomingSubtopic: (String) -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val density = LocalDensity.current
    val motifParallaxPx = remember(density) { with(density) { 28.dp.toPx() } }
    val coroutineScope = rememberCoroutineScope()
    val initialPage = remember(topic.id, liveCourses) {
        val activeIdx = liveCourses.indexOfFirst { it.id == uiState.activeCourseId }
        if (activeIdx >= 0) activeIdx else 0
    }
    val pagerState = rememberPagerState(
        initialPage = initialPage,
        pageCount = { liveCourses.size }
    )

    // Haptic tick strictly on settled user page changes (skipping initial composition)
    LaunchedEffect(pagerState) {
        snapshotFlow { pagerState.settledPage }
            .drop(1)
            .collect {
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
            }
    }

    val currentCourse = liveCourses.getOrNull(pagerState.currentPage) ?: liveCourses.first()
    val currentCourseSlot = sessionPalettes.forCourse(currentCourse.id)

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("catalog_topic_${topic.id}"),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Focused header with back-to-all-shelves pill
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 2.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.weight(1f)
            ) {
                Surface(
                    shape = CircleShape,
                    color = topicSlot.palette.midColor.copy(alpha = 0.28f),
                    border = BorderStroke(1.dp, topicSlot.palette.luminousColor.copy(alpha = 0.45f)),
                    modifier = Modifier.size(28.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = iconForTopic(topic.iconKey),
                            contentDescription = topic.title,
                            tint = topicSlot.palette.luminousColor,
                            modifier = Modifier.size(15.dp)
                        )
                    }
                }
                Text(
                    text = topic.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontFamily = FrauncesDisplayFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 19.sp
                    ),
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Box(
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .clickable(role = Role.Button, onClick = onBackToAllShelves),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = CircleShape,
                    color = ObsidianContainer.copy(alpha = 0.86f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Return to all shelves",
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(12.dp)
                        )
                        Text(
                            text = "All shelves",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = PlusJakartaSansFamily,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }

        // Full-Stage HorizontalPager with zero-recomposition graphicsLayer + shader/motif parallax
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 24.dp),
            pageSpacing = 14.dp,
            beyondViewportPageCount = 1,
            modifier = Modifier.fillMaxWidth()
        ) { page ->
            val course = liveCourses[page]
            val slot = sessionPalettes.forCourse(course.id)
            val progressPair = uiState.courseProgressByCourseId[course.id]
                ?: (0 to course.lessonCount)

            val shouldAnimateShader by remember(pagerState, page) {
                derivedStateOf {
                    val po = ((pagerState.currentPage - page) + pagerState.currentPageOffsetFraction)
                    abs(po) < 1.2f
                }
            }

            val pageOffsetProvider: () -> Float = remember(pagerState, page) {
                {
                    ((pagerState.currentPage - page) + pagerState.currentPageOffsetFraction)
                        .coerceIn(-1f, 1f)
                }
            }

            FlagshipExhibitionPosterCard(
                course = course,
                completedLessons = progressPair.first,
                totalLessons = progressPair.second.coerceAtLeast(1),
                isCurrentlyActive = course.id == uiState.activeCourseId,
                slotAppearance = slot,
                phaseOffsetProvider = { slot.phaseOffset + pageOffsetProvider() * 1.45f },
                motifTranslationXProvider = { pageOffsetProvider() * motifParallaxPx },
                animate = shouldAnimateShader,
                onClick = { onSelectCourse(course.id) },
                modifier = Modifier.graphicsLayer {
                    val pageOffset = pageOffsetProvider()
                    val absOffset = abs(pageOffset)
                    val s = lerp(0.92f, 1f, 1f - absOffset)
                    scaleX = s
                    scaleY = s
                    alpha = lerp(0.76f, 1f, 1f - absOffset)
                }
            )
        }

        // Folio Rail: Cormorant "01 / 04" counter + morphing pill dots
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val currentFolio = (pagerState.currentPage + 1).toString().padStart(2, '0')
            val totalFolio = liveCourses.size.toString().padStart(2, '0')
            Text(
                text = "$currentFolio / $totalFolio",
                fontFamily = CormorantDisplayFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 18.sp,
                color = Color.White.copy(alpha = 0.86f)
            )

            Row(
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                liveCourses.forEachIndexed { idx, _ ->
                    val isCurrent = idx == pagerState.currentPage
                    val dotWidth by animateDpAsState(
                        targetValue = if (isCurrent) 22.dp else 6.dp,
                        animationSpec = ChronicleMotion.snappySpring(),
                        label = "folio_dot_$idx"
                    )
                    val dotColor by animateColorAsState(
                        targetValue = if (isCurrent) {
                            currentCourseSlot.palette.luminousColor
                        } else {
                            Color.White.copy(alpha = 0.24f)
                        },
                        animationSpec = ChronicleMotion.effectFast(),
                        label = "folio_dot_color_$idx"
                    )
                    Box(
                        modifier = Modifier
                            .height(20.dp)
                            .clip(CircleShape)
                            .clickable(role = Role.Tab) {
                                coroutineScope.launch { pagerState.animateScrollToPage(idx) }
                            }
                            .padding(horizontal = 2.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Box(
                            modifier = Modifier
                                .width(dotWidth)
                                .height(6.dp)
                                .clip(CircleShape)
                                .background(dotColor)
                        )
                    }
                }
            }
        }

        // Compact 2-Column Quick Index when a discipline has 4+ courses
        if (liveCourses.size >= 4) {
            val rows = remember(liveCourses) { liveCourses.chunked(2) }
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rows.forEachIndexed { rowIdx, pair ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        pair.forEachIndexed { colIdx, course ->
                            val courseIndex = rowIdx * 2 + colIdx
                            val progressPair = uiState.courseProgressByCourseId[course.id]
                                ?: (0 to course.lessonCount)
                            val isFocused = courseIndex == pagerState.currentPage
                            CourseIndexTile(
                                course = course,
                                completedLessons = progressPair.first,
                                totalLessons = progressPair.second.coerceAtLeast(1),
                                isFocusedInPager = isFocused,
                                slotAppearance = sessionPalettes.forCourse(course.id),
                                onClick = {
                                    if (isFocused) {
                                        onSelectCourse(course.id)
                                    } else {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        coroutineScope.launch {
                                            pagerState.animateScrollToPage(courseIndex)
                                        }
                                    }
                                },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (pair.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            }
        }

        if (upcomingSubtopics.isNotEmpty()) {
            UpcomingSubtopicsChipStrip(
                topicId = topic.id,
                subtopics = upcomingSubtopics,
                topicSlot = topicSlot,
                onPreviewSubtopic = onPreviewUpcomingSubtopic
            )
        }
    }
}

@Composable
private fun UpcomingSubtopicsChipStrip(
    topicId: String,
    subtopics: List<SubtopicCourse>,
    topicSlot: CatalogSlotAppearance,
    onPreviewSubtopic: (String) -> Unit
) {
    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("catalog_upcoming_subtopics_$topicId"),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items(subtopics, key = { it.id }) { subtopic ->
            Box(
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .clickable(role = Role.Button) { onPreviewSubtopic(subtopic.title) }
                    .testTag("catalog_upcoming_course_${subtopic.id}"),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = CircleShape,
                    color = ObsidianContainer.copy(alpha = 0.86f),
                    border = BorderStroke(1.dp, topicSlot.palette.luminousColor.copy(alpha = 0.28f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(topicSlot.palette.luminousColor.copy(alpha = 0.78f))
                        )
                        Text(
                            text = subtopic.title,
                            style = MaterialTheme.typography.labelMedium,
                            fontFamily = PlusJakartaSansFamily,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Medium,
                            maxLines = 1
                        )
                        Text(
                            text = "Soon",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontSize = 10.sp
                            ),
                            color = topicSlot.palette.luminousColor.copy(alpha = 0.85f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TelemetryGlassPill(
    icon: ImageVector,
    iconTint: Color,
    contentDescription: String,
    value: Int,
    suffix: String
) {
    Surface(
        shape = CircleShape,
        color = ObsidianVoid.copy(alpha = 0.42f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.20f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = iconTint,
                modifier = Modifier.size(12.dp)
            )
            KineticCounterText(
                targetValue = value,
                suffix = suffix,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = JetBrainsMonoFamily,
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    fontFeatureSettings = "tnum"
                ),
                color = Color.White
            )
        }
    }
}

@Composable
private fun AtmospherePickerStrip(
    selected: AtmosphereChoice,
    onSelect: (AtmosphereChoice) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        modifier = modifier
            .fillMaxWidth()
            .testTag("atmosphere_picker_row"),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        items(AtmosphereChoice.entries, key = { it.name }) { choice ->
            val isSelected = choice == selected
            val compactLabel = when (choice) {
                AtmosphereChoice.AUTO -> "Auto"
                AtmosphereChoice.AURORA_SILK -> "Aurora"
                AtmosphereChoice.COBALT_STIPPLE -> "Cobalt"
                AtmosphereChoice.EMBER_RIBBON -> "Ember"
                AtmosphereChoice.GOOGLE_PRISM -> "Prism"
            }

            Box(
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .clickable(role = Role.Tab) { onSelect(choice) }
                    .testTag("atmosphere_chip_${choice.name.lowercase()}"),
                contentAlignment = Alignment.Center
            ) {
                Surface(
                    shape = CircleShape,
                    color = if (isSelected) {
                        MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.94f)
                    } else {
                        ObsidianContainer.copy(alpha = 0.84f)
                    },
                    border = BorderStroke(
                        width = if (isSelected) 1.15.dp else 1.dp,
                        brush = if (isSelected) {
                            Brush.linearGradient(
                                listOf(
                                    Color.White.copy(alpha = 0.28f),
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.68f)
                                )
                            )
                        } else {
                            Brush.linearGradient(
                                listOf(
                                    Color.White.copy(alpha = 0.14f),
                                    Color.White.copy(alpha = 0.04f)
                                )
                            )
                        }
                    ),
                    modifier = Modifier.height(36.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(9.dp)
                                .clip(CircleShape)
                                .background(Brush.linearGradient(choice.swatchColors))
                        )
                        Text(
                            text = compactLabel,
                            style = MaterialTheme.typography.labelMedium,
                            fontFamily = PlusJakartaSansFamily,
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                            maxLines = 1
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CatalogSectionFilterHeader(
    activeFilter: CatalogFilter,
    onSelectFilter: (CatalogFilter) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Courses",
            style = MaterialTheme.typography.titleSmall.copy(fontSize = 15.sp),
            fontFamily = PlusJakartaSansFamily,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            CatalogFilter.entries.forEach { filter ->
                val isSelected = filter == activeFilter

                Box(
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clickable(role = Role.Tab) { onSelectFilter(filter) }
                        .testTag("catalog_filter_${filter.name.lowercase()}"),
                    contentAlignment = Alignment.Center
                ) {
                    Surface(
                        shape = CircleShape,
                        color = if (isSelected) {
                            MaterialTheme.colorScheme.secondaryContainer
                        } else {
                            ObsidianContainer.copy(alpha = 0.78f)
                        },
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)
                            } else {
                                Color.White.copy(alpha = 0.12f)
                            }
                        )
                    ) {
                        Text(
                            text = filter.label,
                            style = MaterialTheme.typography.labelMedium,
                            fontFamily = PlusJakartaSansFamily,
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.onSecondaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }
    }
}

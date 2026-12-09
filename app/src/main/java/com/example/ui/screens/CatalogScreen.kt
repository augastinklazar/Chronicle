package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudDone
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.CourseRegistry
import com.example.model.MainTopic
import com.example.ui.components.GradientProgressBar
import com.example.ui.components.KineticCounterText
import com.example.ui.components.KineticHeadline
import com.example.ui.components.PremiumTemplateHeroCard
import com.example.ui.components.everChangingHomeAuroraBackdrop
import com.example.ui.components.staggeredMotionReveal
import com.example.ui.theme.AtmosphereChoice
import com.example.ui.theme.CatalogSlotAppearance
import com.example.ui.theme.FrauncesDisplayFamily
import com.example.ui.theme.GoogleSansBodyFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalAtmosphereChoice
import com.example.ui.theme.ObsidianContainer
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.PlusJakartaSansFamily
import com.example.ui.theme.selectCatalogSessionPalettes
import com.example.viewmodel.ChronicleUiState
import com.example.viewmodel.CloudSyncStatus
import java.util.Calendar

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
    var activeFilter by rememberSaveable { mutableStateOf(CatalogFilter.ALL) }
    var showAtmosphereStudio by rememberSaveable { mutableStateOf(true) }
    var previewedUpcomingTopic by remember { mutableStateOf<MainTopic?>(null) }

    // Session-stable curated non-repeating palette plan so every visible card has a distinct mood & motion phase
    val sessionSeed = rememberSaveable { (System.nanoTime() and 0x7FFFFFFFL).toInt() }
    val sessionPalettes = remember(sessionSeed) { selectCatalogSessionPalettes(sessionSeed) }

    val liveTopics = remember { CourseRegistry.mainTopics.filter { it.isAvailable } }
    val upcomingTopics = remember { CourseRegistry.mainTopics.filter { !it.isAvailable } }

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

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
                .testTag("catalog_library_list"),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 36.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Tier 1A: Minimal, Warm Learner Header
            item(key = "catalog_masthead") {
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
                    modifier = Modifier.staggeredMotionReveal(index = 0, key = "catalog_hero")
                )
            }

            // Tier 1B: Whisper-Quiet Compact Atmosphere Switcher (toggled by header orb button)
            item(key = "atmosphere_picker") {
                AnimatedVisibility(
                    visible = showAtmosphereStudio,
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    AtmospherePickerStrip(
                        selected = activeAtmosphere,
                        onSelect = { choice ->
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onSelectAtmosphere(choice)
                        },
                        modifier = Modifier.staggeredMotionReveal(index = 1, key = "atmosphere_picker")
                    )
                }
            }

            // Tier 2: One-Tap "Pick up where you left off" Quick-Resume Dock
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
                    modifier = Modifier.staggeredMotionReveal(index = 2, key = "quick_resume")
                )
            }

            // Tier 3A: Clean Section Heading + Filter Pills (All | Available | Upcoming)
            item(key = "catalog_section_label") {
                CatalogSectionFilterHeader(
                    activeFilter = activeFilter,
                    onSelectFilter = { filter ->
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        activeFilter = filter
                    },
                    modifier = Modifier.staggeredMotionReveal(index = 3, key = "catalog_section")
                )
            }

            // Tier 3B: Live Disciplines grouped cleanly under their Main Topic headers (History, Polity)
            item(key = "live_flagship_courses") {
                AnimatedVisibility(
                    visible = activeFilter != CatalogFilter.UPCOMING && liveTopics.isNotEmpty(),
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(22.dp)
                    ) {
                        liveTopics.forEachIndexed { topicIdx, topic ->
                            val topicLiveCourses = remember(topic) {
                                topic.subtopics.filter { it.isAvailable }
                            }
                            val topicUpcomingSubtopics = remember(topic) {
                                topic.subtopics.filter { !it.isAvailable }
                            }
                            val topicSlot = sessionPalettes.forTopic(topic.id)

                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("catalog_topic_${topic.id}"),
                                verticalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                // Main Topic Discipline Header
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 4.dp),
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
                                            border = BorderStroke(
                                                1.dp,
                                                topicSlot.palette.luminousColor.copy(alpha = 0.42f)
                                            ),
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

                                    Text(
                                        text = if (topicLiveCourses.size == 1) {
                                            "1 live course"
                                        } else {
                                            "${topicLiveCourses.size} live courses"
                                        },
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            fontFeatureSettings = "tnum"
                                        ),
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }

                                // Live Course Poster Cards for this Main Topic
                                if (isExpandedLayout && topicLiveCourses.size >= 2) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                                    ) {
                                        topicLiveCourses.forEachIndexed { idx, course ->
                                            val progressPair = uiState.courseProgressByCourseId[course.id]
                                                ?: (0 to course.lessonCount)
                                            FlagshipExhibitionPosterCard(
                                                course = course,
                                                completedLessons = progressPair.first,
                                                totalLessons = progressPair.second.coerceAtLeast(1),
                                                isCurrentlyActive = course.id == uiState.activeCourseId,
                                                slotAppearance = sessionPalettes.forCourse(course.id),
                                                onClick = {
                                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                                    onSelectCourse(course.id)
                                                },
                                                modifier = Modifier
                                                    .weight(1f)
                                                    .staggeredMotionReveal(index = topicIdx * 3 + idx + 4, key = course.id)
                                            )
                                        }
                                    }
                                } else {
                                    Column(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalArrangement = Arrangement.spacedBy(14.dp)
                                    ) {
                                        topicLiveCourses.forEachIndexed { idx, course ->
                                            val progressPair = uiState.courseProgressByCourseId[course.id]
                                                ?: (0 to course.lessonCount)
                                            FlagshipExhibitionPosterCard(
                                                course = course,
                                                completedLessons = progressPair.first,
                                                totalLessons = progressPair.second.coerceAtLeast(1),
                                                isCurrentlyActive = course.id == uiState.activeCourseId,
                                                slotAppearance = sessionPalettes.forCourse(course.id),
                                                onClick = {
                                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                                    onSelectCourse(course.id)
                                                },
                                                modifier = Modifier.staggeredMotionReveal(
                                                    index = topicIdx * 3 + idx + 4,
                                                    key = course.id
                                                )
                                            )
                                        }
                                    }
                                }

                                // Compact upcoming subtopic chips for live topics with planned tracks (e.g., Polity)
                                if (topicUpcomingSubtopics.isNotEmpty() && activeFilter != CatalogFilter.LIVE) {
                                    LazyRow(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("catalog_upcoming_subtopics_${topic.id}"),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        items(topicUpcomingSubtopics, key = { it.id }) { subtopic ->
                                            Box(
                                                modifier = Modifier
                                                    .heightIn(min = 48.dp)
                                                    .clickable(role = Role.Button) {
                                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                                        onComingSoonClicked(subtopic.title)
                                                        previewedUpcomingTopic = topic
                                                    }
                                                    .testTag("catalog_upcoming_course_${subtopic.id}"),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Surface(
                                                    shape = CircleShape,
                                                    color = ObsidianContainer.copy(alpha = 0.86f),
                                                    border = BorderStroke(
                                                        1.dp,
                                                        topicSlot.palette.luminousColor.copy(alpha = 0.28f)
                                                    )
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
                            }
                        }
                    }
                }
            }

            // Tier 4: "Coming next" Horizontal Shelf with Unique Palettes per Subject
            item(key = "upcoming_disciplines_shelf") {
                AnimatedVisibility(
                    visible = activeFilter != CatalogFilter.LIVE && upcomingTopics.isNotEmpty(),
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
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
                                style = MaterialTheme.typography.titleMedium,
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
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            itemsIndexed(
                                items = upcomingTopics,
                                key = { _, topic -> topic.id }
                            ) { idx, topic ->
                                val folioNumeral = (idx + liveTopics.size + 1).toString().padStart(2, '0')
                                UpcomingDisciplineShelfCard(
                                    folioNumeral = folioNumeral,
                                    topic = topic,
                                    slotAppearance = sessionPalettes.forTopic(topic.id),
                                    onClick = {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        onComingSoonClicked(topic.title)
                                        previewedUpcomingTopic = topic
                                    },
                                    modifier = Modifier.staggeredMotionReveal(
                                        index = idx + 6,
                                        key = "upcoming_${topic.id}"
                                    )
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

@OptIn(ExperimentalLayoutApi::class)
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

    val spec = headerAppearance.palette
    val useCustomPalette = atmosphere.fixedTemplate == null
    val resolvedTemplate = atmosphere.resolve(spec.template)

    PremiumTemplateHeroCard(
        style = resolvedTemplate,
        shape = RoundedCornerShape(28.dp),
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
                .padding(horizontal = 20.dp, vertical = 18.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Top bar: Warm time-aware greeting left; minimal telemetry pills + atmosphere orb toggle right
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Row(
                    modifier = Modifier.align(Alignment.CenterVertically),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = greeting,
                        style = MaterialTheme.typography.labelMedium,
                        fontFamily = PlusJakartaSansFamily,
                        color = Color.White.copy(alpha = 0.78f),
                        fontWeight = FontWeight.Medium
                    )
                    val syncIcon = if (cloudStatus == CloudSyncStatus.SYNCED) {
                        Icons.Default.CloudDone
                    } else {
                        Icons.Default.OfflinePin
                    }
                    Icon(
                        imageVector = syncIcon,
                        contentDescription = if (cloudStatus == CloudSyncStatus.SYNCED) "Synced" else "Saved on device",
                        tint = Color(0xFF6DD58C).copy(alpha = 0.85f),
                        modifier = Modifier.size(13.dp)
                    )
                }

                FlowRow(
                    modifier = Modifier.align(Alignment.CenterVertically),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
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
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Psychology,
                                    contentDescription = "Reviews due",
                                    tint = spec.luminousColor,
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = "${uiState.dueCodexCount}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        fontFeatureSettings = "tnum"
                                    ),
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    // Compact Theme/Atmosphere orb toggle button with 48dp M3 minimum touch target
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
                                    Color.White.copy(alpha = 0.42f)
                                } else {
                                    Color.White.copy(alpha = 0.22f)
                                }
                            ),
                            modifier = Modifier.size(28.dp)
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

            // Warm, human learner headline in Fraunces serif
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                KineticHeadline(
                    text = if (totalSealedAcrossCourses > 0) {
                        "Ready to continue?"
                    } else {
                        "What would you like to explore?"
                    },
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontFamily = FrauncesDisplayFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 27.sp,
                        lineHeight = 33.sp
                    ),
                    color = Color.White,
                    staggerDelayMs = 34L
                )

                if (totalSealedAcrossCourses > 0) {
                    Text(
                        text = "$totalSealedAcrossCourses of $totalAvailableAcrossCourses chapters completed",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontFamily = GoogleSansBodyFamily,
                            fontFeatureSettings = "tnum"
                        ),
                        color = Color.White.copy(alpha = 0.78f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }

            // Ultra-slim understated learner progress bar (3.dp)
            GradientProgressBar(
                progress = overallProgress,
                gradientColors = listOf(spec.luminousColor, Color(0xFF6DD58C), Color(0xFFFDD663)),
                trackColor = Color.White.copy(alpha = 0.15f),
                height = 3.dp
            )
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
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = contentDescription,
                tint = iconTint,
                modifier = Modifier.size(13.dp)
            )
            KineticCounterText(
                targetValue = value,
                suffix = suffix,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = JetBrainsMonoFamily,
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

            // 48dp minimum accessible touch target wrapping a sleek 36dp frosted glass capsule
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CatalogSectionFilterHeader(
    activeFilter: CatalogFilter,
    onSelectFilter: (CatalogFilter) -> Unit,
    modifier: Modifier = Modifier
) {
    FlowRow(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = "Courses",
            style = MaterialTheme.typography.titleMedium,
            fontFamily = PlusJakartaSansFamily,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier
                .align(Alignment.CenterVertically)
                .padding(end = 8.dp)
        )

        Row(
            modifier = Modifier.align(Alignment.CenterVertically),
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
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }
    }
}

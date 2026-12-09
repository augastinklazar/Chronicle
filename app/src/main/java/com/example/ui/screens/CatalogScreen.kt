package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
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
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.CourseRegistry
import com.example.model.MainTopic
import com.example.ui.components.GoogleFourColorDots
import com.example.ui.components.GradientProgressBar
import com.example.ui.components.KineticCounterText
import com.example.ui.components.KineticHeadline
import com.example.ui.components.PremiumTemplateHeroCard
import com.example.ui.components.everChangingHomeAuroraBackdrop
import com.example.ui.components.staggeredMotionReveal
import com.example.ui.theme.AtmosphereChoice
import com.example.ui.theme.GradientTemplateStyle
import com.example.ui.theme.LocalAtmosphereChoice
import com.example.ui.theme.ObsidianContainer
import com.example.ui.theme.ObsidianVoid
import com.example.viewmodel.ChronicleUiState
import com.example.viewmodel.CloudSyncStatus

private enum class CatalogFilter(val label: String) {
    ALL("All"),
    LIVE("Live"),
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
    var previewedUpcomingTopic by remember { mutableStateOf<MainTopic?>(null) }

    val historyTopic = remember { CourseRegistry.mainTopics.firstOrNull { it.isAvailable } }
    val liveCourses = remember(historyTopic) { historyTopic?.subtopics.orEmpty().filter { it.isAvailable } }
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
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 30.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Tier 1A: Compact, Breathing Editorial Masthead
            item(key = "catalog_masthead") {
                CatalogGoogleHeroHeader(
                    uiState = uiState,
                    cloudStatus = cloudStatus,
                    atmosphere = activeAtmosphere,
                    modifier = Modifier.staggeredMotionReveal(index = 0, key = "catalog_hero")
                )
            }

            // Tier 1B: Integrated Ultra-Sleek Atmosphere Studio Strip
            item(key = "atmosphere_picker") {
                AtmospherePickerStrip(
                    selected = activeAtmosphere,
                    onSelect = { choice ->
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelectAtmosphere(choice)
                    },
                    modifier = Modifier.staggeredMotionReveal(index = 1, key = "atmosphere_picker")
                )
            }

            // Tier 2: One-Tap "Continue Your Expedition" Quick-Resume Dock
            item(key = "quick_resume_dock") {
                ContinueExpeditionDock(
                    courseId = uiState.activeCourseId,
                    courseTitle = activeCourseTitle,
                    nextLessonTitle = nextRecommendedLessonTitle,
                    isFirstChapter = uiState.totalCompletedLessons == 0,
                    onResume = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelectCourse(uiState.activeCourseId)
                    },
                    modifier = Modifier.staggeredMotionReveal(index = 2, key = "quick_resume")
                )
            }

            // Tier 3A: Editorial Section Header + Interactive Filter Pills (All | Live | Upcoming)
            item(key = "catalog_section_label") {
                CatalogSectionFilterHeader(
                    activeFilter = activeFilter,
                    liveCount = liveCourses.size,
                    upcomingCount = upcomingTopics.size,
                    onSelectFilter = { filter ->
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        activeFilter = filter
                    },
                    modifier = Modifier.staggeredMotionReveal(index = 3, key = "catalog_section")
                )
            }

            // Tier 3B: Live Flagship Courses — Full-Bleed Exhibition Poster Cards
            item(key = "live_flagship_courses") {
                AnimatedVisibility(
                    visible = activeFilter != CatalogFilter.UPCOMING && liveCourses.isNotEmpty(),
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    val containerModifier = Modifier
                        .fillMaxWidth()
                        .testTag("catalog_topic_${historyTopic?.id ?: "history"}")

                    if (isExpandedLayout && liveCourses.size >= 2) {
                        Row(
                            modifier = containerModifier,
                            horizontalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            liveCourses.forEachIndexed { idx, course ->
                                val progressPair = uiState.courseProgressByCourseId[course.id]
                                    ?: (0 to course.lessonCount)
                                FlagshipExhibitionPosterCard(
                                    course = course,
                                    completedLessons = progressPair.first,
                                    totalLessons = progressPair.second.coerceAtLeast(1),
                                    isCurrentlyActive = course.id == uiState.activeCourseId,
                                    onClick = {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        onSelectCourse(course.id)
                                    },
                                    modifier = Modifier
                                        .weight(1f)
                                        .staggeredMotionReveal(index = idx + 4, key = course.id)
                                )
                            }
                        }
                    } else {
                        Column(
                            modifier = containerModifier,
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            liveCourses.forEachIndexed { idx, course ->
                                val progressPair = uiState.courseProgressByCourseId[course.id]
                                    ?: (0 to course.lessonCount)
                                FlagshipExhibitionPosterCard(
                                    course = course,
                                    completedLessons = progressPair.first,
                                    totalLessons = progressPair.second.coerceAtLeast(1),
                                    isCurrentlyActive = course.id == uiState.activeCourseId,
                                    onClick = {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        onSelectCourse(course.id)
                                    },
                                    modifier = Modifier.staggeredMotionReveal(index = idx + 4, key = course.id)
                                )
                            }
                        }
                    }
                }
            }

            // Tier 4: Upcoming Disciplines — Sleek Horizontal Exhibition Shelf
            item(key = "upcoming_disciplines_shelf") {
                AnimatedVisibility(
                    visible = activeFilter != CatalogFilter.LIVE && upcomingTopics.isNotEmpty(),
                    enter = fadeIn() + expandVertically(),
                    exit = fadeOut() + shrinkVertically()
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 4.dp, vertical = 2.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Coming to the Archive",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = "${upcomingTopics.size} disciplines",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }

                        LazyRow(
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("catalog_upcoming_shelf"),
                            contentPadding = PaddingValues(horizontal = 4.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            itemsIndexed(
                                items = upcomingTopics,
                                key = { _, topic -> topic.id }
                            ) { idx, topic ->
                                val folioNumeral = (idx + 2).toString().padStart(2, '0')
                                UpcomingDisciplineShelfCard(
                                    folioNumeral = folioNumeral,
                                    topic = topic,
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

            // Colophon
            item(key = "catalog_colophon") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp, bottom = 6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    GoogleFourColorDots(dotSize = 5.dp)
                    Text(
                        text = "Chronicle · Offline-first knowledge with FSRS-4.5 retention",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }

    val activePreviewTopic = previewedUpcomingTopic
    if (activePreviewTopic != null) {
        UpcomingSyllabusPreviewSheet(
            topic = activePreviewTopic,
            onDismiss = { previewedUpcomingTopic = null }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CatalogGoogleHeroHeader(
    uiState: ChronicleUiState,
    cloudStatus: CloudSyncStatus,
    atmosphere: AtmosphereChoice,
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

    PremiumTemplateHeroCard(
        style = atmosphere.resolve(GradientTemplateStyle.AURORA_SILK),
        shape = RoundedCornerShape(28.dp),
        intensity = 1.0f,
        scrimOverlay = true,
        accentGlowColor = Color(0xFF86FFF6),
        showContours = true,
        modifier = modifier
            .fillMaxWidth()
            .testTag("catalog_masthead")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 18.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Top bar: CHRONICLE pill left; compact glass telemetry pills right (wrapping cleanly)
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Surface(
                    shape = CircleShape,
                    color = ObsidianVoid.copy(alpha = 0.42f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.24f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        GoogleFourColorDots(dotSize = 4.5.dp)
                        Text(
                            text = "CHRONICLE",
                            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.8.sp),
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val syncIcon = if (cloudStatus == CloudSyncStatus.SYNCED) {
                        Icons.Default.CloudDone
                    } else {
                        Icons.Default.OfflinePin
                    }
                    Surface(
                        shape = CircleShape,
                        color = ObsidianVoid.copy(alpha = 0.40f),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.20f))
                    ) {
                        Box(
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 5.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = syncIcon,
                                contentDescription = if (cloudStatus == CloudSyncStatus.SYNCED) "Cloud synced" else "Offline ready",
                                tint = Color(0xFF6DD58C),
                                modifier = Modifier.size(13.dp)
                            )
                        }
                    }

                    TelemetryGlassPill(
                        icon = Icons.Default.LocalFireDepartment,
                        iconTint = Color(0xFFFDD663),
                        contentDescription = "Streak",
                        value = uiState.stats.currentStreakDays,
                        suffix = "d"
                    )

                    TelemetryGlassPill(
                        icon = Icons.Default.Stars,
                        iconTint = Color(0xFF86FFF6),
                        contentDescription = "Scholar XP",
                        value = uiState.stats.totalXp,
                        suffix = " XP"
                    )

                    if (uiState.dueCodexCount > 0) {
                        Surface(
                            shape = CircleShape,
                            color = ObsidianVoid.copy(alpha = 0.68f),
                            border = BorderStroke(1.dp, Color(0xFF8AB4F8).copy(alpha = 0.55f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Psychology,
                                    contentDescription = "FSRS reviews due",
                                    tint = Color(0xFF8AB4F8),
                                    modifier = Modifier.size(13.dp)
                                )
                                Text(
                                    text = "${uiState.dueCodexCount} due",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color.White,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Headline + crisp 1-line subtitle
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                KineticHeadline(
                    text = "Chronicle",
                    style = MaterialTheme.typography.displayMedium,
                    color = Color.White,
                    staggerDelayMs = 42L
                )
                Text(
                    text = "Interactive history, chrono-atlases & spaced-repetition codex.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.White.copy(alpha = 0.88f),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            // Slim anchored mastery progress bar
            Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${uiState.activeTier.title} · ${uiState.activeTier.identity}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White.copy(alpha = 0.86f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "$totalSealedAcrossCourses / $totalAvailableAcrossCourses sealed",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                GradientProgressBar(
                    progress = overallProgress,
                    gradientColors = listOf(Color(0xFF8AB4F8), Color(0xFF1DE7A6), Color(0xFFFDD663)),
                    trackColor = Color.White.copy(alpha = 0.16f),
                    height = 4.dp
                )
            }
        }
    }
}

@Composable
private fun TelemetryGlassPill(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    iconTint: Color,
    contentDescription: String,
    value: Int,
    suffix: String
) {
    Surface(
        shape = CircleShape,
        color = ObsidianVoid.copy(alpha = 0.42f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.22f))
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
                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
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

            // 48dp minimum accessible touch target wrapping a sleek 38dp frosted glass capsule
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
                        width = if (isSelected) 1.2.dp else 1.dp,
                        brush = if (isSelected) {
                            Brush.linearGradient(
                                listOf(
                                    Color.White.copy(alpha = 0.30f),
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.72f)
                                )
                            )
                        } else {
                            Brush.linearGradient(
                                listOf(
                                    Color.White.copy(alpha = 0.16f),
                                    Color.White.copy(alpha = 0.05f)
                                )
                            )
                        }
                    ),
                    modifier = Modifier.height(38.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(10.dp)
                                .clip(CircleShape)
                                .background(Brush.linearGradient(choice.swatchColors))
                        )
                        Text(
                            text = compactLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.onPrimaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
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
    liveCount: Int,
    upcomingCount: Int,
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
            text = "Featured Expeditions",
            style = MaterialTheme.typography.titleMedium,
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
                val pillText = when (filter) {
                    CatalogFilter.ALL -> "All"
                    CatalogFilter.LIVE -> "Live ($liveCount)"
                    CatalogFilter.UPCOMING -> "Upcoming ($upcomingCount)"
                }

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
                            text = pillText,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isSelected) {
                                MaterialTheme.colorScheme.onSecondaryContainer
                            } else {
                                MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                }
            }
        }
    }
}

package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Layers
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.ViewColumn
import androidx.compose.material.icons.filled.ViewStream
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.ChronoRegionTrack
import com.example.model.GlobalTimeSlice
import com.example.model.HistoricalEra
import com.example.model.TimelineMilestone
import com.example.ui.components.ChronicleHaptics
import com.example.ui.components.EditorialSpecRuleRow
import com.example.ui.components.HairlineCenterDotDivider
import com.example.ui.components.InkHairlineCard
import com.example.ui.components.KineticDateBadge
import com.example.ui.components.KineticHeadline
import com.example.ui.components.multiColorGradientBorder
import com.example.ui.components.premiumGradientTemplate
import com.example.ui.components.tactileSpringPress
import com.example.ui.theme.ChronicleMotion
import com.example.ui.theme.CormorantDisplayFamily
import com.example.ui.theme.GradientTemplateStyle
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalAtmosphereChoice
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.ui.theme.LocalReducedMotion
import com.example.ui.theme.eraAccentFor
import com.example.viewmodel.TimelineUiState
import kotlinx.coroutines.launch
import kotlin.math.abs

/**
 * Deterministically assigns each [TimelineMilestone] to the single [GlobalTimeSlice]
 * with the smallest chronological distance `abs(milestone.yearNumeric - slice.yearNumeric)`.
 * Guarantees 0 orphaned milestones and 0 cross-slice duplicates.
 */
fun assignMilestonesToNearestSlices(
    milestones: List<TimelineMilestone>,
    slices: List<GlobalTimeSlice>
): Map<String, List<TimelineMilestone>> {
    if (slices.isEmpty()) return emptyMap()
    val grouped = linkedMapOf<String, MutableList<TimelineMilestone>>()
    slices.forEach { grouped[it.id] = mutableListOf() }
    milestones.forEach { milestone ->
        val nearest = slices.minByOrNull { slice ->
            abs(milestone.yearNumeric - slice.yearNumeric)
        } ?: return@forEach
        grouped.getOrPut(nearest.id) { mutableListOf() }.add(milestone)
    }
    return grouped
}

private data class TimelineHudInfo(
    val eraId: String,
    val eraLabel: String,
    val dateLabel: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimelineScreen(
    state: TimelineUiState,
    unlockedEraIds: Set<String>,
    onToggleAtlasMode: (Boolean) -> Unit,
    onTogglePinnedTrack: (ChronoRegionTrack) -> Unit,
    onTimeSliceExplored: () -> Unit,
    onSelectEra: (String?) -> Unit,
    onSelectRegion: (String) -> Unit,
    onSearchChange: (String) -> Unit,
    onOpenLesson: (String) -> Unit,
    onLockedLessonClicked: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    val atmosphere = LocalAtmosphereChoice.current
    val isDark = LocalChronicleDarkMode.current
    val reducedMotion = LocalReducedMotion.current
    val scope = rememberCoroutineScope()

    var inspectedMilestone by remember { mutableStateOf<TimelineMilestone?>(null) }
    var inspectedSlice by remember { mutableStateOf<GlobalTimeSlice?>(null) }

    val atlasListState = rememberLazyListState()
    val spineListState = rememberLazyListState()

    val milestonesBySliceId = remember(state.globalTimeSlices, state.allCatalogMilestones) {
        assignMilestonesToNearestSlices(state.allCatalogMilestones, state.globalTimeSlices)
    }

    val isHeaderCollapsed by remember(state.isMultiTrackAtlas) {
        derivedStateOf {
            val activeState = if (state.isMultiTrackAtlas) atlasListState else spineListState
            activeState.firstVisibleItemIndex > 0 || activeState.firstVisibleItemScrollOffset > 48
        }
    }

    val activeHudInfo by remember(
        state.isMultiTrackAtlas,
        state.globalTimeSlices,
        state.milestones,
        state.catalogEras,
        state.selectedEraId,
        state.activeCourseSpanLabel,
        milestonesBySliceId
    ) {
        derivedStateOf {
            if (state.isMultiTrackAtlas) {
                val sliceIdx = (atlasListState.firstVisibleItemIndex - 1).coerceAtLeast(0)
                val slice = state.globalTimeSlices.getOrNull(sliceIdx) ?: state.globalTimeSlices.firstOrNull()
                val eraId = slice?.let { milestonesBySliceId[it.id]?.firstOrNull()?.eraId }
                    ?: state.catalogEras.firstOrNull()?.id
                    ?: "era_1"
                val era = state.catalogEras.firstOrNull { it.id == eraId }
                TimelineHudInfo(
                    eraId = eraId,
                    eraLabel = era?.let { "ERA ${it.romanNumeral}" } ?: "ATLAS",
                    dateLabel = slice?.yearLabel ?: state.activeCourseSpanLabel
                )
            } else {
                val milestone = state.milestones.getOrNull(spineListState.firstVisibleItemIndex)
                    ?: state.milestones.firstOrNull()
                val eraId = milestone?.eraId
                    ?: state.selectedEraId
                    ?: state.catalogEras.firstOrNull()?.id
                    ?: "era_1"
                val era = state.catalogEras.firstOrNull { it.id == eraId }
                TimelineHudInfo(
                    eraId = eraId,
                    eraLabel = era?.let { "ERA ${it.romanNumeral}" } ?: "SPINE",
                    dateLabel = milestone?.yearLabel ?: state.activeCourseSpanLabel
                )
            }
        }
    }

    val activeEraAccent = eraAccentFor(activeHudInfo.eraId, isDark)
    val tintSpec = remember(reducedMotion) {
        tween<Color>(durationMillis = if (reducedMotion) 0 else 520)
    }
    val animatedVoidTint by animateColorAsState(
        targetValue = activeEraAccent.gradientColors.getOrElse(0) { activeEraAccent.primary },
        animationSpec = tintSpec,
        label = "timeline_void_tint"
    )
    val animatedMidTint by animateColorAsState(
        targetValue = activeEraAccent.gradientColors.getOrElse(1) { activeEraAccent.secondary },
        animationSpec = tintSpec,
        label = "timeline_mid_tint"
    )
    val animatedLumTint by animateColorAsState(
        targetValue = activeEraAccent.gradientColors.getOrElse(2) { activeEraAccent.primary },
        animationSpec = tintSpec,
        label = "timeline_lum_tint"
    )
    val useDynamicEraTints = atmosphere.fixedTemplate == null

    Box(
        modifier = modifier
            .fillMaxSize()
            .premiumGradientTemplate(
                style = atmosphere.resolve(GradientTemplateStyle.COBALT_STIPPLE),
                intensity = 0.45f,
                scrimOverlay = false,
                voidTint = if (useDynamicEraTints) animatedVoidTint else null,
                midTint = if (useDynamicEraTints) animatedMidTint else null,
                luminousTint = if (useDynamicEraTints) animatedLumTint else null,
                animate = !reducedMotion
            ),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AnimatedVisibility(
                    visible = !isHeaderCollapsed,
                    enter = if (reducedMotion) fadeIn(tween(0)) else expandVertically() + fadeIn(tween(200)),
                    exit = if (reducedMotion) fadeOut(tween(0)) else shrinkVertically() + fadeOut(tween(150))
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Text(
                            text = if (state.isMultiTrackAtlas) {
                                "SYNCHRONIZED CHRONO-ATLAS · ${state.activeCourseTitle.uppercase()}"
                            } else {
                                "CHRONOLOGICAL SPINE · ${state.activeCourseSpanLabel}"
                            },
                            fontFamily = JetBrainsMonoFamily,
                            style = MaterialTheme.typography.labelSmall,
                            color = activeEraAccent.primary,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        KineticHeadline(
                            text = if (state.isMultiTrackAtlas) "Chrono-Atlas" else "${state.activeCourseTitle} Timeline",
                            style = MaterialTheme.typography.displayMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                            staggerDelayMs = 40L
                        )
                    }
                }

                // Always-visible Live Era / Century HUD + Mode Toggle Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        modifier = Modifier.weight(1f),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = activeEraAccent.primary.copy(alpha = 0.16f),
                            border = BorderStroke(1.dp, activeEraAccent.primary.copy(alpha = 0.35f))
                        ) {
                            Text(
                                text = activeHudInfo.eraLabel,
                                fontFamily = JetBrainsMonoFamily,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = activeEraAccent.primary,
                                maxLines = 1,
                                modifier = Modifier.padding(horizontal = 7.dp, vertical = 4.dp)
                            )
                        }
                        KineticDateBadge(
                            dateText = activeHudInfo.dateLabel,
                            accentColor = activeEraAccent.primary,
                            containerColor = activeEraAccent.container,
                            modifier = Modifier.testTag("timeline_active_hud_badge")
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    // Mode Toggle: Chrono-Atlas vs Spine
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        FilterChip(
                            selected = state.isMultiTrackAtlas,
                            onClick = {
                                ChronicleHaptics.tick(haptic)
                                onToggleAtlasMode(true)
                            },
                            label = { Text("Atlas") },
                            leadingIcon = { Icon(Icons.Default.ViewColumn, contentDescription = null, modifier = Modifier.size(16.dp)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            modifier = Modifier.testTag("timeline_mode_atlas")
                        )
                        FilterChip(
                            selected = !state.isMultiTrackAtlas,
                            onClick = {
                                ChronicleHaptics.tick(haptic)
                                onToggleAtlasMode(false)
                            },
                            label = { Text("Spine") },
                            leadingIcon = { Icon(Icons.Default.ViewStream, contentDescription = null, modifier = Modifier.size(16.dp)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            modifier = Modifier.testTag("timeline_mode_spine")
                        )
                    }
                }

                HairlineCenterDotDivider(
                    lineColor = MaterialTheme.colorScheme.outline,
                    dotColor = activeEraAccent.primary
                )

                if (state.isMultiTrackAtlas) {
                    // Regional Track Pinning Row
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(state.availableTracks, key = { it.id }) { track ->
                            val pinned = track in state.pinnedTracks
                            FilterChip(
                                selected = pinned,
                                onClick = {
                                    ChronicleHaptics.tick(haptic)
                                    onTogglePinnedTrack(track)
                                },
                                label = { Text(track.shortLabel, style = MaterialTheme.typography.labelSmall) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                                ),
                                modifier = Modifier.testTag("atlas_pin_${track.id}")
                            )
                        }
                    }
                } else {
                    OutlinedTextField(
                        value = state.searchQuery,
                        onValueChange = onSearchChange,
                        placeholder = { Text("Search civilizations, inventions, years...") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search timeline") },
                        trailingIcon = {
                            if (state.searchQuery.isNotEmpty()) {
                                IconButton(onClick = { onSearchChange("") }) {
                                    Icon(Icons.Default.Close, contentDescription = "Clear search")
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(10.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("timeline_search_input")
                    )

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        item(key = "era_all") {
                            FilterChip(
                                selected = state.selectedEraId == null,
                                onClick = {
                                    ChronicleHaptics.tick(haptic)
                                    onSelectEra(null)
                                },
                                label = { Text("All Ages") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("timeline_era_all")
                            )
                        }
                        items(state.catalogEras, key = { it.id }) { era ->
                            FilterChip(
                                selected = state.selectedEraId == era.id,
                                onClick = {
                                    ChronicleHaptics.tick(haptic)
                                    onSelectEra(if (state.selectedEraId == era.id) null else era.id)
                                },
                                label = { Text("Era ${era.romanNumeral}") },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.primary,
                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                                ),
                                modifier = Modifier.testTag("timeline_era_${era.id}")
                            )
                        }
                    }

                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(state.distinctRegions, key = { it }) { region ->
                            FilterChip(
                                selected = state.selectedRegion == region,
                                onClick = {
                                    ChronicleHaptics.tick(haptic)
                                    onSelectRegion(region)
                                },
                                label = { Text(region, style = MaterialTheme.typography.bodySmall) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                    selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                            )
                        }
                    }
                }
            }

            AnimatedContent(
                targetState = state.isMultiTrackAtlas,
                modifier = Modifier.weight(1f),
                transitionSpec = {
                    if (reducedMotion) {
                        fadeIn(tween(120)) togetherWith fadeOut(tween(100))
                    } else {
                        (fadeIn(tween(220)) + scaleIn(
                            initialScale = 0.98f,
                            animationSpec = ChronicleMotion.spatialSpring()
                        )) togetherWith fadeOut(tween(150))
                    }
                },
                label = "timeline_mode_stage"
            ) { isAtlas ->
                if (isAtlas) {
                    MultiTrackChronoAtlasList(
                        slices = state.globalTimeSlices,
                        milestonesBySliceId = milestonesBySliceId,
                        catalogEras = state.catalogEras,
                        activeEraId = activeHudInfo.eraId,
                        pinnedTracks = state.availableTracks.filter { it in state.pinnedTracks },
                        listState = atlasListState,
                        onJumpToListIndex = { targetIndex ->
                            ChronicleHaptics.tick(haptic)
                            scope.launch {
                                if (reducedMotion) {
                                    atlasListState.scrollToItem(targetIndex)
                                } else {
                                    atlasListState.animateScrollToItem(targetIndex)
                                }
                            }
                        },
                        onInspectSlice = { slice ->
                            ChronicleHaptics.confirm(haptic)
                            onTimeSliceExplored()
                            inspectedSlice = slice
                        },
                        onInspectMilestone = { m ->
                            ChronicleHaptics.tick(haptic)
                            inspectedMilestone = m
                        },
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    LazyColumn(
                        state = spineListState,
                        modifier = Modifier
                            .fillMaxSize()
                            .testTag("timeline_milestone_list"),
                        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, bottom = 24.dp)
                    ) {
                        items(items = state.milestones, key = { it.id }) { milestone ->
                            TimelineSpineItem(
                                milestone = milestone,
                                isEraUnlocked = milestone.eraId in unlockedEraIds,
                                onClick = {
                                    ChronicleHaptics.tick(haptic)
                                    inspectedMilestone = milestone
                                },
                                modifier = Modifier.animateItem()
                            )
                        }
                    }
                }
            }
        }
    }

    // Global Time Slice Snapshot Sheet (Vertically scrollable for compact viewports)
    val activeSlice = inspectedSlice
    if (activeSlice != null) {
        ModalBottomSheet(
            onDismissRequest = { inspectedSlice = null },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Surface(
                        shape = RoundedCornerShape(6.dp),
                        color = MaterialTheme.colorScheme.primary
                    ) {
                        Text(
                            text = activeSlice.yearLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = "TIME SLICE SNAPSHOT",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary,
                        fontWeight = FontWeight.Bold
                    )
                }

                Text(
                    text = activeSlice.sliceTitle,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                SnapshotMetaBox(label = "POPULATION CENTERS", body = activeSlice.populationCenters)
                SnapshotMetaBox(label = "DOMINANT TECHNOLOGIES", body = activeSlice.dominantTechnologies)
                SnapshotMetaBox(label = "ACTIVE TRADE CORRIDORS", body = activeSlice.activeTradeCorridors)

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Text(
                    text = "SIMULTANEOUS DEVELOPMENTS ACROSS TRACKS",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                state.availableTracks.forEach { track ->
                    val summary = activeSlice.trackEvents[track.id] ?: return@forEach
                    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                        Text(
                            text = track.shortLabel.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = summary,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }

    // Individual Milestone Sheet (Vertically scrollable for compact viewports)
    val activeMilestone = inspectedMilestone
    if (activeMilestone != null) {
        val isUnlocked = activeMilestone.eraId in unlockedEraIds
        ModalBottomSheet(
            onDismissRequest = { inspectedMilestone = null },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 20.dp, vertical = 8.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                    Surface(shape = RoundedCornerShape(6.dp), color = MaterialTheme.colorScheme.primaryContainer) {
                        Text(
                            text = activeMilestone.yearLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                    Text(
                        text = activeMilestone.region.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
                Text(activeMilestone.title, style = MaterialTheme.typography.headlineMedium)
                EditorialSpecRuleRow(label = "Chronology", value = activeMilestone.yearLabel)
                EditorialSpecRuleRow(label = "Region", value = activeMilestone.region)
                Text(activeMilestone.summary, style = MaterialTheme.typography.bodyLarge)
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "MEANWHILE ACROSS THE WORLD",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(activeMilestone.parallelContext, style = MaterialTheme.typography.bodyMedium)
                    }
                }
                Button(
                    onClick = {
                        val lessonId = activeMilestone.linkedLessonId
                        val eraTitle = activeMilestone.eraTitle
                        inspectedMilestone = null
                        if (isUnlocked) {
                            onOpenLesson(lessonId)
                        } else {
                            onLockedLessonClicked("Unlock $eraTitle on the Journey Map to open this story.")
                        }
                    },
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("timeline_open_story_button")
                ) {
                    Icon(Icons.AutoMirrored.Filled.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(if (isUnlocked) "Read Full Narrative Story" else "Story Locked (${activeMilestone.eraTitle})")
                    if (isUnlocked) {
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun MultiTrackChronoAtlasList(
    slices: List<GlobalTimeSlice>,
    milestonesBySliceId: Map<String, List<TimelineMilestone>>,
    catalogEras: List<HistoricalEra>,
    activeEraId: String,
    pinnedTracks: List<ChronoRegionTrack>,
    listState: LazyListState,
    onJumpToListIndex: (Int) -> Unit,
    onInspectSlice: (GlobalTimeSlice) -> Unit,
    onInspectMilestone: (TimelineMilestone) -> Unit,
    modifier: Modifier = Modifier
) {
    val isDark = LocalChronicleDarkMode.current
    val sharedTrackScroll = rememberScrollState()
    val useHorizontalScroll = pinnedTracks.size > 2
    val surfaceFadeColor = MaterialTheme.colorScheme.surface

    val eraJumpTargets = remember(slices, milestonesBySliceId, catalogEras) {
        catalogEras.mapNotNull { era ->
            val firstSliceIdx = slices.indexOfFirst { slice ->
                milestonesBySliceId[slice.id].orEmpty().any { it.eraId == era.id }
            }
            if (firstSliceIdx >= 0) era to (firstSliceIdx + 1) else null
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Compact Era Quick-Jump Scrubber (I · II · III · ...)
        if (eraJumpTargets.isNotEmpty()) {
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                item(key = "scrubber_label") {
                    Text(
                        text = "JUMP",
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(end = 2.dp)
                    )
                }
                items(eraJumpTargets, key = { it.first.id }) { (era, listIdx) ->
                    val isSelected = era.id == activeEraId
                    val accent = eraAccentFor(era.id, isDark)
                    Surface(
                        shape = CircleShape,
                        color = if (isSelected) accent.primary.copy(alpha = 0.22f)
                        else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        border = BorderStroke(
                            width = 1.dp,
                            color = if (isSelected) accent.primary.copy(alpha = 0.72f)
                            else MaterialTheme.colorScheme.outlineVariant
                        ),
                        modifier = Modifier
                            .clickable(role = Role.Button) { onJumpToListIndex(listIdx) }
                            .testTag("atlas_era_jump_${era.id}")
                    ) {
                        Text(
                            text = era.romanNumeral,
                            fontFamily = JetBrainsMonoFamily,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isSelected) accent.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp)
                        )
                    }
                }
            }
        }

        // Synchronized Sticky Track Column-Header Strip when 3+ tracks are pinned
        if (useHorizontalScroll) {
            StickyAtlasTrackHeaderStrip(
                pinnedTracks = pinnedTracks,
                sharedTrackScroll = sharedTrackScroll,
                fadeEdgeColor = MaterialTheme.colorScheme.background,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
                    .testTag("atlas_sticky_column_headers")
            )
        }

        LazyColumn(
            state = listState,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .testTag("chrono_atlas_list"),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item(key = "atlas_intro") {
                Text(
                    text = if (useHorizontalScroll) {
                        "Slide track columns horizontally to compare ${pinnedTracks.size} synchronized regions, or tap any Time Slice bar for a full snapshot."
                    } else {
                        "Tap any Time Slice bar to compare population centers, technologies, and trade corridors side-by-side."
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            items(slices, key = { it.id }) { slice ->
                val sliceMilestones = milestonesBySliceId[slice.id].orEmpty()
                val primarySliceEraId = sliceMilestones.firstOrNull()?.eraId ?: "era_1"
                val sliceAccent = eraAccentFor(primarySliceEraId, isDark)
                val headerInteraction = remember { MutableInteractionSource() }

                InkHairlineCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .animateItem()
                        .multiColorGradientBorder(
                            colors = sliceAccent.gradientColors,
                            width = 1.25.dp,
                            shape = RoundedCornerShape(24.dp),
                            alpha = 0.50f
                        )
                        .testTag("time_slice_${slice.id}"),
                    borderColor = Color.Transparent
                ) {
                    // Tappable Time Slice Header Bar with Multi-Color Era Gradient Pill
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(sliceAccent.softWashBrush(alphaStart = 0.20f, alphaMid = 0.12f, alphaEnd = 0.05f))
                            .tactileSpringPress(headerInteraction, pressedScale = 0.99f)
                            .clickable(
                                interactionSource = headerInteraction,
                                indication = LocalIndication.current,
                                role = Role.Button
                            ) { onInspectSlice(slice) }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .background(sliceAccent.horizontalBrush())
                            ) {
                                Text(
                                    text = slice.yearLabel,
                                    fontFamily = CormorantDisplayFamily,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 15.sp,
                                    lineHeight = 18.sp,
                                    color = Color.White,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = slice.sliceTitle,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = "TAP FOR TIME SLICE SNAPSHOT",
                                    fontFamily = JetBrainsMonoFamily,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = sliceAccent.primary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Icon(
                                imageVector = Icons.Default.Layers,
                                contentDescription = "Inspect time slice",
                                tint = sliceAccent.primary,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                    }

                    // Parallel Side-by-Side Regional Track Columns (Shared Horizontal Scroll when 3+ pinned)
                    Box(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .then(
                                    if (useHorizontalScroll) {
                                        Modifier.horizontalScroll(sharedTrackScroll)
                                    } else {
                                        Modifier
                                    }
                                )
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            pinnedTracks.forEach { track ->
                                val summaryText = slice.trackEvents[track.id] ?: "Regional developments underway."
                                val trackMilestones = sliceMilestones.filter { it.region in track.regions }
                                val trackEraId = trackMilestones.firstOrNull()?.eraId ?: primarySliceEraId
                                val accent = eraAccentFor(trackEraId, isDark)

                                Surface(
                                    modifier = if (useHorizontalScroll) {
                                        Modifier.width(184.dp)
                                    } else {
                                        Modifier.weight(1f)
                                    },
                                    shape = RoundedCornerShape(10.dp),
                                    color = MaterialTheme.colorScheme.background.copy(alpha = 0.7f),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                                ) {
                                    Column(
                                        modifier = Modifier.padding(10.dp),
                                        verticalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Text(
                                            text = track.shortLabel.uppercase(),
                                            fontFamily = JetBrainsMonoFamily,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = accent.primary,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = summaryText,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )
                                        trackMilestones.forEach { m ->
                                            Surface(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .clickable(role = Role.Button) { onInspectMilestone(m) },
                                                shape = RoundedCornerShape(6.dp),
                                                color = accent.container.copy(alpha = 0.55f)
                                            ) {
                                                Text(
                                                    text = "${m.yearLabel} · ${m.title}",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = accent.onContainer,
                                                    maxLines = 2,
                                                    overflow = TextOverflow.Ellipsis,
                                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 4.dp)
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }

                        if (useHorizontalScroll) {
                            HorizontalEdgeScrims(
                                scrollState = sharedTrackScroll,
                                edgeColor = surfaceFadeColor,
                                modifier = Modifier.matchParentSize()
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StickyAtlasTrackHeaderStrip(
    pinnedTracks: List<ChronoRegionTrack>,
    sharedTrackScroll: ScrollState,
    fadeEdgeColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.90f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(sharedTrackScroll)
                    .padding(horizontal = 12.dp, vertical = 7.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                pinnedTracks.forEachIndexed { idx, track ->
                    Surface(
                        modifier = Modifier.width(184.dp),
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = "0${idx + 1}",
                                fontFamily = JetBrainsMonoFamily,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = track.shortLabel.uppercase(),
                                fontFamily = JetBrainsMonoFamily,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
            HorizontalEdgeScrims(
                scrollState = sharedTrackScroll,
                edgeColor = fadeEdgeColor,
                modifier = Modifier.matchParentSize()
            )
        }
    }
}

@Composable
private fun HorizontalEdgeScrims(
    scrollState: ScrollState,
    edgeColor: Color,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        if (scrollState.canScrollBackward) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterStart)
                    .width(20.dp)
                    .fillMaxHeight()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(edgeColor.copy(alpha = 0.92f), Color.Transparent)
                        )
                    )
            )
        }
        if (scrollState.canScrollForward) {
            Box(
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .width(20.dp)
                    .fillMaxHeight()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(Color.Transparent, edgeColor.copy(alpha = 0.92f))
                        )
                    )
            )
        }
    }
}

@Composable
private fun SnapshotMetaBox(label: String, body: String) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.secondary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = body,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}

/**
 * Single-pass canvas-drawn chronological spine item without [androidx.compose.foundation.layout.IntrinsicSize.Min]
 * double-measurement overhead. Draws the continuous 2dp spine, era-colored node dot, and unlocked halo
 * in one [drawBehind] pass.
 */
@Composable
private fun TimelineSpineItem(
    milestone: TimelineMilestone,
    isEraUnlocked: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = eraAccentFor(milestone.eraId, LocalChronicleDarkMode.current)
    val spineLineColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.70f)
    val nodeColor = if (isEraUnlocked) accent.primary else MaterialTheme.colorScheme.outline
    val interactionSource = remember { MutableInteractionSource() }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .drawBehind {
                val spineX = 14.dp.toPx()
                val nodeY = 26.dp.toPx()
                val strokeWidth = 2.dp.toPx()
                drawLine(
                    color = spineLineColor,
                    start = Offset(spineX, 0f),
                    end = Offset(spineX, size.height),
                    strokeWidth = strokeWidth
                )
                if (isEraUnlocked) {
                    drawCircle(
                        color = nodeColor.copy(alpha = 0.22f),
                        radius = 10.dp.toPx(),
                        center = Offset(spineX, nodeY)
                    )
                }
                drawCircle(
                    color = nodeColor,
                    radius = 5.5.dp.toPx(),
                    center = Offset(spineX, nodeY)
                )
            }
            .padding(start = 34.dp, bottom = 12.dp)
            .tactileSpringPress(interactionSource, pressedScale = 0.985f)
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                role = Role.Button,
                onClick = onClick
            )
            .testTag("timeline_card_${milestone.id}")
    ) {
        InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = milestone.yearLabel,
                        fontFamily = JetBrainsMonoFamily,
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.SemiBold,
                        color = accent.primary
                    )
                    Text(
                        text = milestone.region,
                        style = MaterialTheme.typography.labelSmall,
                        color = accent.secondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = milestone.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = milestone.summary,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Meanwhile: ${milestone.parallelContext}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.tertiary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

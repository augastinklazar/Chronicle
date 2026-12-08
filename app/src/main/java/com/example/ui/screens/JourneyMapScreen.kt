package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.OfflinePin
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.LoadedContentPack
import com.example.data.curriculum.WorldHistoryCatalog
import com.example.data.local.LessonProgressEntity
import com.example.data.local.ThesisDefenseEntity
import com.example.model.EraProgressState
import com.example.model.HistoryLesson
import com.example.model.LessonEnrichment
import com.example.ui.components.AbsoluteBasicsPrimerSheet
import com.example.ui.components.CircularArchivalStamp
import com.example.ui.components.EditorialSpecRuleRow
import com.example.ui.components.EraIllustrationBanner
import com.example.ui.components.ExhibitionTicketFooter
import com.example.ui.components.GradientProgressBar
import com.example.ui.components.HairlineCenterDotDivider
import com.example.ui.components.KineticCounterText
import com.example.ui.components.KineticHeadline
import com.example.ui.components.KnowledgeConstellationView
import com.example.ui.components.ManilaFolderTabItem
import com.example.ui.components.StackedManilaFolderTabs
import com.example.ui.components.TopographicContourCanvas
import com.example.ui.components.WaxSealBadge
import com.example.ui.components.tactileSpringPress
import com.example.ui.theme.CormorantDisplayFamily
import com.example.ui.theme.DeepExhibitionCharcoal
import com.example.ui.theme.EraAccentPalette
import com.example.ui.theme.ExhibitionMarigold
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.ui.theme.TerracottaClay
import com.example.ui.theme.WarmCreamInk
import com.example.ui.theme.eraAccentFor
import com.example.viewmodel.ChronicleUiState
import com.example.viewmodel.CloudSyncStatus

@Composable
fun JourneyMapScreen(
    uiState: ChronicleUiState,
    contentPack: LoadedContentPack,
    cloudStatus: CloudSyncStatus,
    onOpenLesson: (String) -> Unit,
    onOpenThesisDefense: (eraId: String, isPreview: Boolean) -> Unit,
    onLockedEraClicked: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    val isDark = LocalChronicleDarkMode.current
    var showConstellation by remember { mutableStateOf(false) }
    var selectedConstellationTheme by remember { mutableStateOf("All Threads") }
    var showBeginnerPrimer by remember { mutableStateOf(false) }

    val nextLesson = uiState.nextRecommendedLessonId?.let { WorldHistoryCatalog.findLesson(it) }
    val defaultEraId = nextLesson?.eraId ?: uiState.eras.firstOrNull()?.era?.id ?: "era_1"
    var selectedFolderEraId by rememberSaveable { mutableStateOf(defaultEraId) }
    var showAllErasStacked by rememberSaveable { mutableStateOf(false) }

    if (showBeginnerPrimer) {
        AbsoluteBasicsPrimerSheet(
            onDismiss = { showBeginnerPrimer = false },
            onStartFromBeginning = {
                onOpenLesson(WorldHistoryCatalog.allLessons.first().id)
            }
        )
    }

    val folderTabs = remember(uiState.eras, isDark) {
        uiState.eras.map { eraState ->
            val accent = eraAccentFor(eraState.era.id, isDark)
            ManilaFolderTabItem(
                id = eraState.era.id,
                label = "ERA ${eraState.era.romanNumeral}",
                badge = "${eraState.completedLessons}/${eraState.totalLessons}",
                stockColor = accent.folderStock
            )
        }
    }

    val activeEraState = uiState.eras.firstOrNull { it.era.id == selectedFolderEraId }
        ?: uiState.eras.firstOrNull()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .testTag("journey_map_list"),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Deep Exhibition Charcoal Masthead + Circular Ink Stamp (Wild Deer + bloom + Artmea)
            item(key = "masthead") {
                ExhibitionCharcoalMasthead(
                    streakDays = uiState.stats.currentStreakDays,
                    totalXp = uiState.stats.totalXp,
                    completedLessons = uiState.totalCompletedLessons,
                    totalLessons = uiState.totalLessonsCount,
                    cloudStatus = cloudStatus,
                    activeTierLabel = "${uiState.activeTier.title} · ${uiState.activeTier.identity}",
                    onOpenBeginnerGuide = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        showBeginnerPrimer = true
                    }
                )
            }

            // 2. Terracotta Contour Hero Exhibition Card + Marigold Barcode Ticket (ReVillage + Artmea)
            if (!showConstellation && nextLesson != null) {
                item(key = "continue_card") {
                    ExhibitionFeaturedHeroCard(
                        lesson = nextLesson,
                        enrichment = contentPack.enrichmentsByLessonId[nextLesson.id],
                        isFirstLaunch = uiState.totalCompletedLessons == 0,
                        lessonNumber = (WorldHistoryCatalog.allLessons.indexOfFirst { it.id == nextLesson.id } + 1)
                            .coerceAtLeast(1),
                        totalLessons = uiState.totalLessonsCount,
                        onOpenLesson = { onOpenLesson(nextLesson.id) }
                    )
                }
            }

            // 3. Mode Switcher (Folder Dossiers | Constellation | All Eras)
            item(key = "map_mode_switcher") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    FilterChip(
                        selected = !showConstellation && !showAllErasStacked,
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            showConstellation = false
                            showAllErasStacked = false
                        },
                        label = { Text("Era Folders") },
                        leadingIcon = { Icon(Icons.Default.Route, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.onBackground,
                            selectedLabelColor = MaterialTheme.colorScheme.background,
                            selectedLeadingIconColor = MaterialTheme.colorScheme.background
                        ),
                        modifier = Modifier.testTag("map_mode_path")
                    )
                    FilterChip(
                        selected = showConstellation,
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            showConstellation = true
                        },
                        label = { Text("Constellation") },
                        leadingIcon = { Icon(Icons.Default.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp)) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.onBackground,
                            selectedLabelColor = MaterialTheme.colorScheme.background,
                            selectedLeadingIconColor = MaterialTheme.colorScheme.background
                        ),
                        modifier = Modifier.testTag("map_mode_constellation")
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    if (!showConstellation) {
                        Text(
                            text = if (showAllErasStacked) "Folder View" else "All 5 Eras",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .clickable {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    showAllErasStacked = !showAllErasStacked
                                }
                                .padding(horizontal = 8.dp, vertical = 6.dp)
                                .testTag("toggle_all_eras_view")
                        )
                    }
                }
            }

            if (showConstellation) {
                item(key = "constellation_view") {
                    KnowledgeConstellationView(
                        selectedTheme = selectedConstellationTheme,
                        contentPack = contentPack,
                        progressMap = uiState.progressByLessonId,
                        causalLinks = uiState.causalLinks,
                        recommendedLessonId = uiState.nextRecommendedLessonId,
                        onSelectTheme = { selectedConstellationTheme = it },
                        onOpenLesson = onOpenLesson
                    )
                }
            } else if (!showAllErasStacked && activeEraState != null) {
                // Physical Stacked Manila Folder Dossier (bloom reference!)
                item(key = "stacked_era_folder_dossier") {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        StackedManilaFolderTabs(
                            tabs = folderTabs,
                            selectedId = activeEraState.era.id,
                            onSelect = { selectedFolderEraId = it },
                            testTagPrefix = "era_folder_tab"
                        )
                        AnimatedContent(
                            targetState = activeEraState,
                            transitionSpec = {
                                (fadeIn(tween(240)) + slideInVertically(
                                    animationSpec = spring(stiffness = Spring.StiffnessMediumLow)
                                ) { it / 16 }) togetherWith fadeOut(tween(150))
                            },
                            label = "era_folder_switch"
                        ) { eraState ->
                            EraDossierCard(
                                eraState = eraState,
                                contentPack = contentPack,
                                progressMap = uiState.progressByLessonId,
                                thesisDefense = uiState.thesisDefensesByEra[eraState.era.id],
                                recommendedLessonId = uiState.nextRecommendedLessonId,
                                attachedToFolderTabs = true,
                                onOpenLesson = onOpenLesson,
                                onOpenThesisDefense = onOpenThesisDefense,
                                onLockedEraClicked = onLockedEraClicked
                            )
                        }
                    }
                }
            } else {
                items(items = uiState.eras, key = { it.era.id }) { eraState ->
                    EraDossierCard(
                        eraState = eraState,
                        contentPack = contentPack,
                        progressMap = uiState.progressByLessonId,
                        thesisDefense = uiState.thesisDefensesByEra[eraState.era.id],
                        recommendedLessonId = uiState.nextRecommendedLessonId,
                        attachedToFolderTabs = false,
                        onOpenLesson = onOpenLesson,
                        onOpenThesisDefense = onOpenThesisDefense,
                        onLockedEraClicked = onLockedEraClicked
                    )
                }
            }

            item(key = "footer_colophon") {
                OpenScholarshipColophon(packVersion = uiState.contentPackVersion)
            }
        }
    }
}

@Composable
private fun ExhibitionCharcoalMasthead(
    streakDays: Int,
    totalXp: Int,
    completedLessons: Int,
    totalLessons: Int,
    cloudStatus: CloudSyncStatus,
    activeTierLabel: String,
    onOpenBeginnerGuide: () -> Unit
) {
    val mastheadBg = DeepExhibitionCharcoal
    val cream = WarmCreamInk
    val marigold = ExhibitionMarigold

    Surface(
        shape = RoundedCornerShape(22.dp),
        color = mastheadBg,
        border = BorderStroke(1.dp, cream.copy(alpha = 0.14f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Subtle topographic contour whisper along bottom edge
            TopographicContourCanvas(
                lineColor = marigold,
                ridgeCount = 4,
                alphaBase = 0.16f,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
                    .align(Alignment.BottomCenter)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 18.dp, vertical = 16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "EXHIBITION FOLIO · 70,000 YEARS",
                            style = MaterialTheme.typography.labelSmall,
                            color = marigold,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        KineticHeadline(
                            text = "Chronicle",
                            style = MaterialTheme.typography.displayLarge,
                            color = cream,
                            staggerDelayMs = 45L
                        )
                    }

                    CircularArchivalStamp(
                        topLabel = "CHR",
                        bottomLabel = "70K",
                        inkColor = cream,
                        accentColor = marigold,
                        size = 62.dp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))
                HairlineCenterDotDivider(
                    lineColor = cream.copy(alpha = 0.22f),
                    dotColor = marigold
                )
                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Warm Apricot/Marigold Streak Ribbon
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = marigold.copy(alpha = 0.18f),
                        border = BorderStroke(1.dp, marigold.copy(alpha = 0.45f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocalFireDepartment,
                                contentDescription = "Streak",
                                tint = marigold,
                                modifier = Modifier.size(14.dp)
                            )
                            KineticCounterText(
                                targetValue = streakDays,
                                suffix = "d",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                color = cream
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = cream.copy(alpha = 0.10f),
                        border = BorderStroke(1.dp, cream.copy(alpha = 0.22f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Stars,
                                contentDescription = "Scholar XP",
                                tint = marigold,
                                modifier = Modifier.size(14.dp)
                            )
                            KineticCounterText(
                                targetValue = totalXp,
                                suffix = " XP",
                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                color = cream
                            )
                        }
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = marigold,
                        modifier = Modifier
                            .clickable(role = Role.Button, onClick = onOpenBeginnerGuide)
                            .testTag("open_beginner_primer_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.HelpOutline,
                                contentDescription = "History in 60 seconds starter guide",
                                tint = DeepExhibitionCharcoal,
                                modifier = Modifier.size(14.dp)
                            )
                            Text(
                                text = "60s Guide",
                                style = MaterialTheme.typography.labelSmall,
                                color = DeepExhibitionCharcoal,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        val syncIcon = if (cloudStatus == CloudSyncStatus.SYNCED) Icons.Default.CloudDone else Icons.Default.OfflinePin
                        Icon(
                            imageVector = syncIcon,
                            contentDescription = null,
                            tint = marigold,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = activeTierLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = cream.copy(alpha = 0.78f)
                        )
                    }
                    Text(
                        text = "$completedLessons / $totalLessons SEALED",
                        style = MaterialTheme.typography.labelSmall,
                        color = cream.copy(alpha = 0.72f)
                    )
                }
            }
        }
    }
}

/**
 * ReVillage Terracotta Clay + Topographic Contour Hills + Artmea Marigold Exhibition Ticket CTA
 */
@Composable
private fun ExhibitionFeaturedHeroCard(
    lesson: HistoryLesson,
    enrichment: LessonEnrichment?,
    isFirstLaunch: Boolean,
    lessonNumber: Int,
    totalLessons: Int,
    onOpenLesson: () -> Unit
) {
    val claySurface = TerracottaClay
    val cream = WarmCreamInk
    val folioIndex = lessonNumber.toString().padStart(2, '0')

    Surface(
        shape = RoundedCornerShape(22.dp),
        color = claySurface,
        border = BorderStroke(1.dp, DeepExhibitionCharcoal.copy(alpha = 0.25f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("continue_story_card")
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Iconic ReVillage hand-drawn contour hills rising behind the card
            TopographicContourCanvas(
                lineColor = DeepExhibitionCharcoal,
                ridgeCount = 7,
                alphaBase = 0.28f,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(170.dp)
                    .align(Alignment.BottomCenter)
            )

            Column(modifier = Modifier.padding(18.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (isFirstLaunch) "CURATED ENTRY · START FROM ZERO" else "FEATURED EXHIBITION · UP NEXT",
                            style = MaterialTheme.typography.labelSmall,
                            color = cream.copy(alpha = 0.85f),
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        KineticHeadline(
                            text = lesson.title,
                            style = MaterialTheme.typography.headlineMedium,
                            color = cream,
                            staggerDelayMs = 34L
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = folioIndex,
                        fontFamily = CormorantDisplayFamily,
                        fontSize = 44.sp,
                        lineHeight = 42.sp,
                        color = cream.copy(alpha = 0.90f)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = lesson.hookQuestion,
                    style = MaterialTheme.typography.bodyMedium,
                    color = cream.copy(alpha = 0.92f)
                )

                if (enrichment != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "${lesson.region.uppercase()}  ·  ${lesson.readMinutes} MIN STORY  ·  90S AUDIO",
                        style = MaterialTheme.typography.labelSmall,
                        color = cream.copy(alpha = 0.78f),
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                ExhibitionTicketFooter(
                    catalogCode = "FOLIO $folioIndex / $totalLessons · ${lesson.region}",
                    dateStamp = lesson.dateLabel,
                    ctaText = if (isFirstLaunch) "Begin First Story" else "Continue Story",
                    ticketColor = ExhibitionMarigold,
                    inkColor = DeepExhibitionCharcoal,
                    onClick = onOpenLesson,
                    modifier = Modifier.testTag("open_next_story_button")
                )
            }
        }
    }
}

@Composable
private fun EraDossierCard(
    eraState: EraProgressState,
    contentPack: LoadedContentPack,
    progressMap: Map<String, LessonProgressEntity>,
    thesisDefense: ThesisDefenseEntity?,
    recommendedLessonId: String?,
    attachedToFolderTabs: Boolean,
    onOpenLesson: (String) -> Unit,
    onOpenThesisDefense: (eraId: String, isPreview: Boolean) -> Unit,
    onLockedEraClicked: (String) -> Unit
) {
    val era = eraState.era
    val accent = eraAccentFor(era.id, LocalChronicleDarkMode.current)
    val progressFraction = if (eraState.totalLessons > 0) {
        eraState.completedLessons.toFloat() / eraState.totalLessons.toFloat()
    } else 0f

    val cardShape = if (attachedToFolderTabs) {
        RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp, bottomStart = 20.dp, bottomEnd = 20.dp)
    } else {
        RoundedCornerShape(20.dp)
    }

    Surface(
        shape = cardShape,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("era_card_${era.id}")
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            EraIllustrationBanner(
                era = era,
                isUnlocked = true,
                isMastered = eraState.isMastered
            )

            Column(modifier = Modifier.padding(18.dp)) {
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

                Spacer(modifier = Modifier.height(12.dp))
                HairlineCenterDotDivider(
                    lineColor = MaterialTheme.colorScheme.outline,
                    dotColor = accent.primary
                )
                Spacer(modifier = Modifier.height(12.dp))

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
                    gradientColors = if (eraState.isMastered) {
                        listOf(MaterialTheme.colorScheme.tertiary, ExhibitionMarigold)
                    } else {
                        listOf(accent.gradientStart, accent.gradientEnd)
                    },
                    height = 6.dp
                )

                if (!eraState.isUnlocked) {
                    Spacer(modifier = Modifier.height(12.dp))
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

                Spacer(modifier = Modifier.height(16.dp))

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

                Spacer(modifier = Modifier.height(16.dp))

                // Tier 5 Socratic Thesis Defense
                if (contentPack.thesisByEraId.containsKey(era.id)) {
                    if (eraState.isMastered) {
                        ExhibitionTicketFooter(
                            catalogCode = "TIER 5 CAPSTONE · ERA ${era.romanNumeral}",
                            dateStamp = if (thesisDefense != null) "BEST ${thesisDefense.bestRigorScore}/100" else "UNSEALED",
                            ctaText = "Socratic Thesis Defense",
                            ticketColor = ExhibitionMarigold,
                            inkColor = DeepExhibitionCharcoal,
                            onClick = { onOpenThesisDefense(era.id, false) },
                            modifier = Modifier.testTag("thesis_capstone_${era.id}")
                        )
                    } else {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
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
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Lock,
                                        contentDescription = "Thesis defense locked",
                                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "TIER 5 SOCRATIC THESIS DEFENSE · LOCKED",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = "Complete all ${eraState.totalLessons} chapters in Era ${era.romanNumeral} (${eraState.completedLessons}/${eraState.totalLessons} done) to unlock graded Thesis Defense & Synthesis XP.",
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
    }
}

@Composable
private fun ExhibitionChapterNodeRow(
    chapterNumber: Int,
    lesson: HistoryLesson,
    enrichment: LessonEnrichment?,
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
        isRecommended -> ExhibitionMarigold
        isUnlocked -> MaterialTheme.colorScheme.surface
        else -> MaterialTheme.colorScheme.surfaceVariant
    }
    val sealFg = when {
        isCompleted -> MaterialTheme.colorScheme.onTertiary
        isRecommended -> DeepExhibitionCharcoal
        isUnlocked -> MaterialTheme.colorScheme.onSurface
        else -> MaterialTheme.colorScheme.onSurfaceVariant
    }
    val sealRing = when {
        isCompleted -> MaterialTheme.colorScheme.tertiary
        isRecommended -> eraAccent.primary
        isUnlocked -> eraAccent.primary.copy(alpha = 0.48f)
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
        shape = RoundedCornerShape(14.dp),
        color = when {
            isRecommended -> eraAccent.folderStock.copy(alpha = 0.78f)
            isCompleted -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.30f)
            else -> MaterialTheme.colorScheme.background.copy(alpha = 0.62f)
        },
        border = BorderStroke(
            width = if (isRecommended) 1.6.dp else 1.dp,
            color = when {
                isRecommended -> eraAccent.primary
                isCompleted -> MaterialTheme.colorScheme.tertiary.copy(alpha = 0.45f)
                else -> MaterialTheme.colorScheme.outline
            }
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 13.dp, vertical = 13.dp),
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
                        fontSize = 18.sp,
                        color = eraAccent.primary
                    )
                    Text(
                        text = "${lesson.region.uppercase()} · $labBadge",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                if (isRecommended || isOpenEntry) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Surface(
                        shape = RoundedCornerShape(5.dp),
                        color = if (isRecommended) ExhibitionMarigold else eraAccent.container
                    ) {
                        Text(
                            text = if (isRecommended) "RECOMMENDED PATH" else "OPEN ENTRY · TIER 1",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (isRecommended) DeepExhibitionCharcoal else eraAccent.onContainer,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                        )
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

@Composable
private fun CartographicPathConnector(
    fromRightToLeft: Boolean,
    isCompletedTrail: Boolean,
    accent: EraAccentPalette
) {
    val tertiary = MaterialTheme.colorScheme.tertiary
    val outline = MaterialTheme.colorScheme.outline
    Canvas(modifier = Modifier.fillMaxWidth().height(22.dp)) {
        val startX = if (fromRightToLeft) size.width * 0.84f else size.width * 0.16f
        val endX = if (fromRightToLeft) size.width * 0.16f else size.width * 0.84f
        val path = Path().apply {
            moveTo(startX, 0f)
            cubicTo(startX, size.height * 0.55f, endX, size.height * 0.45f, endX, size.height)
        }
        if (isCompletedTrail) {
            drawPath(
                path = path,
                brush = Brush.linearGradient(listOf(tertiary, ExhibitionMarigold)),
                style = Stroke(width = 2.8.dp.toPx())
            )
            drawCircle(color = ExhibitionMarigold, radius = 3.5.dp.toPx(), center = Offset(size.width * 0.5f, size.height * 0.5f))
        } else {
            drawPath(
                path = path,
                color = outline,
                style = Stroke(
                    width = 1.6.dp.toPx(),
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(9f, 7f), 0f)
                )
            )
            drawCircle(color = accent.primary.copy(alpha = 0.5f), radius = 2.5.dp.toPx(), center = Offset(size.width * 0.5f, size.height * 0.5f))
        }
    }
}

@Composable
private fun OpenScholarshipColophon(packVersion: String) {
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
            text = "24 curated chapters across 70,000 years, Pro Labs, 90s audio briefings, and FSRS-4.5 retention.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

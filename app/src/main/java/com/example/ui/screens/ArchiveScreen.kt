package com.example.ui.screens

import android.app.Activity
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.LocalIndication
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.CloudSync
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import com.example.data.cloud.signInWithGoogleInteractive
import com.example.data.cloud.signOutGoogle
import com.example.data.curriculum.CourseRegistry
import com.example.data.curriculum.GlossaryEntry
import com.example.data.curriculum.HistoricalGlossary
import com.example.data.curriculum.LoadedContentPack
import com.example.data.local.CausalLinkEntity
import com.example.data.local.FsrsRating
import com.example.model.LessonEnrichment
import com.example.model.ThemePolarity
import com.example.ui.components.ChronicleHaptics
import com.example.ui.components.CircularArchivalStamp
import com.example.ui.components.GoogleFourColorDots
import com.example.ui.components.GradientActionButton
import com.example.ui.components.GradientProgressBar
import com.example.ui.components.InkHairlineCard
import com.example.ui.components.KineticCounterText
import com.example.ui.components.KineticHeadline
import com.example.ui.components.ManilaFolderTabItem
import com.example.ui.components.MasteryPentagonRadarCard
import com.example.ui.components.StackedManilaFolderTabs
import com.example.ui.components.TopographicContourCanvas
import com.example.ui.components.premiumGradientTemplate
import com.example.ui.components.staggeredMotionReveal
import com.example.ui.components.tactileSpringPress
import com.example.ui.theme.ChronicleMotion
import com.example.ui.theme.FolderStockApricot
import com.example.ui.theme.FolderStockApricotDark
import com.example.ui.theme.FolderStockManila
import com.example.ui.theme.FolderStockManilaDark
import com.example.ui.theme.FolderStockRose
import com.example.ui.theme.FolderStockRoseDark
import com.example.ui.theme.FolderStockSage
import com.example.ui.theme.FolderStockSageDark
import com.example.ui.theme.GoogleAmberDark
import com.example.ui.theme.GoogleAmberDarkContainer
import com.example.ui.theme.GoogleBlueDark
import com.example.ui.theme.GoogleBlueDarkContainer
import com.example.ui.theme.GoogleCoralDark
import com.example.ui.theme.GoogleCoralDarkContainer
import com.example.ui.theme.GoogleGreenDark
import com.example.ui.theme.GoogleGreenDarkContainer
import com.example.ui.theme.GoogleSkyDark
import com.example.ui.theme.GradientTemplateStyle
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalAtmosphereChoice
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.ui.theme.LocalReducedMotion
import com.example.ui.theme.OnGoogleAmberDarkContainer
import com.example.ui.theme.OnGoogleBlueDarkContainer
import com.example.ui.theme.OnGoogleCoralDarkContainer
import com.example.ui.theme.OnGoogleGreenDarkContainer
import com.example.ui.theme.eraAccentFor
import com.example.ui.theme.pagePaletteFor
import com.example.viewmodel.ChronicleUiState
import com.example.viewmodel.CloudAccountUiState
import com.example.viewmodel.CloudSyncStatus
import com.example.viewmodel.CodexReviewItem
import java.util.Locale

private enum class CodexTab(val label: String) {
    REVIEW_QUEUE("Review Queue"),
    CAUSAL_WEB("Causal Web"),
    NOTEBOOK("Scholar Notebook"),
    GLOSSARY("Glossary")
}

private enum class FsrsQueueFilter(val label: String) {
    ALL("All"),
    DUE_NOW("Due Now"),
    FADING("Fading < 80%"),
    STRONG("Strong >= 85%")
}

private enum class GlossaryDisciplineFilter(val label: String) {
    ALL("All"),
    WORLD_HISTORY("World History"),
    INDIAN_HISTORY("Indian History"),
    POLITY("Polity"),
    PHILOSOPHY("Philosophy")
}

private fun matchesGlossaryDiscipline(
    entry: GlossaryEntry,
    filter: GlossaryDisciplineFilter
): Boolean {
    if (filter == GlossaryDisciplineFilter.ALL) return true
    val haystack = "${entry.eraAnchor} ${entry.term} ${entry.plainDefinition}".lowercase(Locale.US)
    val isIndian = listOf(
        "india", "maurya", "gupta", "mughal", "chola", "harappa", "indus",
        "vedic", "delhi", "maratha", "sultanate", "bengal", "ashoka",
        "satavahana", "vijayanagara", "sangam", "gandhi", "raj"
    ).any { haystack.contains(it) }
    val isPolity = listOf(
        "constitution", "article ", "amendment", "parliament", "federal",
        "electoral", "judicial", "democracy", "sovereign", "treaty",
        "imf", "governance", "legislat", "statute", "cabinet",
        "republic", "rights", "policy", "diplomacy", "court"
    ).any { haystack.contains(it) }
    val isPhilosophy = listOf(
        "epistem", "logic", "ethic", "moral", "metaphys", "ontolog",
        "phenomenolog", "buddh", "advaita", "vedanta", "śaṅkara", "sankara",
        "confuc", "dao", "tao", "stoic", "kant", "aristotle", "plato",
        "hume", "heidegger", "dōgen", "dogen", "zhu xi", "nyāya", "nyaya",
        "ubuntu", "philosoph", "qualia", "utilitar", "virtue", "gītā",
        "gita", "syllog", "deontol", "existential", "mind"
    ).any { haystack.contains(it) }

    return when (filter) {
        GlossaryDisciplineFilter.ALL -> true
        GlossaryDisciplineFilter.INDIAN_HISTORY -> isIndian
        GlossaryDisciplineFilter.POLITY -> isPolity
        GlossaryDisciplineFilter.PHILOSOPHY -> isPhilosophy
        GlossaryDisciplineFilter.WORLD_HISTORY -> !isPolity && !isPhilosophy
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArchiveScreen(
    uiState: ChronicleUiState,
    contentPack: LoadedContentPack,
    cloudState: CloudAccountUiState,
    onReviewCodex: (conceptId: String, rating: FsrsRating) -> Unit,
    onDeleteAnnotation: (String) -> Unit,
    onSetThemePolarity: (ThemePolarity) -> Unit = {},
    onRemoveBookmark: (String) -> Unit,
    onManualSync: () -> Unit,
    onAuthError: (String) -> Unit,
    modifier: Modifier = Modifier,
    enrichmentLookup: (String) -> LessonEnrichment? = { contentPack.enrichmentsByLessonId[it] }
) {
    @Suppress("UNUSED_VARIABLE")
    val polarityCallback = onSetThemePolarity
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    val reducedMotion = LocalReducedMotion.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    var isAuthLoading by remember { mutableStateOf(false) }

    var activeTab by remember { mutableStateOf(CodexTab.REVIEW_QUEUE) }
    var selectedFsrsFilter by remember { mutableStateOf(FsrsQueueFilter.ALL) }
    var glossaryQuery by remember { mutableStateOf("") }
    var selectedDisciplineFilter by remember { mutableStateOf(GlossaryDisciplineFilter.ALL) }
    val expandedGlossaryTerms = remember { mutableStateMapOf<String, Boolean>() }
    var inspectedCausalLink by remember { mutableStateOf<CausalLinkEntity?>(null) }

    // Daily 2-Minute FSRS Chronicle Briefing modal state
    var briefingActive by remember { mutableStateOf(false) }
    var briefingQueue by remember { mutableStateOf<List<CodexReviewItem>>(emptyList()) }
    var briefingIndex by remember { mutableStateOf(0) }
    var showBriefingAnswer by remember { mutableStateOf(false) }

    val isDark = LocalChronicleDarkMode.current
    val atmosphere = LocalAtmosphereChoice.current
    val codexPalette = remember(isDark) { pagePaletteFor("codex", isDark) }
    val causalLinksByEra = remember(uiState.causalLinks) {
        uiState.causalLinks.groupBy { it.eraId }
    }
    val filteredCodexItems = remember(uiState.codexItems, selectedFsrsFilter) {
        when (selectedFsrsFilter) {
            FsrsQueueFilter.ALL -> uiState.codexItems
            FsrsQueueFilter.DUE_NOW -> uiState.codexItems.filter { it.isDue }
            FsrsQueueFilter.FADING -> uiState.codexItems.filter { it.retrievabilityPercent < 80 }
            FsrsQueueFilter.STRONG -> uiState.codexItems.filter { it.retrievabilityPercent >= 85 }
        }
    }
    val filteredGlossary = remember(glossaryQuery, selectedDisciplineFilter) {
        val q = glossaryQuery.trim().lowercase(Locale.US)
        HistoricalGlossary.entries.filter { entry ->
            matchesGlossaryDiscipline(entry, selectedDisciplineFilter) && (
                q.isEmpty() ||
                    entry.term.lowercase(Locale.US).contains(q) ||
                    entry.aliases.any { it.lowercase(Locale.US).contains(q) } ||
                    entry.plainDefinition.lowercase(Locale.US).contains(q) ||
                    entry.eraAnchor.lowercase(Locale.US).contains(q)
                )
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .premiumGradientTemplate(
                style = atmosphere.resolve(GradientTemplateStyle.GOOGLE_PRISM),
                intensity = 0.40f,
                scrimOverlay = false,
                animate = !reducedMotion
            ),
        contentAlignment = Alignment.TopCenter
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .testTag("archive_screen_list"),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item(key = "archive_header") {
                InkHairlineCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .staggeredMotionReveal(index = 0, key = "codex_hero"),
                    containerColor = MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.78f),
                    accentColor = codexPalette.primary,
                    cornerRadius = 28.dp,
                    gradientOverlay = Brush.linearGradient(
                        colors = listOf(
                            codexPalette.midColor.copy(alpha = 0.24f),
                            codexPalette.primary.copy(alpha = 0.14f),
                            codexPalette.luminousColor.copy(alpha = 0.10f)
                        )
                    )
                ) {
                    Box(modifier = Modifier.fillMaxWidth()) {
                        TopographicContourCanvas(
                            lineColor = codexPalette.midColor,
                            ridgeCount = 5,
                            alphaBase = 0.18f,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(136.dp)
                                .align(Alignment.BottomCenter)
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 20.dp, vertical = 20.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    GoogleFourColorDots(dotSize = 5.dp)
                                    Text(
                                        text = "FSRS-4.5 PERSONAL CODEX",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = codexPalette.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                KineticHeadline(
                                    text = "Personal Codex",
                                    style = MaterialTheme.typography.displayMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    staggerDelayMs = 40L
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "${uiState.activeTier.title} · Spaced memory, causal threads & glossary",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            CircularArchivalStamp(
                                topLabel = "FSRS",
                                bottomLabel = "4.5",
                                inkColor = MaterialTheme.colorScheme.onSurface,
                                accentColor = codexPalette.primary,
                                size = 62.dp
                            )
                        }
                    }
                }
            }

            // 5-Axis Mastery Radar Card
            item(key = "mastery_radar") {
                MasteryPentagonRadarCard(
                    telemetry = uiState.masteryTelemetry,
                    activeTier = uiState.activeTier
                )
            }

            // Stats Strip
            item(key = "stats_row") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    StatTile(
                        icon = Icons.Default.Stars,
                        numericValue = uiState.stats.totalXp,
                        label = "Scholar XP",
                        modifier = Modifier.weight(1f)
                    )
                    StatTile(
                        icon = Icons.Default.LocalFireDepartment,
                        numericValue = uiState.stats.currentStreakDays,
                        suffix = "d",
                        label = "Streak · Best ${uiState.stats.longestStreakDays}d",
                        modifier = Modifier.weight(1f)
                    )
                    StatTile(
                        icon = Icons.Default.School,
                        numericValue = uiState.totalCompletedLessons,
                        suffix = "/${uiState.totalLessonsCount}",
                        label = "Stories Sealed",
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // 4-Tab Codex Switcher: Review | Causal Web | Notebook | Glossary
            item(key = "codex_tab_bar") {
                val codexFolderTabs = remember(
                    uiState.codexItems.size,
                    uiState.causalLinks.size,
                    uiState.sourceAnnotations.size,
                    isDark
                ) {
                    listOf(
                        ManilaFolderTabItem(
                            id = CodexTab.REVIEW_QUEUE.name.lowercase(),
                            label = "Review",
                            badge = "${uiState.codexItems.size}",
                            stockColor = if (isDark) FolderStockApricotDark else FolderStockApricot,
                            gradientColors = eraAccentFor("era_3", isDark).gradientColors
                        ),
                        ManilaFolderTabItem(
                            id = CodexTab.CAUSAL_WEB.name.lowercase(),
                            label = "Causal",
                            badge = "${uiState.causalLinks.size}",
                            stockColor = if (isDark) FolderStockSageDark else FolderStockSage,
                            gradientColors = eraAccentFor("era_2", isDark).gradientColors
                        ),
                        ManilaFolderTabItem(
                            id = CodexTab.NOTEBOOK.name.lowercase(),
                            label = "Notes",
                            badge = "${uiState.sourceAnnotations.size}",
                            stockColor = if (isDark) FolderStockRoseDark else FolderStockRose,
                            gradientColors = codexPalette.colors
                        ),
                        ManilaFolderTabItem(
                            id = CodexTab.GLOSSARY.name.lowercase(),
                            label = "Glossary",
                            badge = "${HistoricalGlossary.entries.size}",
                            stockColor = if (isDark) FolderStockManilaDark else FolderStockManila,
                            gradientColors = eraAccentFor("era_1", isDark).gradientColors
                        )
                    )
                }
                StackedManilaFolderTabs(
                    tabs = codexFolderTabs,
                    selectedId = activeTab.name.lowercase(),
                    onSelect = { selectedId ->
                        activeTab = CodexTab.entries.firstOrNull {
                            it.name.lowercase() == selectedId
                        } ?: CodexTab.REVIEW_QUEUE
                    },
                    testTagPrefix = "codex_tab"
                )
            }

            // Directional AnimatedContent stage for active tab header, controls, and empty states
            item(key = "codex_tab_stage") {
                AnimatedContent(
                    targetState = activeTab,
                    transitionSpec = {
                        if (reducedMotion) {
                            fadeIn(ChronicleMotion.effectFast()) togetherWith
                                fadeOut(ChronicleMotion.effectFast())
                        } else {
                            val dir = if (targetState.ordinal >= initialState.ordinal) 1 else -1
                            (slideInHorizontally(ChronicleMotion.effectFast()) { width -> dir * (width / 25) } +
                                fadeIn(ChronicleMotion.effectFast())) togetherWith
                                (slideOutHorizontally(ChronicleMotion.effectFast()) { width -> -dir * (width / 25) } +
                                    fadeOut(ChronicleMotion.effectFast()))
                        }
                    },
                    label = "codex_tab_stage_transition"
                ) { tab ->
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        when (tab) {
                            CodexTab.REVIEW_QUEUE -> {
                                val reviewable = uiState.codexItems.sortedBy { it.retrievabilityPercent }
                                InkHairlineCard(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("fsrs_briefing_card"),
                                    containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                                    borderColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                                ) {
                                    Column(modifier = Modifier.padding(16.dp)) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            Icon(
                                                Icons.Default.Psychology,
                                                contentDescription = null,
                                                tint = MaterialTheme.colorScheme.primary,
                                                modifier = Modifier.size(20.dp)
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = "DAILY 2-MINUTE CHRONICLE BRIEFING · FSRS-4.5",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.primary,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                        Spacer(modifier = Modifier.height(6.dp))
                                        if (reviewable.isEmpty()) {
                                            Text(
                                                text = "Complete your first story on the Journey Map to seed your Personal Codex. FSRS-4.5 will track memory stability and resurface fading concepts.",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        } else {
                                            Text(
                                                text = "${uiState.dueCodexCount} of ${reviewable.size} unlocked concepts ready for active recall reinforcement.",
                                                style = MaterialTheme.typography.bodyMedium,
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                            Spacer(modifier = Modifier.height(12.dp))
                                            GradientActionButton(
                                                text = "Start 2-Minute FSRS Briefing (${reviewable.take(5).size})",
                                                gradientStart = codexPalette.colors.firstOrNull() ?: MaterialTheme.colorScheme.primary,
                                                gradientEnd = codexPalette.colors.lastOrNull() ?: MaterialTheme.colorScheme.secondary,
                                                gradientColors = codexPalette.colors,
                                                leadingIcon = Icons.Default.Psychology,
                                                onClick = {
                                                    briefingQueue = reviewable.take(5)
                                                    briefingIndex = 0
                                                    showBriefingAnswer = false
                                                    briefingActive = true
                                                },
                                                modifier = Modifier.testTag("launch_fsrs_briefing_button")
                                            )
                                        }
                                    }
                                }

                                if (uiState.codexItems.isNotEmpty()) {
                                    LazyRow(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        items(FsrsQueueFilter.entries, key = { it.name }) { filter ->
                                            val selected = selectedFsrsFilter == filter
                                            FilterChip(
                                                selected = selected,
                                                onClick = {
                                                    ChronicleHaptics.tick(haptic)
                                                    selectedFsrsFilter = filter
                                                },
                                                label = {
                                                    Text(
                                                        text = filter.label,
                                                        style = MaterialTheme.typography.labelMedium
                                                    )
                                                },
                                                colors = FilterChipDefaults.filterChipColors(
                                                    selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                                    selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                                ),
                                                modifier = Modifier.testTag("fsrs_filter_${filter.name.lowercase()}")
                                            )
                                        }
                                    }
                                    Text(
                                        text = "CODEX MEMORY STABILITY (${filteredCodexItems.size}/${uiState.codexItems.size})",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                }
                            }

                            CodexTab.CAUSAL_WEB -> {
                                Text(
                                    text = "UNLOCKED CAUSAL WEB (${uiState.causalLinks.size} DIRECTED EDGES)",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                if (uiState.causalLinks.isEmpty()) {
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .testTag("causal_web_empty_state")
                                    ) {
                                        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Default.Link, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                            Spacer(modifier = Modifier.width(10.dp))
                                            Text(
                                                text = "Complete stories and Causal Domino labs to map directed Cause -> Effect chains across world history here.",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }

                            CodexTab.NOTEBOOK -> {
                                Text(
                                    text = "FORENSIC SCHOLAR NOTEBOOK (${uiState.sourceAnnotations.size})",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                if (uiState.sourceAnnotations.isEmpty()) {
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                            Icon(Icons.Default.EditNote, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                            Spacer(modifier = Modifier.width(10.dp))
                                            Text(
                                                text = "Corroborated Forensic Lab tags and your own story annotations automatically appear in this scholarly notebook.",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }

                            CodexTab.GLOSSARY -> {
                                OutlinedTextField(
                                    value = glossaryQuery,
                                    onValueChange = { glossaryQuery = it },
                                    singleLine = true,
                                    placeholder = {
                                        Text(
                                            text = "Search 400+ terms across History, Polity & Philosophy...",
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    leadingIcon = {
                                        Icon(
                                            imageVector = Icons.Default.Search,
                                            contentDescription = "Search glossary"
                                        )
                                    },
                                    trailingIcon = if (glossaryQuery.isNotEmpty()) {
                                        {
                                            IconButton(onClick = { glossaryQuery = "" }) {
                                                Icon(
                                                    imageVector = Icons.Default.Close,
                                                    contentDescription = "Clear search"
                                                )
                                            }
                                        }
                                    } else {
                                        null
                                    },
                                    shape = RoundedCornerShape(16.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedContainerColor = MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.85f),
                                        unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainer.copy(alpha = 0.65f)
                                    ),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("codex_glossary_search")
                                )

                                LazyRow(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    items(GlossaryDisciplineFilter.entries, key = { it.name }) { filter ->
                                        val selected = selectedDisciplineFilter == filter
                                        FilterChip(
                                            selected = selected,
                                            onClick = {
                                                ChronicleHaptics.tick(haptic)
                                                selectedDisciplineFilter = filter
                                            },
                                            label = {
                                                Text(
                                                    text = filter.label,
                                                    style = MaterialTheme.typography.labelMedium
                                                )
                                            },
                                            colors = FilterChipDefaults.filterChipColors(
                                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                                            ),
                                            modifier = Modifier.testTag("glossary_filter_${filter.name.lowercase()}")
                                        )
                                    }
                                }

                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "HISTORICAL & CONCEPTUAL GLOSSARY (${filteredGlossary.size})",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = MaterialTheme.colorScheme.secondary
                                    )
                                    Text(
                                        text = "Tap any entry for context",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }

            when (activeTab) {
                CodexTab.REVIEW_QUEUE -> {
                    if (uiState.codexItems.isNotEmpty() && filteredCodexItems.isEmpty()) {
                        item(key = "codex_filter_empty") {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.40f),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "No Codex concepts currently match “${selectedFsrsFilter.label}”.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    modifier = Modifier.padding(14.dp)
                                )
                            }
                        }
                    } else {
                        items(filteredCodexItems, key = { it.entity.conceptId }) { item ->
                            val barGradient = when {
                                item.retrievabilityPercent >= 85 -> listOf(GoogleGreenDark, GoogleSkyDark)
                                item.retrievabilityPercent >= 80 -> listOf(GoogleBlueDark, GoogleSkyDark)
                                else -> listOf(GoogleCoralDark, GoogleAmberDark)
                            }
                            val pillColor = when {
                                item.retrievabilityPercent >= 85 -> GoogleGreenDark
                                item.retrievabilityPercent >= 80 -> GoogleBlueDark
                                else -> GoogleAmberDark
                            }
                            val cardInteraction = remember(item.entity.conceptId) { MutableInteractionSource() }
                            InkHairlineCard(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .tactileSpringPress(
                                        interactionSource = cardInteraction,
                                        pressedScale = ChronicleMotion.PRESS_SCALE_CARD
                                    )
                                    .clickable(
                                        interactionSource = cardInteraction,
                                        indication = LocalIndication.current,
                                        role = Role.Button
                                    ) {
                                        ChronicleHaptics.tick(haptic)
                                        briefingQueue = listOf(item)
                                        briefingIndex = 0
                                        showBriefingAnswer = false
                                        briefingActive = true
                                    }
                                    .testTag("codex_concept_card_${item.entity.conceptId}")
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = item.entity.title,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = pillColor.copy(alpha = 0.14f),
                                            border = BorderStroke(1.dp, pillColor.copy(alpha = 0.30f))
                                        ) {
                                            Text(
                                                text = "${item.retrievabilityPercent}% · ${String.format(Locale.US, "%.1fd", item.entity.stability)} · ${item.entity.reps}r",
                                                style = MaterialTheme.typography.labelSmall,
                                                fontFamily = JetBrainsMonoFamily,
                                                color = pillColor,
                                                fontWeight = FontWeight.SemiBold,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(8.dp))
                                    GradientProgressBar(
                                        progress = item.retrievabilityPercent / 100f,
                                        gradientColors = barGradient,
                                        height = 5.dp
                                    )
                                    Spacer(modifier = Modifier.height(8.dp))
                                    Text(
                                        text = item.entity.summary,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = "Tap to launch focused 1-card FSRS review",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }
                }

                CodexTab.CAUSAL_WEB -> {
                    if (uiState.causalLinks.isNotEmpty()) {
                        CourseRegistry.allCatalogs.flatMap { it.eras }.forEach { era ->
                            val eraLinks = causalLinksByEra[era.id].orEmpty()
                            if (eraLinks.isNotEmpty()) {
                                val accent = eraAccentFor(era.id, isDark)
                                item(key = "causal_era_hdr_${era.id}") {
                                    Text(
                                        text = "ERA ${era.romanNumeral} · ${era.title.uppercase()} (${eraLinks.size})",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = accent.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                items(eraLinks, key = { it.linkId }) { link ->
                                    val linkInteraction = remember(link.linkId) { MutableInteractionSource() }
                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .tactileSpringPress(
                                                interactionSource = linkInteraction,
                                                pressedScale = ChronicleMotion.PRESS_SCALE_CARD
                                            )
                                            .clickable(
                                                interactionSource = linkInteraction,
                                                indication = LocalIndication.current,
                                                role = Role.Button
                                            ) {
                                                ChronicleHaptics.tick(haptic)
                                                inspectedCausalLink = link
                                            }
                                            .testTag("causal_link_card_${link.linkId}"),
                                        shape = RoundedCornerShape(14.dp),
                                        color = MaterialTheme.colorScheme.surface,
                                        border = BorderStroke(1.dp, accent.primary.copy(alpha = 0.4f))
                                    ) {
                                        Column(modifier = Modifier.padding(14.dp)) {
                                            Surface(
                                                shape = RoundedCornerShape(6.dp),
                                                color = accent.container
                                            ) {
                                                Text(
                                                    text = link.roleLabel.uppercase(),
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = accent.primary,
                                                    fontWeight = FontWeight.SemiBold,
                                                    modifier = Modifier.padding(horizontal = 7.dp, vertical = 2.dp)
                                                )
                                            }
                                            Spacer(modifier = Modifier.height(8.dp))
                                            Row(
                                                modifier = Modifier.fillMaxWidth(),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                                            ) {
                                                Text(
                                                    text = link.fromTitle,
                                                    style = MaterialTheme.typography.titleSmall,
                                                    color = MaterialTheme.colorScheme.onSurface,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                Icon(
                                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                                    contentDescription = "causes",
                                                    tint = accent.primary,
                                                    modifier = Modifier.size(16.dp)
                                                )
                                                Text(
                                                    text = link.toTitle,
                                                    style = MaterialTheme.typography.titleSmall,
                                                    color = accent.primary,
                                                    modifier = Modifier.weight(1f)
                                                )
                                            }
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(
                                                text = "Tap to inspect causal mechanism & linked Codex concept",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                CodexTab.NOTEBOOK -> {
                    if (uiState.sourceAnnotations.isNotEmpty()) {
                        items(uiState.sourceAnnotations, key = { it.annotationId }) { ann ->
                            InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Surface(
                                            shape = RoundedCornerShape(6.dp),
                                            color = MaterialTheme.colorScheme.secondaryContainer
                                        ) {
                                            Text(
                                                text = ann.tagType.uppercase(),
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                        IconButton(
                                            onClick = { onDeleteAnnotation(ann.annotationId) },
                                            modifier = Modifier.size(48.dp)
                                        ) {
                                            Icon(Icons.Default.DeleteOutline, contentDescription = "Delete note", tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                    }
                                    Text(
                                        text = "“${ann.excerpt}”",
                                        style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = ann.note,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "${ann.lessonTitle} · ${ann.sourceTitle}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                            }
                        }
                    }

                    if (uiState.bookmarks.isNotEmpty()) {
                        item(key = "bookmarks_header") {
                            Text(
                                text = "SAVED PRIMARY SOURCES (${uiState.bookmarks.size})",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        items(uiState.bookmarks, key = { it.sourceCardId }) { bookmark ->
                            InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text("${bookmark.lessonTitle} · ${bookmark.dateStamp}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                        IconButton(onClick = { onRemoveBookmark(bookmark.sourceCardId) }, modifier = Modifier.size(48.dp)) {
                                            Icon(Icons.Default.DeleteOutline, contentDescription = "Remove saved source", tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                    }
                                    Text("\"${bookmark.quote}\"", style = MaterialTheme.typography.bodyMedium, fontStyle = FontStyle.Italic)
                                    Text("— ${bookmark.attribution}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }

                CodexTab.GLOSSARY -> {
                    if (filteredGlossary.isEmpty()) {
                        item(key = "glossary_empty") {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.onSurfaceVariant)
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = "No glossary entries matched “$glossaryQuery”. Try clearing filters or searching another era or concept.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    } else {
                        items(filteredGlossary, key = { "gloss_${it.term}" }) { entry ->
                            val isExpanded = expandedGlossaryTerms[entry.term] == true
                            GlossaryIndexCard(
                                entry = entry,
                                expanded = isExpanded,
                                reducedMotion = reducedMotion,
                                onToggleExpand = {
                                    ChronicleHaptics.tick(haptic)
                                    expandedGlossaryTerms[entry.term] = !isExpanded
                                }
                            )
                        }
                    }
                }
            }

            // Optional Google Sign-In & Cloud Sync Card
            item(key = "cloud_sync_card") {
                CloudSyncCardSection(
                    cloudState = cloudState,
                    isAuthLoading = isAuthLoading,
                    onSignInClick = {
                        val activity = context as? Activity
                        if (activity == null) {
                            onAuthError("Unable to open sign-in from current context.")
                            return@CloudSyncCardSection
                        }
                        isAuthLoading = true
                        signInWithGoogleInteractive(
                            activity = activity,
                            credentialManager = credentialManager,
                            scope = scope,
                            onAuthSuccess = { isAuthLoading = false },
                            onAuthCancelled = { isAuthLoading = false },
                            onAuthError = { msg ->
                                isAuthLoading = false
                                onAuthError(msg)
                            }
                        )
                    },
                    onManualSync = onManualSync,
                    onSignOut = { signOutGoogle(credentialManager, scope) }
                )
            }

            // Era Artifacts Collection
            item(key = "artifacts_section_header") {
                val masteredInActiveCourse = uiState.eras.count { it.isMastered }
                Text(
                    text = "${uiState.activeCourseTitle.uppercase()} ARTIFACTS ($masteredInActiveCourse/${uiState.eras.size})",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.secondary
                )
            }

            items(uiState.eras, key = { "art_${it.era.id}" }) { eraState ->
                InkHairlineCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = if (eraState.isMastered) MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.35f) else MaterialTheme.colorScheme.surface
                ) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (eraState.isMastered) Icons.Default.WorkspacePremium else Icons.Default.Lock,
                            contentDescription = if (eraState.isMastered) "Unlocked artifact" else "Locked artifact",
                            tint = if (eraState.isMastered) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(26.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(eraState.era.artifactName, style = MaterialTheme.typography.titleSmall)
                            Text(eraState.era.artifactOrigin, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary)
                            Text(
                                text = if (eraState.isMastered) eraState.era.artifactDescription else "Master Era ${eraState.era.romanNumeral} to place this artifact in your folio.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }

            // Display & Motion Status Card
            item(key = "polarity_card") {
                InkHairlineCard(
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("display_motion_card")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "DISPLAY & MOTION",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Atmosphere · ${atmosphere.label}",
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (reducedMotion) {
                                    "Reduced Motion · On (static surfaces & fade transitions)"
                                } else {
                                    "Kinetic Springs · Active (Obsidian Dark · Material 3)"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        GoogleFourColorDots(dotSize = 6.dp)
                    }
                }
            }

            item(key = "open_mission_card") {
                InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
                        Icon(Icons.Default.Public, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(22.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text("Chronicle Core Pack v${uiState.contentPackVersion} · Open Knowledge", style = MaterialTheme.typography.titleSmall)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Free, offline-first world history grounded in primary sources, causal systems thinking, and FSRS-4.5 retention—zero paywalls, zero countdown timers, zero punitive hearts.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }
    }

    // Causal Link Inspector Sheet — Links back to Personal Codex concept
    val selectedLink = inspectedCausalLink
    if (selectedLink != null) {
        val lesson = CourseRegistry.findLesson(selectedLink.fromLessonId)
        val codexEntry = uiState.codexItems.firstOrNull { it.entity.lessonId == selectedLink.fromLessonId }
        val accent = eraAccentFor(selectedLink.eraId, isDark)
        ModalBottomSheet(
            onDismissRequest = { inspectedCausalLink = null },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "CAUSAL EDGE · ${selectedLink.roleLabel.uppercase()}",
                    style = MaterialTheme.typography.labelSmall,
                    color = accent.primary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${selectedLink.fromTitle} -> ${selectedLink.toTitle}",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (selectedLink.explanation.isNotBlank()) {
                    Text(
                        text = selectedLink.explanation,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
                if (lesson != null) {
                    Text(
                        text = "Origin Story: ${lesson.title} (${lesson.dateLabel})",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                if (codexEntry != null) {
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = accent.container.copy(alpha = 0.5f),
                        border = BorderStroke(1.dp, accent.primary.copy(alpha = 0.4f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = "LINKED CODEX CONCEPT",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = accent.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${codexEntry.retrievabilityPercent}% recall · ${String.format(Locale.US, "%.1fd", codexEntry.entity.stability)}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.tertiary
                                )
                            }
                            Text(
                                text = codexEntry.entity.title,
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = codexEntry.entity.summary,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                Button(
                    onClick = { inspectedCausalLink = null },
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text("Close Causal Inspector")
                }
            }
        }
    }

    // FSRS Daily Briefing ModalBottomSheet
    if (briefingActive && briefingQueue.isNotEmpty()) {
        val currentItem = briefingQueue.getOrNull(briefingIndex)
        ModalBottomSheet(
            onDismissRequest = { briefingActive = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = MaterialTheme.colorScheme.surface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 10.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (currentItem == null) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.AutoStories, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Briefing Complete!", style = MaterialTheme.typography.headlineSmall)
                    }
                    Text(
                        text = "FSRS-4.5 memory stability intervals have been updated in your offline Codex.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Button(
                        onClick = { briefingActive = false },
                        modifier = Modifier.fillMaxWidth().height(48.dp)
                    ) { Text("Done") }
                } else {
                    val enrichment = enrichmentLookup(currentItem.entity.lessonId)
                    val progressFraction = ((briefingIndex + 1f) / briefingQueue.size.coerceAtLeast(1)).coerceIn(0f, 1f)
                    GradientProgressBar(
                        progress = progressFraction,
                        gradientColors = codexPalette.colors,
                        height = 5.dp
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "FSRS-4.5 BRIEFING · ${briefingIndex + 1} OF ${briefingQueue.size}",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = JetBrainsMonoFamily,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Stability ${String.format(Locale.US, "%.1fd", currentItem.entity.stability)} · ${currentItem.retrievabilityPercent}% recall",
                            style = MaterialTheme.typography.labelSmall,
                            fontFamily = JetBrainsMonoFamily,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Text(
                        text = "Recall the significance & modern legacy of:",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = currentItem.entity.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    AnimatedContent(
                        targetState = showBriefingAnswer,
                        transitionSpec = {
                            fadeIn(ChronicleMotion.effectFast()) togetherWith
                                fadeOut(ChronicleMotion.effectFast())
                        },
                        label = "fsrs_briefing_reveal"
                    ) { answerRevealed ->
                        if (!answerRevealed) {
                            GradientActionButton(
                                text = "Reveal Codex Synthesis",
                                gradientStart = codexPalette.colors.firstOrNull() ?: MaterialTheme.colorScheme.primary,
                                gradientEnd = codexPalette.colors.lastOrNull() ?: MaterialTheme.colorScheme.secondary,
                                gradientColors = codexPalette.colors,
                                onClick = { showBriefingAnswer = true },
                                modifier = Modifier.testTag("fsrs_reveal_button")
                            )
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                                ) {
                                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Text(currentItem.entity.summary, style = MaterialTheme.typography.bodyMedium)
                                        if (enrichment != null) {
                                            HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                            Text(
                                                text = "BRIDGE TO TODAY: ${enrichment.modernBridge.modernConnection}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.primary
                                            )
                                        }
                                    }
                                }

                                Text(
                                    text = "How effortlessly did you recall this connection?",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    FsrsRating.entries.forEach { rating ->
                                        val (containerColor, contentColor) = when (rating) {
                                            FsrsRating.AGAIN -> GoogleCoralDarkContainer to OnGoogleCoralDarkContainer
                                            FsrsRating.HARD -> GoogleAmberDarkContainer to OnGoogleAmberDarkContainer
                                            FsrsRating.GOOD -> GoogleBlueDarkContainer to OnGoogleBlueDarkContainer
                                            FsrsRating.EASY -> GoogleGreenDarkContainer to OnGoogleGreenDarkContainer
                                        }
                                        Button(
                                            onClick = {
                                                ChronicleHaptics.confirm(haptic)
                                                onReviewCodex(currentItem.entity.conceptId, rating)
                                                showBriefingAnswer = false
                                                briefingIndex += 1
                                            },
                                            colors = ButtonDefaults.buttonColors(
                                                containerColor = containerColor,
                                                contentColor = contentColor
                                            ),
                                            contentPadding = PaddingValues(horizontal = 6.dp, vertical = 10.dp),
                                            shape = RoundedCornerShape(10.dp),
                                            modifier = Modifier
                                                .weight(1f)
                                                .testTag("fsrs_rate_${rating.name.lowercase()}")
                                        ) {
                                            Text(
                                                text = rating.label,
                                                style = MaterialTheme.typography.labelSmall,
                                                fontWeight = FontWeight.SemiBold,
                                                maxLines = 1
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

@Composable
private fun CloudSyncCardSection(
    cloudState: CloudAccountUiState,
    isAuthLoading: Boolean,
    onSignInClick: () -> Unit,
    onManualSync: () -> Unit,
    onSignOut: () -> Unit
) {
    InkHairlineCard(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("cloud_sync_card"),
        borderColor = if (cloudState.signedInUid != null) MaterialTheme.colorScheme.tertiary.copy(alpha = 0.55f) else MaterialTheme.colorScheme.outline
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                val icon = when (cloudState.syncStatus) {
                    CloudSyncStatus.SYNCED -> Icons.Default.CloudDone
                    CloudSyncStatus.SYNCING -> Icons.Default.CloudSync
                    else -> Icons.Default.CloudOff
                }
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (cloudState.signedInUid != null) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(22.dp)
                )
                Text(
                    text = if (cloudState.signedInUid != null) "Cloud Backup Connected" else "Offline-First · Optional Cloud Sync",
                    style = MaterialTheme.typography.titleMedium
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            if (cloudState.signedInUid == null) {
                Text(
                    text = "Sign in with Google anytime to back up your stories, Codex FSRS memory, forensic annotations, and Thesis Defenses across devices.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                if (cloudState.syncMessage != null) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(cloudState.syncMessage, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                }
                Spacer(modifier = Modifier.height(12.dp))
                Button(
                    onClick = onSignInClick,
                    enabled = !isAuthLoading,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("google_sign_in_button")
                ) {
                    if (isAuthLoading) {
                        CircularProgressIndicator(modifier = Modifier.size(20.dp), color = MaterialTheme.colorScheme.onPrimary, strokeWidth = 2.dp)
                    } else {
                        Icon(Icons.Default.AccountCircle, contentDescription = null, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Sign in with Google")
                    }
                }
            } else {
                Text(cloudState.displayName ?: cloudState.email ?: "Signed-in Scholar", style = MaterialTheme.typography.titleSmall)
                if (cloudState.syncMessage != null) {
                    Text(
                        text = cloudState.syncMessage,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (cloudState.syncStatus == CloudSyncStatus.ERROR) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.tertiary
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    Button(
                        onClick = onManualSync,
                        enabled = cloudState.syncStatus != CloudSyncStatus.SYNCING,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f).height(48.dp).testTag("sync_now_button")
                    ) {
                        Icon(Icons.Default.Sync, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Sync Now")
                    }
                    OutlinedButton(
                        onClick = onSignOut,
                        shape = RoundedCornerShape(8.dp),
                        modifier = Modifier.weight(1f).height(48.dp).testTag("google_sign_out_button")
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Logout, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Sign Out")
                    }
                }
            }
        }
    }
}

@Composable
private fun GlossaryIndexCard(
    entry: GlossaryEntry,
    expanded: Boolean,
    reducedMotion: Boolean,
    onToggleExpand: () -> Unit
) {
    val cardInteraction = remember(entry.term) { MutableInteractionSource() }
    InkHairlineCard(
        modifier = Modifier
            .fillMaxWidth()
            .tactileSpringPress(
                interactionSource = cardInteraction,
                pressedScale = ChronicleMotion.PRESS_SCALE_CARD
            )
            .clickable(
                interactionSource = cardInteraction,
                indication = LocalIndication.current,
                role = Role.Button,
                onClick = onToggleExpand
            )
            .testTag("glossary_card_${entry.term.lowercase(Locale.US).replace(' ', '_')}")
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = entry.term,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f)
                ) {
                    Text(
                        text = entry.eraAnchor,
                        style = MaterialTheme.typography.labelSmall,
                        fontFamily = JetBrainsMonoFamily,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier
                            .widthIn(max = 172.dp)
                            .padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Collapse details" else "Expand details",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = entry.plainDefinition,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            AnimatedVisibility(
                visible = expanded,
                enter = if (reducedMotion) {
                    fadeIn(ChronicleMotion.effectFast())
                } else {
                    expandVertically(ChronicleMotion.spatialSpring()) + fadeIn(ChronicleMotion.effectFast())
                },
                exit = if (reducedMotion) {
                    fadeOut(ChronicleMotion.effectFast())
                } else {
                    shrinkVertically(ChronicleMotion.spatialSpring()) + fadeOut(ChronicleMotion.effectFast())
                }
            ) {
                Column(modifier = Modifier.padding(top = 10.dp)) {
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.55f))
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "WHY IT MATTERS",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(3.dp))
                    Text(
                        text = entry.whyItMatters,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (entry.aliases.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Also known as: ${entry.aliases.joinToString(" · ")}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StatTile(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    numericValue: Int,
    label: String,
    modifier: Modifier = Modifier,
    suffix: String = ""
) {
    InkHairlineCard(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(20.dp))
            Spacer(modifier = Modifier.height(6.dp))
            KineticCounterText(
                targetValue = numericValue,
                suffix = suffix,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

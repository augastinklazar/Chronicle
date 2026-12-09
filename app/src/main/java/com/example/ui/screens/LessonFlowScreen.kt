package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EditNote
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.CourseRegistry
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.model.HistoryChallenge
import com.example.model.StoryCard
import com.example.ui.components.AnimatedLivingPrismHero
import com.example.ui.components.AudioBriefingPlayer
import com.example.ui.components.CircularArchivalStamp
import com.example.ui.components.EditorialSpecRuleRow
import com.example.ui.components.ExhibitionTicketFooter
import com.example.ui.components.GradientActionButton
import com.example.ui.components.GradientProgressBar
import com.example.ui.components.HairlineCenterDotDivider
import com.example.ui.components.InkHairlineCard
import com.example.ui.components.KineticCounterText
import com.example.ui.components.KineticDateBadge
import com.example.ui.components.KineticHeadline
import com.example.ui.components.TopographicContourCanvas
import com.example.ui.components.WaxSealBadge
import com.example.ui.components.multiColorGradientBorder
import com.example.ui.components.premiumGradientTemplate
import com.example.ui.theme.DeepExhibitionCharcoal
import com.example.ui.theme.EraAccentPalette
import com.example.ui.theme.LocalAtmosphereChoice
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.ui.theme.eraAccentFor
import com.example.ui.theme.lessonBlockPaletteFor
import com.example.viewmodel.LessonBlock
import com.example.viewmodel.LessonSessionUiState
import com.example.viewmodel.LessonSessionViewModel

@Composable
fun LessonFlowScreen(
    viewModel: LessonSessionViewModel,
    onExitLesson: () -> Unit,
    onOpenNextLesson: (String) -> Unit = {},
    onOpenThesisDefense: (eraId: String, isPreview: Boolean) -> Unit = { _, _ -> },
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val bookmarkedIds by viewModel.bookmarkedCardIds.collectAsStateWithLifecycle()
    val isDark = LocalChronicleDarkMode.current
    val eraAccent = eraAccentFor(state.era.id, isDark)
    var lastIndex by remember { mutableIntStateOf(0) }
    val movingForward = state.currentBlockIndex >= lastIndex || state.celebrationBlock != null
    SideEffect { lastIndex = state.currentBlockIndex }

    BackHandler {
        if (!viewModel.previousBlock()) {
            onExitLesson()
        }
    }

    val totalSteps = state.blocks.size.coerceAtLeast(1)
    val currentStep = if (state.celebrationBlock != null) totalSteps else (state.currentBlockIndex + 1)
    val activeBlock = state.activeBlock

    val activeBlockPaletteKey = when (activeBlock) {
        is LessonBlock.Rashomon -> "rashomon"
        is LessonBlock.LivingLegacy -> "legacy"
        is LessonBlock.CausalDomino -> "domino"
        is LessonBlock.ForensicLab -> "forensic"
        is LessonBlock.ConstraintDilemma -> "dilemma"
        is LessonBlock.Celebration -> "celebration"
        else -> "narrative"
    }
    val activeBlockColors = remember(activeBlockPaletteKey, eraAccent, isDark) {
        lessonBlockPaletteFor(activeBlockPaletteKey, eraAccent, isDark)
    }
    val atmosphere = LocalAtmosphereChoice.current
    val isCelebration = activeBlock is LessonBlock.Celebration
    val useEraTints = atmosphere.fixedTemplate == null

    Box(
        modifier = modifier
            .fillMaxSize()
            .premiumGradientTemplate(
                style = atmosphere.resolve(eraAccent.preferredTemplate),
                intensity = if (isCelebration) 0.56f else 0.32f,
                scrimOverlay = false,
                voidTint = if (useEraTints) eraAccent.voidColor else null,
                midTint = if (useEraTints) eraAccent.midColor else null,
                luminousTint = if (useEraTints) eraAccent.luminousColor else null
            ),
        contentAlignment = Alignment.TopCenter
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp)
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onExitLesson,
                    modifier = Modifier.testTag("lesson_close_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Close,
                        contentDescription = "Exit lesson",
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = activeBlock.blockTag,
                            style = MaterialTheme.typography.labelSmall,
                            color = eraAccent.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Text(
                            text = state.masteryTier.title.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    GradientProgressBar(
                        progress = currentStep.toFloat() / totalSteps.toFloat(),
                        gradientColors = activeBlockColors.map {
                            androidx.compose.ui.graphics.lerp(it, androidx.compose.ui.graphics.Color.White, 0.38f)
                        },
                        height = 6.dp
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
            }

            Spacer(modifier = Modifier.height(12.dp))

            AnimatedContent(
                targetState = activeBlock,
                transitionSpec = {
                    val dir = if (movingForward) 1 else -1
                    (slideInHorizontally(
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioNoBouncy,
                            stiffness = Spring.StiffnessMediumLow
                        )
                    ) { fullWidth -> dir * (fullWidth / 7) } + fadeIn(tween(240))) togetherWith
                        (slideOutHorizontally(tween(180)) { fullWidth -> -dir * (fullWidth / 9) } + fadeOut(tween(160)))
                },
                label = "polymorphic_lesson_block",
                modifier = Modifier.weight(1f)
            ) { block ->
                when (block) {
                    LessonBlock.Prologue -> PrologueBlockView(
                        state = state,
                        eraAccent = eraAccent,
                        onBeginStory = viewModel::advanceBlock
                    )
                    is LessonBlock.Narrative -> NarrativeBlockView(
                        card = block.card,
                        cardIndex = block.cardIndex,
                        totalCards = block.totalCards,
                        isBookmarked = block.card.id in bookmarkedIds,
                        annotationSavedBanner = state.annotationSavedBanner,
                        eraAccent = eraAccent,
                        onToggleBookmark = viewModel::toggleBookmarkForCurrentCard,
                        onSaveScholarNote = viewModel::saveScholarNoteForCurrentCard,
                        onPrevious = { viewModel.previousBlock() },
                        onNext = viewModel::advanceBlock
                    )
                    is LessonBlock.Rashomon -> RashomonBriefingBlockView(
                        data = block.data,
                        state = state,
                        eraAccent = eraAccent,
                        onSelectAccount = viewModel::selectRashomonAccount,
                        onSelectOption = viewModel::selectOption,
                        onSubmit = viewModel::submitRashomonDivergence,
                        onRetry = viewModel::retryCurrentBlock,
                        onContinue = viewModel::advanceBlock
                    )
                    is LessonBlock.LivingLegacy -> LivingLegacyBlockView(
                        bridge = block.bridge,
                        eraAccent = eraAccent,
                        onContinue = viewModel::advanceBlock
                    )
                    is LessonBlock.CausalDomino -> CausalDominoBlockView(
                        data = block.data,
                        state = state,
                        eraAccent = eraAccent,
                        onToggleItem = viewModel::toggleOrderItem,
                        onSubmit = viewModel::submitCausalDomino,
                        onRetry = viewModel::retryCurrentBlock,
                        onContinue = viewModel::advanceBlock
                    )
                    is LessonBlock.ForensicLab -> ForensicLabBlockView(
                        data = block.data,
                        state = state,
                        eraAccent = eraAccent,
                        onSelectPhrase = viewModel::selectForensicPhrase,
                        onApplyTag = viewModel::applyForensicTag,
                        onContinue = viewModel::advanceBlock
                    )
                    is LessonBlock.ConstraintDilemma -> ConstraintDilemmaBlockView(
                        data = block.data,
                        state = state,
                        eraAccent = eraAccent,
                        onSelectOption = viewModel::selectDilemmaOption,
                        onCommit = viewModel::commitDilemmaChoice,
                        onContinue = viewModel::advanceBlock
                    )
                    is LessonBlock.ClassicCheckpoint -> ClassicCheckpointBlockView(
                        challenge = block.challenge,
                        state = state,
                        eraAccent = eraAccent,
                        onToggleChrono = viewModel::toggleOrderItem,
                        onSubmitChrono = viewModel::submitChronologyOrder,
                        onSelectLeft = viewModel::selectMatchLeft,
                        onSelectRight = viewModel::selectMatchRight,
                        onSelectOption = viewModel::selectOption,
                        onSubmitSource = viewModel::submitSourceQuestion,
                        onRetry = viewModel::retryCurrentBlock,
                        onContinue = viewModel::advanceBlock
                    )
                    is LessonBlock.Celebration -> CelebrationBlockView(
                        celebration = block,
                        state = state,
                        eraAccent = eraAccent,
                        onReturnToMap = onExitLesson,
                        onOpenNextLesson = onOpenNextLesson,
                        onLaunchThesisDefense = {
                            onOpenThesisDefense(state.era.id, block.earnedArtifactEra == null)
                        }
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PrologueBlockView(
    state: LessonSessionUiState,
    eraAccent: EraAccentPalette,
    onBeginStory: () -> Unit
) {
    var sourcesExpanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        InkHairlineCard(
            modifier = Modifier
                .fillMaxWidth()
                .multiColorGradientBorder(
                    colors = eraAccent.gradientColors,
                    width = 1.4.dp,
                    shape = RoundedCornerShape(24.dp),
                    alpha = 0.65f
                ),
            borderColor = androidx.compose.ui.graphics.Color.Transparent,
            gradientOverlay = eraAccent.softWashBrush(alphaStart = 0.18f, alphaMid = 0.11f, alphaEnd = 0.04f)
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                TopographicContourCanvas(
                    lineColor = eraAccent.primary,
                    ridgeCount = 6,
                    alphaBase = 0.14f,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(110.dp)
                        .align(Alignment.BottomCenter)
                )
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "ERA ${state.era.romanNumeral} · ${state.lesson.region.uppercase()}",
                            style = MaterialTheme.typography.labelMedium,
                            color = eraAccent.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = eraAccent.folderStock
                        ) {
                            Text(
                                text = state.masteryTier.identity,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    KineticHeadline(
                        text = state.lesson.title,
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        staggerDelayMs = 34L
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        KineticDateBadge(
                            dateText = state.lesson.dateLabel,
                            accentColor = eraAccent.primary,
                            containerColor = eraAccent.container
                        )
                        Text(
                            text = "${state.lesson.readMinutes} min · +${state.lesson.xpReward} XP",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    val tags = state.enrichment?.themeTags.orEmpty()
                    if (tags.isNotEmpty()) {
                        Spacer(modifier = Modifier.height(10.dp))
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            tags.forEach { tag ->
                                Surface(
                                    shape = RoundedCornerShape(6.dp),
                                    color = eraAccent.folderStock.copy(alpha = 0.72f)
                                ) {
                                    Text(
                                        text = tag,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    HairlineCenterDotDivider(
                        lineColor = eraAccent.primary.copy(alpha = 0.45f),
                        dotColor = eraAccent.primary
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = state.lesson.hookQuestion,
                        style = MaterialTheme.typography.titleMedium.copy(fontStyle = FontStyle.Italic),
                        color = eraAccent.primary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = state.lesson.overviewSummary,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    EditorialSpecRuleRow(label = "Region", value = state.lesson.region)
                    EditorialSpecRuleRow(
                        label = "Mastery Tier",
                        value = state.masteryTier.title,
                        valueColor = eraAccent.primary
                    )
                }
            }
        }

        // Offline 60s Commute Audio Briefing
        val script = state.enrichment?.audioBriefingScript.orEmpty()
        if (script.isNotBlank()) {
            AudioBriefingPlayer(
                title = state.lesson.title,
                script = script,
                accentColor = eraAccent.primary,
                accentContainer = eraAccent.container
            )
        }

        // Verified Historian Sources accordion
        InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { sourcesExpanded = !sourcesExpanded }
                        .testTag("prologue_sources_toggle"),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.School, contentDescription = null, tint = eraAccent.primary, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "Verified Historian Sources (${state.lesson.sources.size})",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    Icon(
                        imageVector = if (sourcesExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                AnimatedVisibility(visible = sourcesExpanded) {
                    Column(
                        modifier = Modifier.padding(top = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        state.lesson.sources.forEach { src ->
                            Column {
                                Text(src.title, style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.SemiBold)
                                Text(
                                    text = "${src.authorOrInstitution} — ${src.note}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        ExhibitionTicketFooter(
            catalogCode = "FOLIO CHAPTER · ERA ${state.era.romanNumeral}",
            dateStamp = state.lesson.dateLabel,
            ctaText = "Begin the Story",
            gradientColors = eraAccent.gradientColors,
            inkColor = androidx.compose.ui.graphics.Color.White,
            onClick = onBeginStory,
            modifier = Modifier.testTag("begin_story_button")
        )
        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
private fun NarrativeBlockView(
    card: StoryCard,
    cardIndex: Int,
    totalCards: Int,
    isBookmarked: Boolean,
    annotationSavedBanner: String?,
    eraAccent: EraAccentPalette,
    onToggleBookmark: () -> Unit,
    onSaveScholarNote: (String) -> Unit,
    onPrevious: () -> Unit,
    onNext: () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    var showNoteDialog by remember { mutableStateOf(false) }
    var draftNote by remember { mutableStateOf("") }
    var showProScholarLens by remember(card.id) { mutableStateOf(false) }

    if (showNoteDialog) {
        AlertDialog(
            onDismissRequest = { showNoteDialog = false },
            title = { Text("Add Scholar Notebook Entry") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = card.heading,
                        style = MaterialTheme.typography.labelMedium,
                        color = eraAccent.primary
                    )
                    OutlinedTextField(
                        value = draftNote,
                        onValueChange = { draftNote = it },
                        label = { Text("Your analytical note or synthesis") },
                        minLines = 3,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("scholar_note_input")
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        onSaveScholarNote(draftNote)
                        draftNote = ""
                        showNoteDialog = false
                    },
                    enabled = draftNote.isNotBlank(),
                    modifier = Modifier.testTag("scholar_note_save_button")
                ) {
                    Text("Save to Codex")
                }
            },
            dismissButton = {
                TextButton(onClick = { showNoteDialog = false }) { Text("Cancel") }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        InkHairlineCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = eraAccent.primary.copy(alpha = 0.30f),
            gradientOverlay = eraAccent.softWashBrush(alphaStart = 0.08f, alphaEnd = 0.01f)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = card.chapterLabel.uppercase(),
                            style = MaterialTheme.typography.labelSmall,
                            color = eraAccent.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(5.dp))
                        // Subtle chapter pacing dots
                        Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                            repeat(totalCards) { dotIdx ->
                                Box(
                                    modifier = Modifier
                                        .height(4.dp)
                                        .width(if (dotIdx == cardIndex) 20.dp else 6.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (dotIdx <= cardIndex) eraAccent.primary
                                            else MaterialTheme.colorScheme.outlineVariant
                                        )
                                )
                            }
                        }
                    }
                    KineticDateBadge(
                        dateText = card.dateStamp,
                        accentColor = eraAccent.primary,
                        containerColor = eraAccent.container
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))
                KineticHeadline(
                    text = card.heading,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    staggerDelayMs = 30L
                )
                Spacer(modifier = Modifier.height(12.dp))
                HairlineCenterDotDivider(
                    lineColor = eraAccent.primary.copy(alpha = 0.35f),
                    dotColor = eraAccent.primary
                )
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = card.narrative,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                val quote = card.primarySourceQuote
                if (quote != null) {
                    Spacer(modifier = Modifier.height(16.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = eraAccent.folderStock.copy(alpha = 0.65f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.8f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(Icons.Default.FormatQuote, contentDescription = null, tint = eraAccent.primary, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "PRIMARY SOURCE",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = eraAccent.primary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                                IconButton(
                                    onClick = {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        onToggleBookmark()
                                    },
                                    modifier = Modifier.testTag("bookmark_source_button")
                                ) {
                                    Icon(
                                        imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                        contentDescription = if (isBookmarked) "Remove quote bookmark" else "Save quote to Codex",
                                        tint = eraAccent.primary
                                    )
                                }
                            }
                            Text(
                                text = "“$quote”",
                                style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (card.primarySourceAuthor != null) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "— ${card.primarySourceAuthor}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Zero-to-Pro Depth Lens Toggle: Keep Story Essentials crisp & expand Pro Scholar Context on demand
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = if (showProScholarLens) eraAccent.container.copy(alpha = 0.55f) else MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, if (showProScholarLens) eraAccent.primary.copy(alpha = 0.45f) else MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(role = Role.Button) {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            showProScholarLens = !showProScholarLens
                        }
                        .testTag("pro_scholar_lens_toggle")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 13.dp, vertical = 11.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Public,
                            contentDescription = null,
                            tint = eraAccent.secondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (showProScholarLens) "PRO SCHOLAR LENS · EXPANDED" else "GO DEEPER · PRO SCHOLAR LENS",
                                style = MaterialTheme.typography.labelSmall,
                                color = eraAccent.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Global parallels, synchronicity & notebook annotations",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = if (showProScholarLens) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                AnimatedVisibility(
                    visible = showProScholarLens,
                    enter = expandVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeIn(),
                    exit = shrinkVertically() + fadeOut()
                ) {
                    Column(
                        modifier = Modifier.padding(top = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        val scholarNote = card.proScholarNote
                        if (!scholarNote.isNullOrBlank()) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = eraAccent.container.copy(alpha = 0.45f),
                                border = BorderStroke(1.dp, eraAccent.primary.copy(alpha = 0.35f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(13.dp)) {
                                    Text(
                                        text = "PRO SCHOLAR SYNTHESIS",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = eraAccent.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = scholarNote,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
                        ) {
                            Column(modifier = Modifier.padding(13.dp)) {
                                Text(
                                    text = "MEANWHILE AROUND THE WORLD",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = eraAccent.secondary,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = card.globalContextNote,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            TextButton(
                                onClick = { showNoteDialog = true },
                                modifier = Modifier.testTag("add_scholar_note_button")
                            ) {
                                Icon(Icons.Default.EditNote, contentDescription = null, tint = eraAccent.primary, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Annotate to Notebook", color = eraAccent.primary)
                            }
                            if (annotationSavedBanner != null) {
                                Text(
                                    text = "Saved ✓",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.tertiary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedButton(
                onClick = onPrevious,
                modifier = Modifier
                    .height(52.dp)
                    .testTag("story_prev_button"),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Previous", modifier = Modifier.size(18.dp))
            }
            GradientActionButton(
                text = if (cardIndex == totalCards - 1) "Enter Interactive Lab" else "Continue Story",
                gradientStart = eraAccent.gradientStart,
                gradientEnd = eraAccent.gradientEnd,
                gradientColors = eraAccent.gradientColors,
                trailingIcon = Icons.AutoMirrored.Filled.ArrowForward,
                onClick = onNext,
                height = 52.dp,
                modifier = Modifier
                    .weight(1f)
                    .testTag("story_next_button")
            )
        }
        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
private fun ClassicCheckpointBlockView(
    challenge: HistoryChallenge,
    state: LessonSessionUiState,
    eraAccent: EraAccentPalette,
    onToggleChrono: (String) -> Unit,
    onSubmitChrono: () -> Unit,
    onSelectLeft: (String) -> Unit,
    onSelectRight: (String) -> Unit,
    onSelectOption: (Int) -> Unit,
    onSubmitSource: () -> Unit,
    onRetry: () -> Unit,
    onContinue: () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        InkHairlineCard(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = when (challenge) {
                        is HistoryChallenge.ChronologyOrder -> "TIMELINE SEQUENCE"
                        is HistoryChallenge.ConceptMatch -> "HISTORICAL CONNECTIONS"
                        is HistoryChallenge.SourceQuestion -> "HISTORICAL ANALYSIS"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    color = eraAccent.primary,
                    fontWeight = FontWeight.SemiBold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = challenge.prompt,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }

        when (challenge) {
            is HistoryChallenge.ChronologyOrder -> {
                val itemsById = challenge.eventsInCorrectOrder.associateBy { it.id }
                state.shuffledOrderIds.forEach { itemId ->
                    val item = itemsById[itemId] ?: return@forEach
                    val rank = state.selectedOrderIds.indexOf(itemId)
                    val isSelected = rank >= 0
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(role = Role.Button) {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onToggleChrono(itemId)
                            }
                            .testTag("chrono_item_$itemId"),
                        shape = RoundedCornerShape(10.dp),
                        color = if (isSelected) eraAccent.container.copy(alpha = 0.65f) else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(
                            width = if (isSelected) 1.5.dp else 1.dp,
                            color = if (isSelected) eraAccent.primary else MaterialTheme.colorScheme.outline
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Surface(
                                shape = CircleShape,
                                color = if (isSelected) eraAccent.primary else MaterialTheme.colorScheme.surfaceVariant,
                                modifier = Modifier.size(32.dp)
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = if (isSelected) "${rank + 1}" else "·",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(item.label, style = MaterialTheme.typography.bodyMedium)
                                if (state.isCurrentEvaluated && state.isCurrentCorrect) {
                                    Text(item.dateHint, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.tertiary)
                                }
                            }
                        }
                    }
                }
            }
            is HistoryChallenge.ConceptMatch -> {
                if (state.wrongMatchFlash) {
                    Text(
                        text = "Not quite that pair — try another connection.",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        challenge.pairs.forEach { pair ->
                            val matched = pair.id in state.matchedPairIds
                            val selected = state.selectedLeftId == pair.id
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(enabled = !matched) {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        onSelectLeft(pair.id)
                                    }
                                    .testTag("match_left_${pair.id}"),
                                shape = RoundedCornerShape(8.dp),
                                color = when {
                                    matched -> MaterialTheme.colorScheme.tertiaryContainer
                                    selected -> eraAccent.container
                                    else -> MaterialTheme.colorScheme.surface
                                },
                                border = BorderStroke(1.dp, if (selected) eraAccent.primary else MaterialTheme.colorScheme.outline)
                            ) {
                                Text(
                                    text = pair.leftLabel,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontWeight = FontWeight.Medium,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }
                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        val rightById = challenge.pairs.associateBy { it.id }
                        state.shuffledRightMatchIds.forEach { pid ->
                            val pair = rightById[pid] ?: return@forEach
                            val matched = pid in state.matchedPairIds
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable(enabled = !matched && state.selectedLeftId != null) {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        onSelectRight(pid)
                                    }
                                    .testTag("match_right_$pid"),
                                shape = RoundedCornerShape(8.dp),
                                color = if (matched) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.surface,
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                            ) {
                                Text(
                                    text = pair.rightLabel,
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }
                }
            }
            is HistoryChallenge.SourceQuestion -> {
                if (!challenge.excerpt.isNullOrBlank()) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Text(
                            text = "“${challenge.excerpt}”",
                            style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
                challenge.options.forEachIndexed { idx, opt ->
                    val selected = state.selectedOptionIndex == idx
                    val revealRight = state.isCurrentEvaluated && idx == challenge.correctIndex
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(role = Role.RadioButton) {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onSelectOption(idx)
                            }
                            .testTag("source_opt_$idx"),
                        shape = RoundedCornerShape(10.dp),
                        color = when {
                            revealRight -> MaterialTheme.colorScheme.tertiaryContainer
                            selected -> eraAccent.container.copy(alpha = 0.65f)
                            else -> MaterialTheme.colorScheme.surface
                        },
                        border = BorderStroke(
                            width = if (selected || revealRight) 1.5.dp else 1.dp,
                            color = if (revealRight) MaterialTheme.colorScheme.tertiary else if (selected) eraAccent.primary else MaterialTheme.colorScheme.outline
                        )
                    ) {
                        Text(
                            text = opt,
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }
        }

        AnimatedVisibility(visible = state.isCurrentEvaluated) {
            InkHairlineCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = if (state.isCurrentCorrect) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.primaryContainer
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = if (state.isCurrentCorrect) "HISTORIAN'S NOTE" else "LOOK CLOSER",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (state.isCurrentCorrect) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = challenge.historianExplanation,
                        style = MaterialTheme.typography.bodySmall,
                        color = if (state.isCurrentCorrect) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        when {
            !state.isCurrentEvaluated && challenge is HistoryChallenge.ChronologyOrder -> {
                Button(
                    onClick = onSubmitChrono,
                    enabled = state.selectedOrderIds.size == challenge.eventsInCorrectOrder.size,
                    modifier = Modifier.fillMaxWidth().height(52.dp).testTag("checkpoint_submit"),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = eraAccent.primary)
                ) { Text("Verify Sequence") }
            }
            !state.isCurrentEvaluated && challenge is HistoryChallenge.SourceQuestion -> {
                Button(
                    onClick = onSubmitSource,
                    enabled = state.selectedOptionIndex != null,
                    modifier = Modifier.fillMaxWidth().height(52.dp).testTag("checkpoint_submit"),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = eraAccent.primary)
                ) { Text("Check Analysis") }
            }
            state.isCurrentEvaluated && !state.isCurrentCorrect -> {
                OutlinedButton(
                    onClick = onRetry,
                    modifier = Modifier.fillMaxWidth().height(52.dp).testTag("checkpoint_retry"),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Try Again")
                }
            }
            state.isCurrentEvaluated && state.isCurrentCorrect -> {
                Button(
                    onClick = onContinue,
                    modifier = Modifier.fillMaxWidth().height(52.dp).testTag("checkpoint_continue"),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
                ) {
                    Text("Continue")
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
                }
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
private fun CelebrationBlockView(
    celebration: LessonBlock.Celebration,
    state: LessonSessionUiState,
    eraAccent: EraAccentPalette,
    onReturnToMap: () -> Unit,
    onOpenNextLesson: (String) -> Unit,
    onLaunchThesisDefense: () -> Unit
) {
    val nextSequentialLesson = remember(state.lesson.id) {
        val all = CourseRegistry.catalogForLesson(state.lesson.id).allLessons
        val idx = all.indexOfFirst { it.id == state.lesson.id }
        if (idx >= 0 && idx < all.lastIndex) all[idx + 1] else null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        AnimatedLivingPrismHero(
            shape = RoundedCornerShape(28.dp),
            overrideColors = listOf(eraAccent.voidColor, eraAccent.midColor, eraAccent.luminousColor),
            templateStyle = eraAccent.preferredTemplate,
            intensity = 0.95f,
            showContours = true,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    WaxSealBadge(
                        icon = Icons.Default.WorkspacePremium,
                        contentDescription = "Lesson sealed",
                        backgroundColor = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.22f),
                        contentColor = androidx.compose.ui.graphics.Color.White,
                        ringColor = androidx.compose.ui.graphics.Color.White,
                        size = 76.dp,
                        pulseHalo = true
                    )
                    CircularArchivalStamp(
                        topLabel = "SEAL",
                        bottomLabel = "ERA ${state.era.romanNumeral}",
                        inkColor = androidx.compose.ui.graphics.Color.White,
                        accentColor = androidx.compose.ui.graphics.Color.White,
                        size = 72.dp
                    )
                }
                KineticHeadline(
                    text = "Chronicle Entry Sealed",
                    style = MaterialTheme.typography.headlineLarge,
                    color = androidx.compose.ui.graphics.Color.White,
                    centerAligned = true
                )
                Text(
                    text = state.lesson.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = androidx.compose.ui.graphics.Color.White.copy(alpha = 0.90f),
                    textAlign = TextAlign.Center
                )
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            InkHairlineCard(
                modifier = Modifier.weight(1f),
                gradientOverlay = eraAccent.softWashBrush(0.12f, 0.02f)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.Stars, contentDescription = null, tint = eraAccent.primary)
                    KineticCounterText(
                        targetValue = celebration.xpAwarded,
                        prefix = "+",
                        suffix = " XP",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text("Scholar XP", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
            InkHairlineCard(
                modifier = Modifier.weight(1f),
                gradientOverlay = eraAccent.softWashBrush(0.08f, 0.02f)
            ) {
                Column(
                    modifier = Modifier.padding(14.dp).fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(Icons.Default.Check, contentDescription = null, tint = MaterialTheme.colorScheme.tertiary)
                    KineticCounterText(
                        targetValue = celebration.accuracyPercent,
                        suffix = "%",
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text("First-Try Rigor", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        InkHairlineCard(
            modifier = Modifier.fillMaxWidth(),
            containerColor = eraAccent.container.copy(alpha = 0.45f),
            borderColor = eraAccent.primary.copy(alpha = 0.45f)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "ADDED TO FSRS PERSONAL CODEX",
                    style = MaterialTheme.typography.labelSmall,
                    color = eraAccent.primary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = celebration.codexConceptTitle,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                if (celebration.completedProLabs.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Labs completed: ${celebration.completedProLabs.joinToString(" · ")}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        if (celebration.earnedArtifactEra != null) {
            InkHairlineCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = MaterialTheme.colorScheme.tertiaryContainer
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "ERA ARTIFACT UNLOCKED",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = celebration.earnedArtifactEra.artifactName,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = celebration.earnedArtifactEra.artifactDescription,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }
        }

        if (nextSequentialLesson != null) {
            val nextEraAccent = eraAccentFor(nextSequentialLesson.eraId, LocalChronicleDarkMode.current)
            ExhibitionTicketFooter(
                catalogCode = "UP NEXT · ${nextSequentialLesson.dateLabel}",
                dateStamp = "+${nextSequentialLesson.xpReward} XP",
                ctaText = nextSequentialLesson.title,
                gradientColors = nextEraAccent.gradientColors,
                inkColor = androidx.compose.ui.graphics.Color.White,
                onClick = { onOpenNextLesson(nextSequentialLesson.id) },
                modifier = Modifier.testTag("celebration_binge_next_story")
            )
        }

        OutlinedButton(
            onClick = onLaunchThesisDefense,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("celebration_launch_thesis"),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, eraAccent.primary)
        ) {
            Icon(Icons.Default.Gavel, contentDescription = null, tint = eraAccent.primary, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = if (celebration.earnedArtifactEra != null) {
                    "Launch Tier 5 Socratic Thesis Defense"
                } else {
                    "Preview Tier 5 Thesis Defense (No XP)"
                },
                color = eraAccent.primary
            )
        }

        OutlinedButton(
            onClick = onReturnToMap,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .testTag("celebration_return_map"),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Return to Journey Map", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
        }
        Spacer(modifier = Modifier.height(12.dp))
    }
}

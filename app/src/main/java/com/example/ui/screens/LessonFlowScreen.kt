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
import androidx.compose.material.icons.filled.Headphones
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.curriculum.CourseRegistry
import com.example.data.curriculum.GlossaryEntry
import com.example.model.HistoryChallenge
import com.example.model.HistoryLesson
import com.example.model.LessonEnrichment
import com.example.model.StoryCard
import com.example.ui.components.AnimatedLivingPrismHero
import com.example.ui.components.AudioBriefingPlayer
import com.example.ui.components.CircularArchivalStamp
import com.example.ui.components.DualLensModeSwitcher
import com.example.ui.components.GlossaryGlassSheet
import com.example.ui.components.GradientActionButton
import com.example.ui.components.GradientProgressBar
import com.example.ui.components.HairlineCenterDotDivider
import com.example.ui.components.InPlainEnglishCallout
import com.example.ui.components.InkHairlineCard
import com.example.ui.components.InteractiveGlossaryNarrativeText
import com.example.ui.components.KineticCounterText
import com.example.ui.components.KineticDateBadge
import com.example.ui.components.KineticHeadline
import com.example.ui.components.LessonVisualExplainerCard
import com.example.ui.components.MythRealityFlipCard
import com.example.ui.components.TopographicContourCanvas
import com.example.ui.components.WaxSealBadge
import com.example.ui.components.multiColorGradientBorder
import com.example.ui.components.premiumGradientTemplate
import com.example.ui.theme.EraAccentPalette
import com.example.ui.theme.FrauncesDisplayFamily
import com.example.ui.theme.GoogleSansBodyFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.LocalAtmosphereChoice
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.ui.theme.ObsidianContainer
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.PlayfairDisplayFamily
import com.example.ui.theme.PlusJakartaSansFamily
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
                        lesson = state.lesson,
                        enrichment = state.enrichment,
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
    val haptic = LocalHapticFeedback.current
    var sourcesExpanded by remember { mutableStateOf(false) }
    var audioExpanded by remember { mutableStateOf(false) }
    val script = state.enrichment?.audioBriefingScript.orEmpty()
    val hasMythCard = remember(state.lesson.id) { state.lesson.storyCards.any { it.mythBust != null } }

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
            borderColor = Color.Transparent,
            gradientOverlay = eraAccent.softWashBrush(alphaStart = 0.18f, alphaMid = 0.10f, alphaEnd = 0.03f)
        ) {
            Box(modifier = Modifier.fillMaxWidth()) {
                TopographicContourCanvas(
                    lineColor = eraAccent.primary,
                    ridgeCount = 5,
                    alphaBase = 0.12f,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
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
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 0.6.sp
                            ),
                            color = eraAccent.luminousColor,
                            fontWeight = FontWeight.Bold
                        )
                        KineticDateBadge(
                            dateText = state.lesson.dateLabel,
                            accentColor = eraAccent.luminousColor,
                            containerColor = eraAccent.container
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    KineticHeadline(
                        text = state.lesson.title,
                        style = MaterialTheme.typography.headlineLarge.copy(
                            fontFamily = FrauncesDisplayFamily,
                            fontWeight = FontWeight.SemiBold
                        ),
                        color = MaterialTheme.colorScheme.onSurface,
                        staggerDelayMs = 30L
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "${state.lesson.readMinutes} min · +${state.lesson.xpReward} XP · ${state.masteryTier.identity}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontFeatureSettings = "tnum"
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    HairlineCenterDotDivider(
                        lineColor = eraAccent.luminousColor.copy(alpha = 0.36f),
                        dotColor = eraAccent.luminousColor
                    )
                    Spacer(modifier = Modifier.height(14.dp))

                    // Curiosity-driven opening hook in expressive Fraunces serif
                    Text(
                        text = state.lesson.hookQuestion,
                        style = MaterialTheme.typography.headlineSmall.copy(
                            fontFamily = FrauncesDisplayFamily,
                            fontSize = 21.sp,
                            lineHeight = 28.sp,
                            fontWeight = FontWeight.Medium
                        ),
                        color = eraAccent.luminousColor
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = state.lesson.overviewSummary,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontFamily = GoogleSansBodyFamily,
                            fontSize = 15.5.sp,
                            lineHeight = 24.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.90f)
                    )

                    Spacer(modifier = Modifier.height(14.dp))
                    // Compact "What you'll unlock" chip row
                    Text(
                        text = "WHAT YOU'LL UNLOCK",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontSize = 10.sp,
                            letterSpacing = 0.7.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(7.dp),
                        verticalArrangement = Arrangement.spacedBy(7.dp)
                    ) {
                        val unlockPills = buildList {
                            add("Story (${state.lesson.storyCards.size})")
                            add("Visual Map")
                            if (hasMythCard) add("Myth Check")
                            add("Challenge")
                        }
                        unlockPills.forEach { pill ->
                            Surface(
                                shape = CircleShape,
                                color = ObsidianVoid.copy(alpha = 0.56f),
                                border = BorderStroke(1.dp, eraAccent.luminousColor.copy(alpha = 0.28f))
                            ) {
                                Text(
                                    text = pill,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = PlusJakartaSansFamily,
                                        fontWeight = FontWeight.Medium
                                    ),
                                    color = Color.White.copy(alpha = 0.90f),
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }

                        if (script.isNotBlank()) {
                            Surface(
                                shape = CircleShape,
                                color = if (audioExpanded) eraAccent.primary.copy(alpha = 0.24f) else ObsidianContainer.copy(alpha = 0.90f),
                                border = BorderStroke(
                                    width = 1.dp,
                                    color = if (audioExpanded) eraAccent.luminousColor else Color.White.copy(alpha = 0.20f)
                                ),
                                modifier = Modifier
                                    .clip(CircleShape)
                                    .clickable(role = Role.Button) {
                                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                        audioExpanded = !audioExpanded
                                    }
                                    .testTag("prologue_audio_toggle")
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Headphones,
                                        contentDescription = "Listen to audio briefing",
                                        tint = eraAccent.luminousColor,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Text(
                                        text = if (audioExpanded) "Hide audio" else "Listen (90s)",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = PlusJakartaSansFamily,
                                            fontWeight = FontWeight.SemiBold
                                        ),
                                        color = eraAccent.luminousColor
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Sleek collapsible 90s Audio Briefing player (hidden by default for visual readers)
        if (script.isNotBlank()) {
            AnimatedVisibility(
                visible = audioExpanded,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                AudioBriefingPlayer(
                    title = state.lesson.title,
                    script = script,
                    accentColor = eraAccent.primary,
                    accentContainer = eraAccent.container
                )
            }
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
                        fontFamily = PlusJakartaSansFamily,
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

        GradientActionButton(
            text = "Start Chapter",
            gradientStart = eraAccent.gradientStart,
            gradientEnd = eraAccent.gradientEnd,
            gradientColors = eraAccent.gradientColors,
            trailingIcon = Icons.AutoMirrored.Filled.ArrowForward,
            onClick = {
                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                onBeginStory()
            },
            height = 54.dp,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("begin_story_button")
        )
        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
private fun NarrativeBlockView(
    lesson: HistoryLesson,
    enrichment: LessonEnrichment?,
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
    var activeGlossaryEntry by remember(card.id) { mutableStateOf<GlossaryEntry?>(null) }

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

    val openGlossary = activeGlossaryEntry
    if (openGlossary != null) {
        GlossaryGlassSheet(
            entry = openGlossary,
            eraAccent = eraAccent,
            onDismiss = { activeGlossaryEntry = null }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Bespoke animated Canvas visual explainer header (148.dp dark glass)
        LessonVisualExplainerCard(
            lesson = lesson,
            card = card,
            enrichment = enrichment,
            cardIndex = cardIndex,
            eraAccent = eraAccent
        )

        // 2. Main Story Card with Scratch/Essentials ↔ Pro Scholar dual-lens toggle
        InkHairlineCard(
            modifier = Modifier.fillMaxWidth(),
            borderColor = eraAccent.primary.copy(alpha = 0.28f),
            gradientOverlay = eraAccent.softWashBrush(alphaStart = 0.08f, alphaEnd = 0.01f)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = card.chapterLabel.uppercase(),
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 0.6.sp
                            ),
                            color = eraAccent.luminousColor,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(5.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                            repeat(totalCards) { dotIdx ->
                                Box(
                                    modifier = Modifier
                                        .height(4.dp)
                                        .width(if (dotIdx == cardIndex) 20.dp else 6.dp)
                                        .clip(CircleShape)
                                        .background(
                                            if (dotIdx <= cardIndex) eraAccent.luminousColor
                                            else MaterialTheme.colorScheme.outlineVariant
                                        )
                                )
                            }
                        }
                    }
                    KineticDateBadge(
                        dateText = card.dateStamp,
                        accentColor = eraAccent.luminousColor,
                        containerColor = eraAccent.container
                    )
                }

                // Editorial Fraunces serif chapter heading
                KineticHeadline(
                    text = card.heading,
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontFamily = FrauncesDisplayFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 24.sp,
                        lineHeight = 30.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    staggerDelayMs = 28L
                )

                // Compact Scratch (Essentials) / Pro Scholar segmented lens switcher
                DualLensModeSwitcher(
                    isProMode = showProScholarLens,
                    hasProNote = !card.proScholarNote.isNullOrBlank(),
                    eraAccent = eraAccent,
                    onToggleProMode = { showProScholarLens = it }
                )

                // Essentials Mode: Crisp 1-sentence "In Plain English" mental model
                AnimatedVisibility(
                    visible = !showProScholarLens,
                    enter = expandVertically() + fadeIn(),
                    exit = shrinkVertically() + fadeOut()
                ) {
                    InPlainEnglishCallout(card = card, eraAccent = eraAccent)
                }

                // Scannable DM Sans narrative with tappable inline glossary terms
                InteractiveGlossaryNarrativeText(
                    narrative = card.narrative,
                    eraAccent = eraAccent,
                    onGlossaryTermClicked = { entry -> activeGlossaryEntry = entry }
                )

                // Primary Source Quote in refined Playfair Display italic
                val quote = card.primarySourceQuote
                if (quote != null) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = eraAccent.folderStock.copy(alpha = 0.68f),
                        border = BorderStroke(1.dp, eraAccent.luminousColor.copy(alpha = 0.28f))
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Default.FormatQuote,
                                    contentDescription = null,
                                    tint = eraAccent.luminousColor,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "PRIMARY SOURCE",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = JetBrainsMonoFamily,
                                        letterSpacing = 0.7.sp
                                    ),
                                    color = eraAccent.luminousColor,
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
                                        tint = eraAccent.luminousColor
                                    )
                                }
                            }
                            Text(
                                text = "“$quote”",
                                style = MaterialTheme.typography.bodyLarge.copy(
                                    fontFamily = PlayfairDisplayFamily,
                                    fontStyle = FontStyle.Italic,
                                    fontSize = 15.5.sp,
                                    lineHeight = 23.sp
                                ),
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            if (card.primarySourceAuthor != null) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "— ${card.primarySourceAuthor}",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontFamily = PlusJakartaSansFamily
                                    ),
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                // Pro Scholar Lens Panel: Historiography & Mechanism + Global Synchronicity + Notebook
                AnimatedVisibility(
                    visible = showProScholarLens,
                    enter = expandVertically(spring(stiffness = Spring.StiffnessMediumLow)) + fadeIn(),
                    exit = shrinkVertically() + fadeOut()
                ) {
                    val goldBorder = Color(0xFFFDD663)
                    val lavenderAccent = Color(0xFFD7AEFB)

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        val scholarNote = card.proScholarNote
                        if (!scholarNote.isNullOrBlank()) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = ObsidianVoid.copy(alpha = 0.72f),
                                border = BorderStroke(1.1.dp, goldBorder.copy(alpha = 0.55f)),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("pro_scholar_note_panel")
                            ) {
                                Column(
                                    modifier = Modifier.padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = "HISTORIOGRAPHY & MECHANISM",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            letterSpacing = 0.7.sp
                                        ),
                                        color = goldBorder,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = scholarNote,
                                        style = MaterialTheme.typography.bodyMedium.copy(
                                            fontFamily = GoogleSansBodyFamily,
                                            lineHeight = 22.sp
                                        ),
                                        color = Color.White.copy(alpha = 0.92f)
                                    )
                                }
                            }
                        }

                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = ObsidianContainer.copy(alpha = 0.85f),
                            border = BorderStroke(1.dp, lavenderAccent.copy(alpha = 0.40f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Public,
                                        contentDescription = null,
                                        tint = lavenderAccent,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    Text(
                                        text = "GLOBAL SYNCHRONICITY",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontFamily = JetBrainsMonoFamily,
                                            letterSpacing = 0.7.sp
                                        ),
                                        color = lavenderAccent,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Text(
                                    text = card.globalContextNote,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontFamily = GoogleSansBodyFamily,
                                        lineHeight = 21.sp
                                    ),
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
                                Icon(Icons.Default.EditNote, contentDescription = null, tint = eraAccent.luminousColor, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Annotate to Notebook", color = eraAccent.luminousColor)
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

        // 3. Interactive 3D-Flipping Myth vs. Reality Micro-Card (when present on this card)
        val mythPair = card.mythBust
        if (mythPair != null) {
            MythRealityFlipCard(
                cardId = card.id,
                myth = mythPair.first,
                reality = mythPair.second
            )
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
                shape = RoundedCornerShape(14.dp)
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
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Text(
                            text = "“${challenge.excerpt}”",
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontFamily = PlayfairDisplayFamily,
                                fontStyle = FontStyle.Italic,
                                fontSize = 15.5.sp,
                                lineHeight = 23.sp
                            ),
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
                challenge.options.forEachIndexed { idx, opt ->
                    val selected = state.selectedOptionIndex == idx
                    val revealRight = state.isCurrentEvaluated && idx == challenge.correctIndex
                    val showWrongSelected = state.isCurrentEvaluated && selected && idx != challenge.correctIndex
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(role = Role.RadioButton) {
                                haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                onSelectOption(idx)
                            }
                            .testTag("source_opt_$idx"),
                        shape = RoundedCornerShape(12.dp),
                        color = when {
                            revealRight -> MaterialTheme.colorScheme.tertiaryContainer
                            showWrongSelected -> Color(0xFF422124)
                            selected -> eraAccent.container.copy(alpha = 0.65f)
                            else -> MaterialTheme.colorScheme.surface
                        },
                        border = BorderStroke(
                            width = if (selected || revealRight) 1.5.dp else 1.dp,
                            color = when {
                                revealRight -> MaterialTheme.colorScheme.tertiary
                                showWrongSelected -> Color(0xFFF28B82)
                                selected -> eraAccent.primary
                                else -> MaterialTheme.colorScheme.outline
                            }
                        )
                    ) {
                        Text(
                            text = opt,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                fontFamily = GoogleSansBodyFamily,
                                lineHeight = 21.sp
                            ),
                            modifier = Modifier.padding(14.dp)
                        )
                    }
                }
            }
        }

        AnimatedVisibility(visible = state.isCurrentEvaluated) {
            val socraticNudge = if (!state.isCurrentCorrect && challenge is HistoryChallenge.SourceQuestion) {
                val chosenIdx = state.selectedOptionIndex
                chosenIdx?.let { idx ->
                    challenge.distractorNudges[idx]
                        ?: "Why this choice is tempting: it sounds intuitive at first glance, yet it overlooks the concrete material or institutional evidence from this period."
                }
            } else null

            InkHairlineCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = if (state.isCurrentCorrect) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.primaryContainer
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (socraticNudge != null) {
                        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(
                                text = "SOCRATIC NUDGE",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontFamily = JetBrainsMonoFamily,
                                    letterSpacing = 0.7.sp
                                ),
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFFDD663)
                            )
                            Text(
                                text = socraticNudge,
                                style = MaterialTheme.typography.bodySmall.copy(
                                    fontFamily = GoogleSansBodyFamily,
                                    lineHeight = 19.sp
                                ),
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        HorizontalDivider(color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.16f))
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = if (state.isCurrentCorrect) "HISTORIAN'S NOTE" else "EVIDENCE CHECK",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                letterSpacing = 0.7.sp
                            ),
                            fontWeight = FontWeight.Bold,
                            color = if (state.isCurrentCorrect) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = challenge.historianExplanation,
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontFamily = GoogleSansBodyFamily,
                                lineHeight = 19.sp
                            ),
                            color = if (state.isCurrentCorrect) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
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

        // Knowledge Unlocked summary card with 1-sentence core mental model
        val coreMentalModel = state.enrichment?.codexConceptSummary?.takeIf { it.isNotBlank() }
            ?: state.lesson.overviewSummary

        InkHairlineCard(
            modifier = Modifier.fillMaxWidth(),
            containerColor = eraAccent.container.copy(alpha = 0.45f),
            borderColor = eraAccent.luminousColor.copy(alpha = 0.45f)
        ) {
            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "KNOWLEDGE UNLOCKED",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        letterSpacing = 0.7.sp
                    ),
                    color = eraAccent.luminousColor,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = celebration.codexConceptTitle,
                    fontFamily = FrauncesDisplayFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 20.sp,
                    lineHeight = 25.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = coreMentalModel,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontFamily = GoogleSansBodyFamily,
                        lineHeight = 22.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.88f)
                )
                if (celebration.completedProLabs.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Labs completed: ${celebration.completedProLabs.joinToString(" · ")}",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = PlusJakartaSansFamily
                        ),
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
            GradientActionButton(
                text = "Next Chapter · ${nextSequentialLesson.title}",
                gradientStart = nextEraAccent.gradientStart,
                gradientEnd = nextEraAccent.gradientEnd,
                gradientColors = nextEraAccent.gradientColors,
                trailingIcon = Icons.AutoMirrored.Filled.ArrowForward,
                onClick = { onOpenNextLesson(nextSequentialLesson.id) },
                height = 54.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("celebration_binge_next_story")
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

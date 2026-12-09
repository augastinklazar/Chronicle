package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Link
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.model.CausalDominoData
import com.example.model.ConstraintDilemmaData
import com.example.model.ForensicSourceLabData
import com.example.model.ForensicTagType
import com.example.model.LivingLegacyBridge
import com.example.model.RashomonBriefingData
import androidx.compose.foundation.background
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import com.example.ui.components.GradientActionButton
import com.example.ui.components.InkHairlineCard
import com.example.ui.components.multiColorGradientBorder
import com.example.ui.theme.EraAccentPalette
import com.example.ui.theme.LocalChronicleDarkMode
import com.example.ui.theme.lessonBlockPaletteFor
import com.example.viewmodel.LessonSessionUiState

@Composable
fun LivingLegacyBlockView(
    bridge: LivingLegacyBridge,
    eraAccent: EraAccentPalette,
    onContinue: () -> Unit
) {
    val isDark = LocalChronicleDarkMode.current
    val legacyColors = lessonBlockPaletteFor("legacy", eraAccent, isDark)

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
                    colors = legacyColors,
                    width = 1.4.dp,
                    shape = RoundedCornerShape(24.dp),
                    alpha = 0.60f
                ),
            containerColor = MaterialTheme.colorScheme.surface,
            borderColor = Color.Transparent,
            gradientOverlay = Brush.linearGradient(
                legacyColors.mapIndexed { i, c -> c.copy(alpha = if (i == 0) 0.14f else 0.05f) }
            )
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Box(
                    modifier = Modifier
                        .clip(CircleShape)
                        .background(Brush.horizontalGradient(legacyColors))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.Public,
                            contentDescription = null,
                            tint = Color.White,
                            modifier = Modifier.size(14.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "BRIDGE TO TODAY · LIVING LEGACY",
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = bridge.headline,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = bridge.modernConnection,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(16.dp))
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, legacyColors.first().copy(alpha = 0.35f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "SPOT IT IN YOUR LIFE TODAY",
                            style = MaterialTheme.typography.labelSmall,
                            color = legacyColors.first(),
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = bridge.everydayExample,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        GradientActionButton(
            text = "Enter Historical Reasoning Lab",
            gradientStart = legacyColors.first(),
            gradientEnd = legacyColors.last(),
            gradientColors = legacyColors,
            trailingIcon = Icons.AutoMirrored.Filled.ArrowForward,
            onClick = onContinue,
            height = 54.dp,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("living_legacy_continue")
        )
        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
fun CausalDominoBlockView(
    data: CausalDominoData,
    state: LessonSessionUiState,
    eraAccent: EraAccentPalette,
    onToggleItem: (String) -> Unit,
    onSubmit: () -> Unit,
    onRetry: () -> Unit,
    onContinue: () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val cardsById = data.orderedChain.associateBy { it.id }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        InkHairlineCard(
            modifier = Modifier.fillMaxWidth(),
            containerColor = eraAccent.container.copy(alpha = 0.5f),
            borderColor = eraAccent.primary.copy(alpha = 0.45f)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Link, contentDescription = null, tint = eraAccent.primary, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "CAUSAL DOMINO ENGINE · ${data.catalystDate}",
                        style = MaterialTheme.typography.labelSmall,
                        color = eraAccent.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = data.catalystTitle,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "Tap the dominoes in causal order: Structural Precondition -> Immediate Trigger -> Long-Term Ripple.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        state.shuffledOrderIds.forEach { cardId ->
            val card = cardsById[cardId] ?: return@forEach
            val rankIndex = state.selectedOrderIds.indexOf(cardId)
            val isSelected = rankIndex >= 0
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(role = Role.Button) {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onToggleItem(cardId)
                    }
                    .testTag("causal_domino_$cardId"),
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
                        modifier = Modifier.size(34.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = if (isSelected) "${rankIndex + 1}" else "·",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = card.title,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Medium
                        )
                        if (state.isCurrentEvaluated && state.isCurrentCorrect) {
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "${card.role.label}: ${card.explanation}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.tertiary
                            )
                        }
                    }
                }
            }
        }

        AnimatedVisibility(visible = state.isCurrentEvaluated) {
            InkHairlineCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = if (state.isCurrentCorrect) {
                    MaterialTheme.colorScheme.tertiaryContainer
                } else {
                    MaterialTheme.colorScheme.primaryContainer
                },
                borderColor = if (state.isCurrentCorrect) {
                    MaterialTheme.colorScheme.tertiary
                } else {
                    MaterialTheme.colorScheme.primary
                }
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = if (state.isCurrentCorrect) "CAUSAL CHAIN VERIFIED" else "SOCRATIC HINT",
                        style = MaterialTheme.typography.labelMedium,
                        color = if (state.isCurrentCorrect) {
                            MaterialTheme.colorScheme.onTertiaryContainer
                        } else {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        },
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (state.isCurrentCorrect) {
                            data.socraticSynthesis
                        } else {
                            state.socraticMismatchHint ?: "Check which precondition had to exist first."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = if (state.isCurrentCorrect) {
                            MaterialTheme.colorScheme.onTertiaryContainer
                        } else {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(6.dp))

        if (!state.isCurrentEvaluated) {
            Button(
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    onSubmit()
                },
                enabled = state.selectedOrderIds.size == data.orderedChain.size,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("causal_domino_submit"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = eraAccent.primary)
            ) {
                Text("Verify Causal Chain")
            }
        } else if (!state.isCurrentCorrect) {
            OutlinedButton(
                onClick = onRetry,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("causal_domino_retry"),
                shape = RoundedCornerShape(10.dp)
            ) {
                Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(8.dp))
                Text("Re-order Dominoes")
            }
        } else {
            Button(
                onClick = onContinue,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("causal_domino_continue"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
            ) {
                Text("Continue")
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ForensicLabBlockView(
    data: ForensicSourceLabData,
    state: LessonSessionUiState,
    eraAccent: EraAccentPalette,
    onSelectPhrase: (String) -> Unit,
    onApplyTag: (ForensicTagType) -> Unit,
    onContinue: () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val allCorroborated = state.taggedForensicPhrases.size == data.phrases.size

    fun tagHighlightColor(tag: ForensicTagType): Color = when (tag) {
        ForensicTagType.AUTHOR_BIAS -> Color(0xFFC05638)
        ForensicTagType.TARGET_AUDIENCE -> Color(0xFF2D5F8A)
        ForensicTagType.ECONOMIC_MOTIVE -> Color(0xFFB37A21)
        ForensicTagType.FACTUAL_CLAIM -> Color(0xFF3E7052)
    }

    val annotatedExcerpt = buildAnnotatedString {
        val quoted = "“${data.fullExcerpt}”"
        append(quoted)
        data.phrases.forEach { item ->
            val matchStart = data.fullExcerpt.indexOf(item.phrase)
            if (matchStart >= 0) {
                val spanStart = matchStart + 1 // +1 for opening curly quote
                val spanEnd = spanStart + item.phrase.length
                val tagged = state.taggedForensicPhrases[item.id]
                val isActive = state.activeForensicPhraseId == item.id
                when {
                    tagged != null -> {
                        val tint = tagHighlightColor(tagged)
                        addStyle(
                            style = SpanStyle(
                                background = tint.copy(alpha = 0.24f),
                                color = tint,
                                fontWeight = FontWeight.SemiBold,
                                fontStyle = FontStyle.Normal
                            ),
                            start = spanStart,
                            end = spanEnd
                        )
                    }
                    isActive -> {
                        addStyle(
                            style = SpanStyle(
                                background = eraAccent.primary.copy(alpha = 0.16f),
                                color = eraAccent.primary,
                                fontWeight = FontWeight.Medium,
                                textDecoration = TextDecoration.Underline
                            ),
                            start = spanStart,
                            end = spanEnd
                        )
                    }
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        InkHairlineCard(
            modifier = Modifier.fillMaxWidth(),
            containerColor = MaterialTheme.colorScheme.surface,
            borderColor = eraAccent.primary.copy(alpha = 0.45f)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Search, contentDescription = null, tint = eraAccent.primary, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "PRIMARY SOURCE FORENSIC LAB · ${state.taggedForensicPhrases.size}/${data.phrases.size}",
                        style = MaterialTheme.typography.labelSmall,
                        color = eraAccent.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = data.documentTitle,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = data.documentOrigin,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Text(
                        text = annotatedExcerpt,
                        style = MaterialTheme.typography.bodyMedium.copy(fontStyle = FontStyle.Italic),
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier
                            .padding(12.dp)
                            .testTag("forensic_annotated_excerpt")
                    )
                }
                if (state.taggedForensicPhrases.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        state.taggedForensicPhrases.values.distinct().forEach { tag ->
                            val tint = tagHighlightColor(tag)
                            Surface(
                                shape = RoundedCornerShape(4.dp),
                                color = tint.copy(alpha = 0.16f),
                                border = BorderStroke(1.dp, tint.copy(alpha = 0.45f))
                            ) {
                                Text(
                                    text = tag.label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = tint,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                )
                            }
                        }
                    }
                }
            }
        }

        Text(
            text = "1. Select a clause to interrogate:",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        data.phrases.forEach { phrase ->
            val taggedAs = state.taggedForensicPhrases[phrase.id]
            val isActive = state.activeForensicPhraseId == phrase.id
            val isDone = taggedAs != null
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(role = Role.Button) {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelectPhrase(phrase.id)
                    }
                    .testTag("forensic_phrase_${phrase.id}"),
                shape = RoundedCornerShape(8.dp),
                color = when {
                    isDone -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.65f)
                    isActive -> eraAccent.container.copy(alpha = 0.6f)
                    else -> MaterialTheme.colorScheme.surface
                },
                border = BorderStroke(
                    width = if (isActive || isDone) 1.5.dp else 1.dp,
                    color = when {
                        isDone -> MaterialTheme.colorScheme.tertiary
                        isActive -> eraAccent.primary
                        else -> MaterialTheme.colorScheme.outline
                    }
                )
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "“${phrase.phrase}”",
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        if (taggedAs != null) {
                            Spacer(modifier = Modifier.height(3.dp))
                            Text(
                                text = "CORROBORATED · ${taggedAs.label}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.tertiary,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                    if (isDone) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Corroborated",
                            tint = MaterialTheme.colorScheme.tertiary,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        if (!allCorroborated) {
            Text(
                text = "2. Stamp the forensic tag for the selected clause:",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                ForensicTagType.entries.forEach { tag ->
                    FilterChip(
                        selected = false,
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                            onApplyTag(tag)
                        },
                        label = { Text(tag.label) },
                        colors = FilterChipDefaults.filterChipColors(
                            containerColor = MaterialTheme.colorScheme.surface,
                            labelColor = eraAccent.primary
                        ),
                        border = BorderStroke(1.dp, eraAccent.primary.copy(alpha = 0.5f)),
                        modifier = Modifier.testTag("forensic_tag_${tag.name}")
                    )
                }
            }
        }

        if (state.forensicFeedbackNote != null) {
            InkHairlineCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
            ) {
                Text(
                    text = state.forensicFeedbackNote,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(14.dp)
                )
            }
        }

        if (allCorroborated) {
            InkHairlineCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = MaterialTheme.colorScheme.tertiaryContainer,
                borderColor = MaterialTheme.colorScheme.tertiary
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "SOURCE CORROBORATED & SAVED TO CODEX NOTEBOOK",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = data.historianTakeaway,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onTertiaryContainer
                    )
                }
            }
            Button(
                onClick = onContinue,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("forensic_lab_continue"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
            ) {
                Text("Continue")
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
fun ConstraintDilemmaBlockView(
    data: ConstraintDilemmaData,
    state: LessonSessionUiState,
    eraAccent: EraAccentPalette,
    onSelectOption: (String) -> Unit,
    onCommit: () -> Unit,
    onContinue: () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        InkHairlineCard(
            modifier = Modifier.fillMaxWidth(),
            containerColor = eraAccent.container.copy(alpha = 0.45f),
            borderColor = eraAccent.primary.copy(alpha = 0.5f)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.AccountBalance, contentDescription = null, tint = eraAccent.primary, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "YOU ARE THERE · ${data.setting.uppercase()}",
                        style = MaterialTheme.typography.labelSmall,
                        color = eraAccent.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = data.roleTitle,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = data.scenario,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "ACTIVE CONSTRAINTS",
                    style = MaterialTheme.typography.labelSmall,
                    color = eraAccent.secondary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                data.constraints.forEach { constraint ->
                    Text(
                        text = "• $constraint",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        data.options.forEach { option ->
            val selected = state.selectedDilemmaOptionId == option.id
            val showHistoricalBadge = state.dilemmaCommitted && option.matchedHistoricalChoice
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = !state.dilemmaCommitted, role = Role.Button) {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelectOption(option.id)
                    }
                    .testTag("dilemma_option_${option.id}"),
                shape = RoundedCornerShape(10.dp),
                color = when {
                    showHistoricalBadge -> MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.7f)
                    selected -> eraAccent.container.copy(alpha = 0.65f)
                    else -> MaterialTheme.colorScheme.surface
                },
                border = BorderStroke(
                    width = if (selected || showHistoricalBadge) 1.5.dp else 1.dp,
                    color = when {
                        showHistoricalBadge -> MaterialTheme.colorScheme.tertiary
                        selected -> eraAccent.primary
                        else -> MaterialTheme.colorScheme.outline
                    }
                )
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = option.label,
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.weight(1f)
                        )
                        if (showHistoricalBadge) {
                            Text(
                                text = "HISTORICAL PATH",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.tertiary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = option.tradeOffSummary,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    if (state.dilemmaCommitted && (selected || option.matchedHistoricalChoice)) {
                        Spacer(modifier = Modifier.height(8.dp))
                        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = option.consequence,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        if (state.dilemmaCommitted) {
            InkHairlineCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.7f)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = "WHAT ACTUALLY HAPPENED",
                        style = MaterialTheme.typography.labelSmall,
                        color = eraAccent.primary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = data.historicalOutcome,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
            Button(
                onClick = onContinue,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("dilemma_continue"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
            ) {
                Text("Continue")
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
            }
        } else {
            Button(
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                    onCommit()
                },
                enabled = state.selectedDilemmaOptionId != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("dilemma_commit"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = eraAccent.primary)
            ) {
                Text("Commit Historical Decision")
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
    }
}

@Composable
fun RashomonBriefingBlockView(
    data: RashomonBriefingData,
    state: LessonSessionUiState,
    eraAccent: EraAccentPalette,
    onSelectAccount: (Int) -> Unit,
    onSelectOption: (Int) -> Unit,
    onSubmit: () -> Unit,
    onRetry: () -> Unit,
    onContinue: () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    val activeAccount = data.accounts.getOrElse(state.activeRashomonAccountIndex) { data.accounts.first() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        InkHairlineCard(
            modifier = Modifier.fillMaxWidth(),
            containerColor = MaterialTheme.colorScheme.surface,
            borderColor = eraAccent.primary.copy(alpha = 0.45f)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Groups, contentDescription = null, tint = eraAccent.primary, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "RASHOMON PERSPECTIVE SWITCHER · ${data.dateLabel}",
                        style = MaterialTheme.typography.labelSmall,
                        color = eraAccent.primary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = data.eventTitle,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(10.dp))

                // Perspective Switcher pills
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    data.accounts.forEachIndexed { idx, acc ->
                        val isSelected = idx == state.activeRashomonAccountIndex
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clickable(role = Role.Tab) {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    onSelectAccount(idx)
                                }
                                .testTag("rashomon_tab_$idx"),
                            shape = RoundedCornerShape(8.dp),
                            color = if (isSelected) eraAccent.primary else MaterialTheme.colorScheme.surfaceVariant,
                            border = BorderStroke(1.dp, if (isSelected) eraAccent.primary else MaterialTheme.colorScheme.outline)
                        ) {
                            Text(
                                text = acc.speakerRole,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isSelected) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface,
                                maxLines = 2,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = eraAccent.container.copy(alpha = 0.45f),
                    border = BorderStroke(1.dp, eraAccent.primary.copy(alpha = 0.3f))
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "${activeAccount.speakerRole} · ${activeAccount.vantagePoint}",
                            style = MaterialTheme.typography.labelSmall,
                            color = eraAccent.primary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "“${activeAccount.accountText}”",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "FACTUAL CONSENSUS: ${data.factualConsensus}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        Text(
            text = data.valueDivergencePrompt,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onBackground
        )

        data.divergenceOptions.forEachIndexed { idx, opt ->
            val selected = state.selectedOptionIndex == idx
            val showCorrect = state.isCurrentEvaluated && idx == data.correctDivergenceIndex
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(role = Role.RadioButton) {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onSelectOption(idx)
                    }
                    .testTag("rashomon_opt_$idx"),
                shape = RoundedCornerShape(10.dp),
                color = when {
                    showCorrect -> MaterialTheme.colorScheme.tertiaryContainer
                    selected -> eraAccent.container.copy(alpha = 0.65f)
                    else -> MaterialTheme.colorScheme.surface
                },
                border = BorderStroke(
                    width = if (selected || showCorrect) 1.5.dp else 1.dp,
                    color = when {
                        showCorrect -> MaterialTheme.colorScheme.tertiary
                        selected -> eraAccent.primary
                        else -> MaterialTheme.colorScheme.outline
                    }
                )
            ) {
                Text(
                    text = opt,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.padding(14.dp)
                )
            }
        }

        AnimatedVisibility(visible = state.isCurrentEvaluated) {
            InkHairlineCard(
                modifier = Modifier.fillMaxWidth(),
                containerColor = if (state.isCurrentCorrect) MaterialTheme.colorScheme.tertiaryContainer else MaterialTheme.colorScheme.primaryContainer
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = if (state.isCurrentCorrect) "MULTI-PERSPECTIVE SYNTHESIS" else "RE-COMPARE THE ACCOUNTS",
                        style = MaterialTheme.typography.labelSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (state.isCurrentCorrect) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = data.historianSynthesis,
                        style = MaterialTheme.typography.bodySmall,
                        color = if (state.isCurrentCorrect) MaterialTheme.colorScheme.onTertiaryContainer else MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        }

        if (!state.isCurrentEvaluated) {
            Button(
                onClick = onSubmit,
                enabled = state.selectedOptionIndex != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("rashomon_submit"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = eraAccent.primary)
            ) {
                Text("Check Divergence")
            }
        } else if (!state.isCurrentCorrect) {
            OutlinedButton(
                onClick = onRetry,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Try Another Synthesis")
            }
        } else {
            Button(
                onClick = onContinue,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("rashomon_continue"),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.tertiary)
            ) {
                Text("Continue")
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
    }
}

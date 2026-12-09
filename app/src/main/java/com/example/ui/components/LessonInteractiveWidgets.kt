package com.example.ui.components

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Flip
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLinkStyles
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.GlossaryEntry
import com.example.data.curriculum.HistoricalGlossary
import com.example.model.StoryCard
import com.example.ui.theme.EraAccentPalette
import com.example.ui.theme.FrauncesDisplayFamily
import com.example.ui.theme.GoogleSansBodyFamily
import com.example.ui.theme.JetBrainsMonoFamily
import com.example.ui.theme.ObsidianContainer
import com.example.ui.theme.ObsidianContainerHigh
import com.example.ui.theme.ObsidianVoid
import com.example.ui.theme.PlusJakartaSansFamily

/**
 * Compact segmented switcher toggling between beginner-friendly Essentials mode
 * and deep Pro Scholar Lens (historiography, primary-source context & global synchronicity).
 */
@Composable
fun DualLensModeSwitcher(
    isProMode: Boolean,
    hasProNote: Boolean,
    eraAccent: EraAccentPalette,
    onToggleProMode: (Boolean) -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    val goldAccent = Color(0xFFFDD663)

    Surface(
        shape = CircleShape,
        color = ObsidianVoid.copy(alpha = 0.64f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.14f)),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Essentials (Scratch) Pill
            Surface(
                shape = CircleShape,
                color = if (!isProMode) eraAccent.primary.copy(alpha = 0.22f) else Color.Transparent,
                border = if (!isProMode) BorderStroke(1.dp, eraAccent.primary.copy(alpha = 0.55f)) else null,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 40.dp)
                    .clip(CircleShape)
                    .clickable(role = Role.Tab) {
                        if (isProMode) {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onToggleProMode(false)
                        }
                    }
                    .testTag("essentials_lens_tab")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.MenuBook,
                        contentDescription = null,
                        tint = if (!isProMode) eraAccent.luminousColor else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = "Essentials",
                        style = MaterialTheme.typography.labelMedium,
                        fontFamily = PlusJakartaSansFamily,
                        color = if (!isProMode) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = if (!isProMode) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }

            // Pro Scholar Pill (preserves pro_scholar_lens_toggle testTag)
            Surface(
                shape = CircleShape,
                color = if (isProMode) goldAccent.copy(alpha = 0.18f) else Color.Transparent,
                border = if (isProMode) BorderStroke(1.dp, goldAccent.copy(alpha = 0.58f)) else null,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 40.dp)
                    .clip(CircleShape)
                    .clickable(role = Role.Tab) {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onToggleProMode(!isProMode)
                    }
                    .testTag("pro_scholar_lens_toggle")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.AutoAwesome,
                        contentDescription = null,
                        tint = if (isProMode) goldAccent else Color(0xFFD7AEFB),
                        modifier = Modifier.size(15.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (hasProNote) "Pro Scholar" else "Deeper Context",
                        style = MaterialTheme.typography.labelMedium,
                        fontFamily = PlusJakartaSansFamily,
                        color = if (isProMode) goldAccent else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = if (isProMode) FontWeight.Bold else FontWeight.Medium
                    )
                }
            }
        }
    }
}

/**
 * Crisp 1-sentence "In Plain English" mental model callout shown in Essentials mode
 * so complete beginners lock in the core concept before diving into details.
 */
@Composable
fun InPlainEnglishCallout(
    card: StoryCard,
    eraAccent: EraAccentPalette,
    modifier: Modifier = Modifier
) {
    val mentalModel = remember(card.id) {
        card.plainEnglishTakeaway?.takeIf { it.isNotBlank() }
            ?: synthesizePlainEnglishSentence(card)
    }

    Surface(
        shape = RoundedCornerShape(14.dp),
        color = eraAccent.container.copy(alpha = 0.32f),
        border = BorderStroke(1.dp, eraAccent.luminousColor.copy(alpha = 0.28f)),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 13.dp, vertical = 11.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .padding(top = 1.dp)
                    .size(24.dp)
                    .clip(CircleShape)
                    .background(eraAccent.luminousColor.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Lightbulb,
                    contentDescription = null,
                    tint = eraAccent.luminousColor,
                    modifier = Modifier.size(14.dp)
                )
            }
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = "IN PLAIN ENGLISH",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        fontSize = 9.5.sp,
                        letterSpacing = 0.6.sp
                    ),
                    color = eraAccent.luminousColor,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = mentalModel,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontFamily = GoogleSansBodyFamily,
                        fontSize = 13.5.sp,
                        lineHeight = 19.sp
                    ),
                    color = Color.White.copy(alpha = 0.92f)
                )
            }
        }
    }
}

private fun synthesizePlainEnglishSentence(card: StoryCard): String {
    val firstSentence = card.narrative
        .split(Regex("(?<=[.!?])\\s+"))
        .firstOrNull { it.isNotBlank() }
        ?.trim()
        ?: card.heading
    return if (firstSentence.length <= 150) {
        firstSentence
    } else {
        "${card.heading} — ${firstSentence.take(128).substringBeforeLast(' ')}."
    }
}

/**
 * Narrative paragraph rendered in comfortable DM Sans (16.sp / 26.sp line-height) with
 * automatically detected tappable terms from [HistoricalGlossary] using modern [LinkAnnotation.Clickable].
 */
@Composable
fun InteractiveGlossaryNarrativeText(
    narrative: String,
    eraAccent: EraAccentPalette,
    onGlossaryTermClicked: (GlossaryEntry) -> Unit,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    val matches = remember(narrative) { HistoricalGlossary.findMatches(narrative, maxMatches = 5) }
    val highlightColor = eraAccent.luminousColor
    val highlightBg = eraAccent.primary.copy(alpha = 0.14f)

    val annotatedText = remember(narrative, matches, highlightColor) {
        buildAnnotatedString {
            append(narrative)
            matches.forEach { match ->
                addLink(
                    clickable = LinkAnnotation.Clickable(
                        tag = "glossary_${match.entry.term}",
                        styles = TextLinkStyles(
                            style = SpanStyle(
                                color = highlightColor,
                                background = highlightBg,
                                fontWeight = FontWeight.Medium,
                                textDecoration = TextDecoration.Underline
                            )
                        ),
                        linkInteractionListener = {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onGlossaryTermClicked(match.entry)
                        }
                    ),
                    start = match.start,
                    end = match.end
                )
            }
        }
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = annotatedText,
            style = MaterialTheme.typography.bodyLarge.copy(
                fontFamily = GoogleSansBodyFamily,
                fontSize = 16.sp,
                lineHeight = 26.sp
            ),
            color = MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.testTag("story_narrative_text")
        )

        if (matches.isNotEmpty()) {
            Text(
                text = "Tap any underlined term (${matches.take(3).joinToString(" · ") { it.entry.term }}) for an instant glossary card",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFamily = PlusJakartaSansFamily,
                    fontSize = 11.sp
                ),
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.78f)
            )
        }
    }
}

/**
 * Instant dark-glass Glossary ModalBottomSheet showing plain-English definition,
 * historical significance, and era anchor when a learner taps a highlighted term.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GlossaryGlassSheet(
    entry: GlossaryEntry,
    eraAccent: EraAccentPalette,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = ObsidianContainer
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 22.dp)
                .padding(bottom = 30.dp)
                .testTag("glossary_bottom_sheet"),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Surface(
                    shape = CircleShape,
                    color = eraAccent.container.copy(alpha = 0.65f),
                    border = BorderStroke(1.dp, eraAccent.luminousColor.copy(alpha = 0.35f))
                ) {
                    Text(
                        text = entry.eraAnchor,
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontFeatureSettings = "tnum"
                        ),
                        color = eraAccent.luminousColor,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Text(
                    text = "GLOSSARY",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = JetBrainsMonoFamily,
                        letterSpacing = 0.8.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Text(
                text = entry.term,
                fontFamily = FrauncesDisplayFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 26.sp,
                lineHeight = 31.sp,
                color = Color.White
            )

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = ObsidianVoid.copy(alpha = 0.68f),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.12f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(15.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "PLAIN ENGLISH",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontSize = 10.sp
                        ),
                        color = eraAccent.luminousColor,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = entry.plainDefinition,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontFamily = GoogleSansBodyFamily,
                            fontSize = 15.5.sp,
                            lineHeight = 23.sp
                        ),
                        color = Color.White.copy(alpha = 0.94f)
                    )
                }
            }

            Surface(
                shape = RoundedCornerShape(16.dp),
                color = ObsidianContainerHigh.copy(alpha = 0.80f),
                border = BorderStroke(1.dp, eraAccent.primary.copy(alpha = 0.28f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(15.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "WHY IT MATTERS",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontFamily = JetBrainsMonoFamily,
                            fontSize = 10.sp
                        ),
                        color = Color(0xFFFDD663),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = entry.whyItMatters,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontFamily = GoogleSansBodyFamily,
                            lineHeight = 22.sp
                        ),
                        color = Color.White.copy(alpha = 0.88f)
                    )
                }
            }

            Button(
                onClick = onDismiss,
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = eraAccent.luminousColor,
                    contentColor = ObsidianVoid
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
                    .testTag("glossary_close_button")
            ) {
                Text(
                    text = "Got it",
                    style = MaterialTheme.typography.labelLarge,
                    fontFamily = PlusJakartaSansFamily,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

/**
 * Interactive 3D-flipping Myth vs. Reality micro-card anchored inside narrative chapters.
 * Uses graphicsLayer rotationY with 12f camera distance for crisp cardstock flip physics.
 */
@Composable
fun MythRealityFlipCard(
    cardId: String,
    myth: String,
    reality: String,
    modifier: Modifier = Modifier
) {
    val haptic = LocalHapticFeedback.current
    val density = LocalDensity.current.density
    var isFlipped by remember(cardId) { mutableStateOf(false) }

    val rotationY by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 480, easing = FastOutSlowInEasing),
        label = "myth_flip_$cardId"
    )
    val showingBack = rotationY >= 90f

    val coralAccent = Color(0xFFF28B82)
    val emeraldAccent = Color(0xFF6DD58C)
    val activeAccent = if (showingBack) emeraldAccent else coralAccent
    val cardShape = RoundedCornerShape(18.dp)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .graphicsLayer {
                this.rotationY = rotationY
                cameraDistance = 12f * density
            }
            .clip(cardShape)
            .clickable(role = Role.Button) {
                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                isFlipped = !isFlipped
            }
            .testTag("myth_reality_flip_card_$cardId")
    ) {
        Surface(
            shape = cardShape,
            color = ObsidianVoid.copy(alpha = 0.78f),
            border = BorderStroke(
                width = 1.15.dp,
                brush = Brush.linearGradient(
                    listOf(
                        activeAccent.copy(alpha = 0.60f),
                        Color.White.copy(alpha = 0.14f),
                        activeAccent.copy(alpha = 0.28f)
                    )
                )
            ),
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    // Counter-rotate back face so text reads left-to-right cleanly
                    if (showingBack) {
                        this.rotationY = 180f
                    }
                }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            listOf(
                                activeAccent.copy(alpha = 0.14f),
                                Color.Transparent
                            )
                        )
                    )
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = if (showingBack) Icons.Default.Verified else Icons.Default.WarningAmber,
                            contentDescription = null,
                            tint = activeAccent,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (showingBack) "WHAT EVIDENCE SHOWS" else "COMMON MYTH",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = JetBrainsMonoFamily,
                                fontSize = 10.sp,
                                letterSpacing = 0.7.sp
                            ),
                            color = activeAccent,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Flip,
                            contentDescription = "Flip myth card",
                            tint = Color.White.copy(alpha = 0.65f),
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = if (showingBack) "Flip back" else "Tap to flip",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontFamily = PlusJakartaSansFamily,
                                fontSize = 10.5.sp
                            ),
                            color = Color.White.copy(alpha = 0.70f)
                        )
                    }
                }

                HorizontalDivider(color = activeAccent.copy(alpha = 0.22f))

                Text(
                    text = if (showingBack) reality else "“$myth”",
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontFamily = GoogleSansBodyFamily,
                        fontSize = 14.5.sp,
                        lineHeight = 21.sp,
                        fontWeight = if (showingBack) FontWeight.Normal else FontWeight.Medium
                    ),
                    color = Color.White.copy(alpha = 0.94f)
                )
            }
        }
    }
}

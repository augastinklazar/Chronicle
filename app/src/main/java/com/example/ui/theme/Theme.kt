package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.CourseRegistry
import com.example.model.ThemePolarity

@Immutable
data class EraAccentPalette(
    val primary: Color,
    val secondary: Color,
    val gradientStart: Color,
    val gradientMid: Color,
    val gradientEnd: Color,
    val container: Color,
    val onContainer: Color,
    val folderStock: Color,
    val paletteLabel: String
) {
    val gradientColors: List<Color>
        get() = listOf(gradientStart, gradientMid, gradientEnd)

    fun accentBrush(): Brush = Brush.linearGradient(
        colors = listOf(gradientStart, gradientMid, gradientEnd),
        start = Offset.Zero,
        end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
    )

    fun horizontalBrush(): Brush = Brush.horizontalGradient(
        colors = listOf(gradientStart, gradientMid, gradientEnd)
    )

    fun softWashBrush(
        alphaStart: Float = 0.24f,
        alphaMid: Float = 0.14f,
        alphaEnd: Float = 0.06f
    ): Brush = Brush.linearGradient(
        colors = listOf(
            gradientStart.copy(alpha = alphaStart),
            gradientMid.copy(alpha = alphaMid),
            gradientEnd.copy(alpha = alphaEnd)
        )
    )

    fun softWashBrush(alphaStart: Float, alphaEnd: Float): Brush =
        softWashBrush(
            alphaStart = alphaStart,
            alphaMid = ((alphaStart + alphaEnd) * 0.55f),
            alphaEnd = alphaEnd
        )
}

@Immutable
data class ContextualGradientPalette(
    val label: String,
    val primary: Color,
    val onAccent: Color,
    val colors: List<Color>,
    val ambientOrbs: List<Color>,
    val container: Color,
    val onContainer: Color
) {
    fun linearBrush(): Brush = Brush.linearGradient(colors = colors)
    fun horizontalBrush(): Brush = Brush.horizontalGradient(colors = colors)
    fun softWash(alpha: Float = 0.22f): Brush = Brush.linearGradient(
        colors = colors.mapIndexed { idx, c ->
            val factor = when (idx) {
                0 -> alpha
                colors.lastIndex -> alpha * 0.45f
                else -> alpha * 0.72f
            }
            c.copy(alpha = factor)
        }
    )
}

/**
 * Chronicle is exclusively crafted in Premium Google Obsidian Dark mode.
 */
val LocalChronicleDarkMode = compositionLocalOf { true }

/**
 * Rich, dark jewel-tone 3-color gradient palettes per Era:
 * - [primary] & [secondary]: luminous Google Dark pastels (>= 8:1 contrast on obsidian cards).
 * - [gradientStart]/[gradientMid]/[gradientEnd]: deep velvet jewel tones (>= 7.5:1 contrast with white text).
 */
fun eraAccentFor(eraId: String, @Suppress("UNUSED_PARAMETER") isDark: Boolean = true): EraAccentPalette = when (eraId) {
    // Era I (World): Dawn Horizon — Deep Cobalt -> Abyssal Teal -> Burnished Bronze
    "era_1" -> EraAccentPalette(
        primary = Color(0xFF8AB4F8),
        secondary = Color(0xFF5EEAD4),
        gradientStart = Color(0xFF153E8A),
        gradientMid = Color(0xFF0B5C5E),
        gradientEnd = Color(0xFF7A4408),
        container = Color(0xFF10284D),
        onContainer = Color(0xFFE0EEFF),
        folderStock = FolderStockManilaDark,
        paletteLabel = "Dawn Cobalt · Teal · Bronze"
    )

    // Era I (India): Indus & Vedic — Midnight Sapphire -> Indus Teal -> Dark Terracotta
    "ind_era1" -> EraAccentPalette(
        primary = Color(0xFF7DD3FC),
        secondary = Color(0xFFFDBA74),
        gradientStart = Color(0xFF143B7C),
        gradientMid = Color(0xFF0C5E59),
        gradientEnd = Color(0xFF8A3310),
        container = Color(0xFF0D2D4F),
        onContainer = Color(0xFFDCEFFF),
        folderStock = FolderStockManilaDark,
        paletteLabel = "Indus Sapphire · Terracotta"
    )

    // Era II (World): Classical & Axial — Deep Emerald -> Midnight Aegean -> Royal Indigo
    "era_2" -> EraAccentPalette(
        primary = Color(0xFF6EE7B7),
        secondary = Color(0xFF7DD3FC),
        gradientStart = Color(0xFF0A5942),
        gradientMid = Color(0xFF0B527A),
        gradientEnd = Color(0xFF312B85),
        container = Color(0xFF0B3829),
        onContainer = Color(0xFFD1FAE5),
        folderStock = FolderStockSageDark,
        paletteLabel = "Aegean Emerald · Indigo"
    )

    // Era II (India): Maurya & Ashoka — Forest Emerald -> Deep Peacock -> Antique Gold
    "ind_era2" -> EraAccentPalette(
        primary = Color(0xFF6DD58C),
        secondary = Color(0xFFFCD34D),
        gradientStart = Color(0xFF0D5632),
        gradientMid = Color(0xFF0A576E),
        gradientEnd = Color(0xFF7D4A0A),
        container = Color(0xFF0D3821),
        onContainer = Color(0xFFD2F9DF),
        folderStock = FolderStockSageDark,
        paletteLabel = "Maurya Emerald · Gold"
    )

    // Era III (World): Silk Roads — Deep Amber -> Burnt Sienna -> Dark Mulberry
    "era_3" -> EraAccentPalette(
        primary = Color(0xFFFCD34D),
        secondary = Color(0xFFF9A8D4),
        gradientStart = Color(0xFF7E3C06),
        gradientMid = Color(0xFF8F2B18),
        gradientEnd = Color(0xFF7B194D),
        container = Color(0xFF3E2408),
        onContainer = Color(0xFFFFF0C8),
        folderStock = FolderStockApricotDark,
        paletteLabel = "Silk Amber · Mulberry"
    )

    // Era III (India): Chola Seas & Kingdoms — Temple Bronze -> Deep Vermilion -> Abyssal Azure
    "ind_era3" -> EraAccentPalette(
        primary = Color(0xFFFDD663),
        secondary = Color(0xFF7DD3FC),
        gradientStart = Color(0xFF7C3F08),
        gradientMid = Color(0xFF83173A),
        gradientEnd = Color(0xFF0B4D78),
        container = Color(0xFF3D220A),
        onContainer = Color(0xFFFFEFC7),
        folderStock = FolderStockApricotDark,
        paletteLabel = "Chola Bronze · Ocean"
    )

    // Era IV (World): Renaissance & Oceans — Venetian Ruby -> Deep Orchid -> Florentine Gold
    "era_4" -> EraAccentPalette(
        primary = Color(0xFFFDA4AF),
        secondary = Color(0xFFE9D5FF),
        gradientStart = Color(0xFF801831),
        gradientMid = Color(0xFF631B75),
        gradientEnd = Color(0xFF82370D),
        container = Color(0xFF471425),
        onContainer = Color(0xFFFFE4EC),
        folderStock = FolderStockRoseDark,
        paletteLabel = "Venetian Ruby · Orchid"
    )

    // Era IV (India): Sultanate & Mughal — Mughal Ruby -> Imperial Amethyst -> Deep Lapis
    "ind_era4" -> EraAccentPalette(
        primary = Color(0xFFF9A8D4),
        secondary = Color(0xFFC4B5FD),
        gradientStart = Color(0xFF78143B),
        gradientMid = Color(0xFF491F7D),
        gradientEnd = Color(0xFF163780),
        container = Color(0xFF421431),
        onContainer = Color(0xFFFCE7F3),
        folderStock = FolderStockRoseDark,
        paletteLabel = "Mughal Ruby · Lapis"
    )

    // Era V (India): Freedom Struggle & Swaraj — Midnight Indigo -> Deep Saffron -> Forest Emerald
    "ind_era5" -> EraAccentPalette(
        primary = Color(0xFFC4B5FD),
        secondary = Color(0xFF6EE7B7),
        gradientStart = Color(0xFF2E2780),
        gradientMid = Color(0xFF7B4109),
        gradientEnd = Color(0xFF0B593F),
        container = Color(0xFF241B57),
        onContainer = Color(0xFFEDE9FE),
        folderStock = FolderStockSlateDark,
        paletteLabel = "Swaraj Indigo · Saffron"
    )

    // Era VI (India): Constitutional Republic — Chakra Sapphire -> Deep Sky -> Dark Teal
    "ind_era6" -> EraAccentPalette(
        primary = Color(0xFF7FCFFF),
        secondary = Color(0xFF6DD58C),
        gradientStart = Color(0xFF123F85),
        gradientMid = Color(0xFF095478),
        gradientEnd = Color(0xFF0B5E54),
        container = Color(0xFF0B3052),
        onContainer = Color(0xFFD6F0FF),
        folderStock = FolderStockSlateDark,
        paletteLabel = "Republic Sapphire · Teal"
    )

    // Era V (World) / Default: Modern & Orbital — Deep Cobalt -> Abyssal Cyan -> Velvet Violet
    else -> EraAccentPalette(
        primary = Color(0xFF8AB4F8),
        secondary = Color(0xFFC4B5FD),
        gradientStart = Color(0xFF133E87),
        gradientMid = Color(0xFF0A566E),
        gradientEnd = Color(0xFF4A2385),
        container = Color(0xFF102A54),
        onContainer = Color(0xFFDCEBFF),
        folderStock = FolderStockSlateDark,
        paletteLabel = "Orbital Cobalt · Violet"
    )
}

/**
 * Distinct dark jewel-tone multi-color gradient identity for each subject discipline in the Library.
 */
fun topicPaletteFor(topicId: String, @Suppress("UNUSED_PARAMETER") isDark: Boolean = true): ContextualGradientPalette = when (topicId) {
    "history" -> ContextualGradientPalette(
        label = "Cobalt · Teal · Bronze",
        primary = Color(0xFF8AB4F8),
        onAccent = Color.White,
        colors = listOf(Color(0xFF17448F), Color(0xFF0D5E5C), Color(0xFF7F470A)),
        ambientOrbs = listOf(Color(0xFF1D4ED8), Color(0xFF0D9488), Color(0xFFB45309)),
        container = Color(0xFF11284B),
        onContainer = Color(0xFFDCEBFF)
    )
    "philosophy" -> ContextualGradientPalette(
        label = "Indigo · Amethyst · Rose",
        primary = Color(0xFFC4B5FD),
        onAccent = Color.White,
        colors = listOf(Color(0xFF3730A3), Color(0xFF5B21B6), Color(0xFF831843)),
        ambientOrbs = listOf(Color(0xFF4F46E5), Color(0xFF7C3AED), Color(0xFFBE185D)),
        container = Color(0xFF251A4A),
        onContainer = Color(0xFFEDE9FE)
    )
    "economics" -> ContextualGradientPalette(
        label = "Emerald · Cyan · Gold",
        primary = Color(0xFF6EE7B7),
        onAccent = Color.White,
        colors = listOf(Color(0xFF065F46), Color(0xFF0C5A75), Color(0xFF854D0E)),
        ambientOrbs = listOf(Color(0xFF059669), Color(0xFF0284C7), Color(0xFFB45309)),
        container = Color(0xFF0B3328),
        onContainer = Color(0xFFD1FAE5)
    )
    else -> ContextualGradientPalette(
        label = "Sapphire · Cyan · Emerald",
        primary = Color(0xFF7DD3FC),
        onAccent = Color.White,
        colors = listOf(Color(0xFF1E3A8A), Color(0xFF0E5C73), Color(0xFF065F46)),
        ambientOrbs = listOf(Color(0xFF2563EB), Color(0xFF0891B2), Color(0xFF10B981)),
        container = Color(0xFF0E2B4A),
        onContainer = Color(0xFFE0F2FE)
    )
}

/**
 * Deep jewel-tone multi-color palette per live course (World History vs Indian History).
 */
fun coursePaletteFor(courseId: String, @Suppress("UNUSED_PARAMETER") isDark: Boolean = true): ContextualGradientPalette =
    if (courseId == CourseRegistry.COURSE_INDIAN_HISTORY) {
        ContextualGradientPalette(
            label = "Saffron · Ruby · Peacock",
            primary = Color(0xFFFCD34D),
            onAccent = Color.White,
            colors = listOf(Color(0xFF8A3A0A), Color(0xFF831843), Color(0xFF0E5E5C)),
            ambientOrbs = listOf(Color(0xFFC2410C), Color(0xFFBE185D), Color(0xFF0D9488)),
            container = Color(0xFF3B200B),
            onContainer = Color(0xFFFFEDD5)
        )
    } else {
        ContextualGradientPalette(
            label = "Google Cobalt · Ocean · Emerald",
            primary = Color(0xFF8AB4F8),
            onAccent = Color.White,
            colors = listOf(Color(0xFF15438F), Color(0xFF0B5678), Color(0xFF0A5C48)),
            ambientOrbs = listOf(Color(0xFF1A73E8), Color(0xFF0284C7), Color(0xFF059669)),
            container = Color(0xFF0F2B52),
            onContainer = Color(0xFFDCEBFF)
        )
    }

/**
 * Deep obsidian-jewel multi-color palette per feature screen (Chrono-Atlas, Personal Codex, Thesis Seminar).
 */
fun pagePaletteFor(pageKey: String, @Suppress("UNUSED_PARAMETER") isDark: Boolean = true): ContextualGradientPalette = when (pageKey) {
    "timeline" -> ContextualGradientPalette(
        label = "Atlas Midnight · Indigo · Ruby",
        primary = Color(0xFF7DD3FC),
        onAccent = Color.White,
        colors = listOf(Color(0xFF0C4A6E), Color(0xFF3730A3), Color(0xFF881337)),
        ambientOrbs = listOf(Color(0xFF0284C7), Color(0xFF4F46E5), Color(0xFFBE123C)),
        container = Color(0xFF0E2947),
        onContainer = Color(0xFFE0F2FE)
    )
    "codex" -> ContextualGradientPalette(
        label = "Codex Cobalt · Violet · Emerald",
        primary = Color(0xFFA8C7FA),
        onAccent = Color.White,
        colors = listOf(Color(0xFF163D85), Color(0xFF4C1D95), Color(0xFF065F46)),
        ambientOrbs = listOf(Color(0xFF2563EB), Color(0xFF7C3AED), Color(0xFF059669)),
        container = Color(0xFF17254A),
        onContainer = Color(0xFFE0E7FF)
    )
    else -> ContextualGradientPalette(
        label = "Seminar Ruby · Indigo · Bronze",
        primary = Color(0xFFFDA4AF),
        onAccent = Color.White,
        colors = listOf(Color(0xFF881337), Color(0xFF312E81), Color(0xFF78350F)),
        ambientOrbs = listOf(Color(0xFFBE123C), Color(0xFF4338CA), Color(0xFFB45309)),
        container = Color(0xFF3B1426),
        onContainer = Color(0xFFFFE4E6)
    )
}

/**
 * Distinct dark jewel-tone gradients per interactive lesson block type.
 */
fun lessonBlockPaletteFor(
    blockKey: String,
    eraAccent: EraAccentPalette,
    @Suppress("UNUSED_PARAMETER") isDark: Boolean = true
): List<Color> = when (blockKey) {
    "rashomon" -> listOf(Color(0xFF7C3A08), Color(0xFF831843), Color(0xFF1E3A8A))
    "legacy" -> listOf(Color(0xFF0B5C5A), Color(0xFF0C4A6E), Color(0xFF4C1D95))
    "domino" -> listOf(Color(0xFF065F46), Color(0xFF0E5C73), Color(0xFF1E3A8A))
    "forensic" -> listOf(Color(0xFF881337), Color(0xFF4C1D95), Color(0xFF7C3A08))
    "dilemma" -> listOf(Color(0xFF8A3310), Color(0xFF881337), Color(0xFF312E81))
    "celebration" -> listOf(
        Color(0xFF15438F),
        Color(0xFF881337),
        Color(0xFF7C4306),
        Color(0xFF065F46)
    )
    else -> eraAccent.gradientColors
}

private val GoogleDarkColorScheme = darkColorScheme(
    primary = GoogleBlueDark,
    onPrimary = OnGoogleBlueDark,
    primaryContainer = GoogleBlueDarkContainer,
    onPrimaryContainer = OnGoogleBlueDarkContainer,
    secondary = GoogleSkyDark,
    onSecondary = OnGoogleSkyDark,
    secondaryContainer = GoogleSkyDarkContainer,
    onSecondaryContainer = OnGoogleSkyDarkContainer,
    tertiary = GoogleGreenDark,
    onTertiary = OnGoogleGreenDark,
    tertiaryContainer = GoogleGreenDarkContainer,
    onTertiaryContainer = OnGoogleGreenDarkContainer,
    background = GoogleBackgroundDark,
    onBackground = GoogleInkDark,
    surface = GoogleSurfaceDark,
    onSurface = GoogleInkDark,
    surfaceVariant = GoogleSurfaceContainerHighDark,
    onSurfaceVariant = GoogleSubtleInkDark,
    surfaceContainerLowest = Color(0xFF0E1014),
    surfaceContainerLow = GoogleSurfaceContainerLowDark,
    surfaceContainer = GoogleSurfaceContainerDark,
    surfaceContainerHigh = GoogleSurfaceContainerHighDark,
    surfaceContainerHighest = GoogleSurfaceContainerHighestDark,
    outline = GoogleOutlineDark,
    outlineVariant = GoogleOutlineVariantDark
)

val ChronicleShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun ChronicleTheme(
    @Suppress("UNUSED_PARAMETER") polarity: ThemePolarity = ThemePolarity.DARK,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(LocalChronicleDarkMode provides true) {
        MaterialTheme(
            colorScheme = GoogleDarkColorScheme,
            typography = ChronicleTypography,
            shapes = ChronicleShapes,
            content = content
        )
    }
}

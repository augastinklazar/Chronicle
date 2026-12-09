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

/**
 * Four signature editorial dark animated gradient archetypes.
 */
enum class GradientTemplateStyle(
    val displayName: String,
    val swatchColors: List<Color>
) {
    AURORA_SILK(
        displayName = "Aurora Silk",
        swatchColors = listOf(Color(0xFF081516), Color(0xFF1B9661), Color(0xFF86FFF6))
    ),
    COBALT_STIPPLE(
        displayName = "Cobalt Noir",
        swatchColors = listOf(Color(0xFF1A1A22), Color(0xFF5865F2), Color(0xFFD2B7E3))
    ),
    EMBER_RIBBON(
        displayName = "Ember Ribbon",
        swatchColors = listOf(Color(0xFF12383B), Color(0xFF897151), Color(0xFFFA883F))
    ),
    GOOGLE_PRISM(
        displayName = "Google Prism",
        swatchColors = listOf(Color(0xFF4285F4), Color(0xFF1E8E3E), Color(0xFFF9AB00), Color(0xFFD93025))
    )
}

/**
 * User-selectable Atmosphere mode in the Catalog switcher.
 * [AUTO] lets each screen, course, and era express its curated [GradientTemplateStyle].
 */
enum class AtmosphereChoice(
    val label: String,
    val fixedTemplate: GradientTemplateStyle?,
    val swatchColors: List<Color>
) {
    AUTO(
        label = "Auto",
        fixedTemplate = null,
        swatchColors = listOf(Color(0xFF8AB4F8), Color(0xFF6DD58C), Color(0xFFFDD663))
    ),
    AURORA_SILK(
        label = "Aurora Silk",
        fixedTemplate = GradientTemplateStyle.AURORA_SILK,
        swatchColors = GradientTemplateStyle.AURORA_SILK.swatchColors
    ),
    COBALT_STIPPLE(
        label = "Cobalt Noir",
        fixedTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        swatchColors = GradientTemplateStyle.COBALT_STIPPLE.swatchColors
    ),
    EMBER_RIBBON(
        label = "Ember Ribbon",
        fixedTemplate = GradientTemplateStyle.EMBER_RIBBON,
        swatchColors = GradientTemplateStyle.EMBER_RIBBON.swatchColors
    ),
    GOOGLE_PRISM(
        label = "Google Prism",
        fixedTemplate = GradientTemplateStyle.GOOGLE_PRISM,
        swatchColors = GradientTemplateStyle.GOOGLE_PRISM.swatchColors
    );

    fun resolve(fallback: GradientTemplateStyle): GradientTemplateStyle = fixedTemplate ?: fallback
}

@Immutable
data class EraAccentPalette(
    val primary: Color,
    val secondary: Color,
    val gradientStart: Color,
    val gradientMid: Color,
    val gradientEnd: Color,
    val voidColor: Color,
    val midColor: Color,
    val luminousColor: Color,
    val preferredTemplate: GradientTemplateStyle,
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
        alphaStart: Float = 0.22f,
        alphaMid: Float = 0.13f,
        alphaEnd: Float = 0.05f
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
    val voidColor: Color,
    val midColor: Color,
    val luminousColor: Color,
    val preferredTemplate: GradientTemplateStyle,
    val container: Color,
    val onContainer: Color
) {
    fun linearBrush(): Brush = Brush.linearGradient(colors = colors)
    fun horizontalBrush(): Brush = Brush.horizontalGradient(colors = colors)
    fun softWash(alpha: Float = 0.20f): Brush = Brush.linearGradient(
        colors = colors.mapIndexed { idx, c ->
            val factor = when (idx) {
                0 -> alpha
                colors.lastIndex -> alpha * 0.42f
                else -> alpha * 0.70f
            }
            c.copy(alpha = factor)
        }
    )
}

val LocalChronicleDarkMode = compositionLocalOf { true }
val LocalAtmosphereChoice = compositionLocalOf { AtmosphereChoice.AUTO }

/**
 * Curated dark-mode Era palettes mapping each historical era to its shadow void,
 * jewel mid-band, luminous highlight core, and editorial gradient template.
 */
fun eraAccentFor(eraId: String, @Suppress("UNUSED_PARAMETER") isDark: Boolean = true): EraAccentPalette = when (eraId) {
    // Era I (World): Dawn Horizon — Aurora Silk (Abyssal Teal -> Emerald -> Cyan)
    "era_1" -> EraAccentPalette(
        primary = GoogleBlueDark,
        secondary = GoogleGreenDark,
        gradientStart = Color(0xFF0D2847),
        gradientMid = Color(0xFF13695E),
        gradientEnd = Color(0xFF1B5B8A),
        voidColor = Color(0xFF081516),
        midColor = Color(0xFF1B9661),
        luminousColor = Color(0xFF86FFF6),
        preferredTemplate = GradientTemplateStyle.AURORA_SILK,
        container = GoogleBlueDarkContainer,
        onContainer = OnGoogleBlueDarkContainer,
        folderStock = FolderStockManilaDark,
        paletteLabel = "Aurora Silk · Dawn Teal"
    )

    // Era I (India): Indus & Vedic — Ember Ribbon (Petrol -> Ochre -> Terracotta Ember)
    "ind_era1" -> EraAccentPalette(
        primary = GoogleAmberDark,
        secondary = GoogleSkyDark,
        gradientStart = Color(0xFF12383B),
        gradientMid = Color(0xFF7B572E),
        gradientEnd = Color(0xFF9A3E18),
        voidColor = Color(0xFF141B20),
        midColor = Color(0xFF897151),
        luminousColor = Color(0xFFFA883F),
        preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
        container = GoogleAmberDarkContainer,
        onContainer = OnGoogleAmberDarkContainer,
        folderStock = FolderStockApricotDark,
        paletteLabel = "Ember Ribbon · Indus Ochre"
    )

    // Era II (World): Classical & Axial — Cobalt Stipple (Charcoal-Indigo -> Cobalt -> Lilac)
    "era_2" -> EraAccentPalette(
        primary = GoogleSkyDark,
        secondary = GoogleLavenderDark,
        gradientStart = Color(0xFF1C2340),
        gradientMid = Color(0xFF39469B),
        gradientEnd = Color(0xFF5D4B8C),
        voidColor = Color(0xFF1A1A22),
        midColor = Color(0xFF5865F2),
        luminousColor = Color(0xFFD2B7E3),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleSkyDarkContainer,
        onContainer = OnGoogleSkyDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Cobalt Noir · Classical"
    )

    // Era II (India): Maurya & Ashoka — Aurora Silk (Deep Forest -> Emerald -> Dharma Gold)
    "ind_era2" -> EraAccentPalette(
        primary = GoogleGreenDark,
        secondary = GoogleAmberDark,
        gradientStart = Color(0xFF0C3326),
        gradientMid = Color(0xFF156E4C),
        gradientEnd = Color(0xFF7D5012),
        voidColor = Color(0xFF081516),
        midColor = Color(0xFF1B9661),
        luminousColor = Color(0xFFA7F3D0),
        preferredTemplate = GradientTemplateStyle.AURORA_SILK,
        container = GoogleGreenDarkContainer,
        onContainer = OnGoogleGreenDarkContainer,
        folderStock = FolderStockSageDark,
        paletteLabel = "Aurora Silk · Maurya Emerald"
    )

    // Era III (World): Silk Roads — Ember Ribbon (Petrol -> Ochre -> Vermilion Flame)
    "era_3" -> EraAccentPalette(
        primary = GoogleAmberDark,
        secondary = GoogleCoralDark,
        gradientStart = Color(0xFF142E34),
        gradientMid = Color(0xFF8A5A2B),
        gradientEnd = Color(0xFF9C3419),
        voidColor = Color(0xFF141B20),
        midColor = Color(0xFF897151),
        luminousColor = Color(0xFFFA883F),
        preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
        container = GoogleAmberDarkContainer,
        onContainer = OnGoogleAmberDarkContainer,
        folderStock = FolderStockApricotDark,
        paletteLabel = "Ember Ribbon · Silk Road"
    )

    // Era III (India): Chola Seas & Kingdoms — Ember Ribbon (Deep Sea -> Bronze -> Coral)
    "ind_era3" -> EraAccentPalette(
        primary = GoogleAmberDark,
        secondary = GoogleSkyDark,
        gradientStart = Color(0xFF10343B),
        gradientMid = Color(0xFF855628),
        gradientEnd = Color(0xFF9E3622),
        voidColor = Color(0xFF12232B),
        midColor = Color(0xFF897151),
        luminousColor = Color(0xFFFA883F),
        preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
        container = GoogleAmberDarkContainer,
        onContainer = OnGoogleAmberDarkContainer,
        folderStock = FolderStockApricotDark,
        paletteLabel = "Ember Ribbon · Chola Bronze"
    )

    // Era IV (World): Renaissance & Oceans — Ember Ribbon (Venetian Obsidian -> Vermilion -> Gold)
    "era_4" -> EraAccentPalette(
        primary = GoogleCoralDark,
        secondary = GoogleAmberDark,
        gradientStart = Color(0xFF281722),
        gradientMid = Color(0xFF8C2A24),
        gradientEnd = Color(0xFF964B18),
        voidColor = Color(0xFF17131A),
        midColor = Color(0xFFA8422B),
        luminousColor = Color(0xFFFA883F),
        preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
        container = GoogleCoralDarkContainer,
        onContainer = OnGoogleCoralDarkContainer,
        folderStock = FolderStockRoseDark,
        paletteLabel = "Ember Ribbon · Renaissance"
    )

    // Era IV (India): Sultanate & Mughal — Cobalt Stipple (Ruby Indigo -> Amethyst -> Lavender)
    "ind_era4" -> EraAccentPalette(
        primary = GoogleLavenderDark,
        secondary = GoogleCoralDark,
        gradientStart = Color(0xFF241838),
        gradientMid = Color(0xFF632B7A),
        gradientEnd = Color(0xFF8A2B48),
        voidColor = Color(0xFF1A1624),
        midColor = Color(0xFF6D45B8),
        luminousColor = Color(0xFFD2B7E3),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleLavenderDarkContainer,
        onContainer = OnGoogleLavenderDarkContainer,
        folderStock = FolderStockRoseDark,
        paletteLabel = "Cobalt Noir · Mughal Lapis"
    )

    // Era V (India): Swaraj Freedom — Ember Ribbon (Indigo Night -> Saffron -> Emerald)
    "ind_era5" -> EraAccentPalette(
        primary = GoogleLavenderDark,
        secondary = GoogleAmberDark,
        gradientStart = Color(0xFF1C2045),
        gradientMid = Color(0xFF854D14),
        gradientEnd = Color(0xFF125A42),
        voidColor = Color(0xFF141824),
        midColor = Color(0xFF897151),
        luminousColor = Color(0xFFFA883F),
        preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
        container = GoogleLavenderDarkContainer,
        onContainer = OnGoogleLavenderDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Ember Ribbon · Swaraj"
    )

    // Era VI (India): Constitutional Republic — Google Prism
    "ind_era6" -> EraAccentPalette(
        primary = GoogleBlueDark,
        secondary = GoogleGreenDark,
        gradientStart = Color(0xFF132E5C),
        gradientMid = Color(0xFF0E5A70),
        gradientEnd = Color(0xFF105B42),
        voidColor = ObsidianVoid,
        midColor = Color(0xFF4285F4),
        luminousColor = GoogleGreenDark,
        preferredTemplate = GradientTemplateStyle.GOOGLE_PRISM,
        container = GoogleBlueDarkContainer,
        onContainer = OnGoogleBlueDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Google Prism · Republic"
    )

    // Era V (World) / Default: Modern & Orbital — Aurora Silk (Cobalt -> Cyan -> Incandescent Mint)
    else -> EraAccentPalette(
        primary = GoogleBlueDark,
        secondary = GoogleSkyDark,
        gradientStart = Color(0xFF0D254A),
        gradientMid = Color(0xFF0E5E6E),
        gradientEnd = Color(0xFF3E2978),
        voidColor = Color(0xFF081516),
        midColor = Color(0xFF1B9661),
        luminousColor = Color(0xFF86FFF6),
        preferredTemplate = GradientTemplateStyle.AURORA_SILK,
        container = GoogleBlueDarkContainer,
        onContainer = OnGoogleBlueDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Aurora Silk · Orbital"
    )
}

/**
 * Distinct editorial dark palettes & template archetypes for each Library Discipline.
 */
fun topicPaletteFor(topicId: String, @Suppress("UNUSED_PARAMETER") isDark: Boolean = true): ContextualGradientPalette = when (topicId) {
    "history" -> ContextualGradientPalette(
        label = "Aurora Silk · History",
        primary = GoogleBlueDark,
        onAccent = Color.White,
        colors = listOf(Color(0xFF12366E), Color(0xFF146E5A), Color(0xFF1C5E80)),
        ambientOrbs = listOf(Color(0xFF4285F4), Color(0xFF1B9661), Color(0xFF86FFF6)),
        voidColor = Color(0xFF081516),
        midColor = Color(0xFF1B9661),
        luminousColor = Color(0xFF86FFF6),
        preferredTemplate = GradientTemplateStyle.AURORA_SILK,
        container = GoogleBlueDarkContainer,
        onContainer = OnGoogleBlueDarkContainer
    )
    "philosophy" -> ContextualGradientPalette(
        label = "Cobalt Noir · Philosophy",
        primary = GoogleLavenderDark,
        onAccent = Color.White,
        colors = listOf(Color(0xFF23254A), Color(0xFF4A4FB8), Color(0xFF6B4C8C)),
        ambientOrbs = listOf(Color(0xFF37395B), Color(0xFF5865F2), Color(0xFFD2B7E3)),
        voidColor = Color(0xFF1A1A22),
        midColor = Color(0xFF5865F2),
        luminousColor = Color(0xFFD2B7E3),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleLavenderDarkContainer,
        onContainer = OnGoogleLavenderDarkContainer
    )
    "economics" -> ContextualGradientPalette(
        label = "Google Prism · Economics",
        primary = GoogleGreenDark,
        onAccent = Color.White,
        colors = listOf(Color(0xFF0F4C36), Color(0xFF134878), Color(0xFF7D5610)),
        ambientOrbs = listOf(Color(0xFF1E8E3E), Color(0xFF4285F4), Color(0xFFF9AB00)),
        voidColor = ObsidianVoid,
        midColor = Color(0xFF1E8E3E),
        luminousColor = GoogleAmberDark,
        preferredTemplate = GradientTemplateStyle.GOOGLE_PRISM,
        container = GoogleGreenDarkContainer,
        onContainer = OnGoogleGreenDarkContainer
    )
    else -> ContextualGradientPalette(
        label = "Aurora Silk · Science",
        primary = GoogleSkyDark,
        onAccent = Color.White,
        colors = listOf(Color(0xFF0D2D5E), Color(0xFF0E616E), Color(0xFF146E4E)),
        ambientOrbs = listOf(Color(0xFF4285F4), Color(0xFF1DE7A6), Color(0xFF86FFF6)),
        voidColor = Color(0xFF0D1824),
        midColor = Color(0xFF1B9661),
        luminousColor = Color(0xFF86FFF6),
        preferredTemplate = GradientTemplateStyle.AURORA_SILK,
        container = GoogleSkyDarkContainer,
        onContainer = OnGoogleSkyDarkContainer
    )
}

/**
 * Course palettes mapping World History -> AURORA_SILK and Indian History -> EMBER_RIBBON.
 */
fun coursePaletteFor(courseId: String, @Suppress("UNUSED_PARAMETER") isDark: Boolean = true): ContextualGradientPalette =
    if (courseId == CourseRegistry.COURSE_INDIAN_HISTORY) {
        ContextualGradientPalette(
            label = "Ember Ribbon · Indian History",
            primary = GoogleAmberDark,
            onAccent = Color.White,
            colors = listOf(Color(0xFF12383B), Color(0xFF895D34), Color(0xFFB5411D)),
            ambientOrbs = listOf(Color(0xFF12383B), Color(0xFF897151), Color(0xFFFA883F)),
            voidColor = Color(0xFF141B20),
            midColor = Color(0xFF897151),
            luminousColor = Color(0xFFFA883F),
            preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
            container = GoogleAmberDarkContainer,
            onContainer = OnGoogleAmberDarkContainer
        )
    } else {
        ContextualGradientPalette(
            label = "Aurora Silk · World History",
            primary = GoogleBlueDark,
            onAccent = Color.White,
            colors = listOf(Color(0xFF0D2A4A), Color(0xFF156E5B), Color(0xFF16527C)),
            ambientOrbs = listOf(Color(0xFF0D1824), Color(0xFF1B9661), Color(0xFF86FFF6)),
            voidColor = Color(0xFF081516),
            midColor = Color(0xFF1B9661),
            luminousColor = Color(0xFF86FFF6),
            preferredTemplate = GradientTemplateStyle.AURORA_SILK,
            container = GoogleBlueDarkContainer,
            onContainer = OnGoogleBlueDarkContainer
        )
    }

/**
 * Top-level page palettes:
 * - Timeline / Chrono-Atlas -> COBALT_STIPPLE
 * - Archive / Personal Codex -> GOOGLE_PRISM
 * - Socratic Thesis Seminar -> EMBER_RIBBON
 */
fun pagePaletteFor(pageKey: String, @Suppress("UNUSED_PARAMETER") isDark: Boolean = true): ContextualGradientPalette = when (pageKey) {
    "timeline" -> ContextualGradientPalette(
        label = "Cobalt Noir · Chrono-Atlas",
        primary = GoogleSkyDark,
        onAccent = Color.White,
        colors = listOf(Color(0xFF1F223A), Color(0xFF424CA6), Color(0xFF6B5796)),
        ambientOrbs = listOf(Color(0xFF37395B), Color(0xFF5865F2), Color(0xFFD2B7E3)),
        voidColor = Color(0xFF1A1A22),
        midColor = Color(0xFF5865F2),
        luminousColor = Color(0xFFD2B7E3),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleSkyDarkContainer,
        onContainer = OnGoogleSkyDarkContainer
    )
    "codex" -> ContextualGradientPalette(
        label = "Google Prism · Personal Codex",
        primary = GoogleBlueDark,
        onAccent = Color.White,
        colors = listOf(Color(0xFF14356B), Color(0xFF3D267A), Color(0xFF105B3E)),
        ambientOrbs = listOf(Color(0xFF4285F4), Color(0xFF1E8E3E), Color(0xFFF9AB00)),
        voidColor = ObsidianVoid,
        midColor = Color(0xFF4285F4),
        luminousColor = GoogleGreenDark,
        preferredTemplate = GradientTemplateStyle.GOOGLE_PRISM,
        container = GoogleBlueDarkContainer,
        onContainer = OnGoogleBlueDarkContainer
    )
    else -> ContextualGradientPalette(
        label = "Ember Ribbon · Socratic Seminar",
        primary = GoogleCoralDark,
        onAccent = Color.White,
        colors = listOf(Color(0xFF162C33), Color(0xFF804E2A), Color(0xFF9C321C)),
        ambientOrbs = listOf(Color(0xFF12383B), Color(0xFF897151), Color(0xFFFA883F)),
        voidColor = Color(0xFF141B20),
        midColor = Color(0xFF897151),
        luminousColor = Color(0xFFFA883F),
        preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
        container = GoogleCoralDarkContainer,
        onContainer = OnGoogleCoralDarkContainer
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
    "rashomon" -> listOf(Color(0xFF12383B), Color(0xFF895D34), Color(0xFF9E361E))
    "legacy" -> listOf(Color(0xFF0C383A), Color(0xFF156E5A), Color(0xFF39469B))
    "domino" -> listOf(Color(0xFF0E4D36), Color(0xFF125A6E), Color(0xFF1D438A))
    "forensic" -> listOf(Color(0xFF281D3A), Color(0xFF5642A8), Color(0xFF94364E))
    "dilemma" -> listOf(Color(0xFF162C33), Color(0xFF854E22), Color(0xFFA8351D))
    "celebration" -> listOf(
        Color(0xFF133A78),
        Color(0xFF156E52),
        Color(0xFF8C5A10),
        Color(0xFF8E2B24)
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
    background = ObsidianVoid,
    onBackground = GoogleInkDark,
    surface = ObsidianContainerLow,
    onSurface = GoogleInkDark,
    surfaceVariant = ObsidianContainerHigh,
    onSurfaceVariant = GoogleSubtleInkDark,
    surfaceContainerLowest = ObsidianContainerLowest,
    surfaceContainerLow = ObsidianContainerLow,
    surfaceContainer = ObsidianContainer,
    surfaceContainerHigh = ObsidianContainerHigh,
    surfaceContainerHighest = ObsidianContainerHighest,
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
    atmosphere: AtmosphereChoice = AtmosphereChoice.AUTO,
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(
        LocalChronicleDarkMode provides true,
        LocalAtmosphereChoice provides atmosphere
    ) {
        MaterialTheme(
            colorScheme = GoogleDarkColorScheme,
            typography = ChronicleTypography,
            shapes = ChronicleShapes,
            content = content
        )
    }
}

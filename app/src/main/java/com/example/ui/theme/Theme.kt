package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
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

/**
 * Parameterized AGSL shader palette pairing a deep dark void, jewel mid-tone,
 * luminous glow core, and its curated [GradientTemplateStyle].
 */
@Immutable
data class ShaderPaletteSpec(
    val voidColor: Color,
    val midColor: Color,
    val luminousColor: Color,
    val template: GradientTemplateStyle
)

/**
 * Eight Google-harmonized dark editorial palettes ensuring every visible Catalog surface
 * has a distinct chromatic identity, shader mood, and asynchronous motion phase.
 */
object CatalogShaderPalettes {
    val ObsidianSapphire = ShaderPaletteSpec(
        voidColor = Color(0xFF090B12),
        midColor = Color(0xFF1E40AF),
        luminousColor = Color(0xFF8AB4F8),
        template = GradientTemplateStyle.GOOGLE_PRISM
    )
    val ObsidianSapphireCobalt = ShaderPaletteSpec(
        voidColor = Color(0xFF090B12),
        midColor = Color(0xFF1E40AF),
        luminousColor = Color(0xFF8AB4F8),
        template = GradientTemplateStyle.COBALT_STIPPLE
    )
    val AuroraEmerald = ShaderPaletteSpec(
        voidColor = Color(0xFF081516),
        midColor = Color(0xFF1B9661),
        luminousColor = Color(0xFF86FFF6),
        template = GradientTemplateStyle.AURORA_SILK
    )
    val ThermalEmberTeal = ShaderPaletteSpec(
        voidColor = Color(0xFF141B20),
        midColor = Color(0xFFB45309),
        luminousColor = Color(0xFFFA883F),
        template = GradientTemplateStyle.EMBER_RIBBON
    )
    val StippledCobaltLilac = ShaderPaletteSpec(
        voidColor = Color(0xFF161622),
        midColor = Color(0xFF5865F2),
        luminousColor = Color(0xFFD2B7E3),
        template = GradientTemplateStyle.COBALT_STIPPLE
    )
    val ImperialJadeGold = ShaderPaletteSpec(
        voidColor = Color(0xFF0B1714),
        midColor = Color(0xFF0F766E),
        luminousColor = Color(0xFFFDD663),
        template = GradientTemplateStyle.AURORA_SILK
    )
    val ArcticCyanIndigo = ShaderPaletteSpec(
        voidColor = Color(0xFF09131F),
        midColor = Color(0xFF0284C7),
        luminousColor = Color(0xFF7FCFFF),
        template = GradientTemplateStyle.COBALT_STIPPLE
    )
    val VelvetPlumRose = ShaderPaletteSpec(
        voidColor = Color(0xFF1A0E18),
        midColor = Color(0xFF881337),
        luminousColor = Color(0xFFFDA4AF),
        template = GradientTemplateStyle.EMBER_RIBBON
    )
    val MidnightAmethyst = ShaderPaletteSpec(
        voidColor = Color(0xFF110D1F),
        midColor = Color(0xFF5B21B6),
        luminousColor = Color(0xFFD7AEFB),
        template = GradientTemplateStyle.AURORA_SILK
    )
    val VelvetIndigoGold = ShaderPaletteSpec(
        voidColor = Color(0xFF100E22),
        midColor = Color(0xFF4338CA),
        luminousColor = Color(0xFFF3C969),
        template = GradientTemplateStyle.COBALT_STIPPLE
    )
    val ConstitutionalSapphireCrimson = ShaderPaletteSpec(
        voidColor = Color(0xFF140D1E),
        midColor = Color(0xFF881D40),
        luminousColor = Color(0xFF93C5FD),
        template = GradientTemplateStyle.COBALT_STIPPLE
    )
    val RoyalAmethystViolet = ShaderPaletteSpec(
        voidColor = Color(0xFF120C24),
        midColor = Color(0xFF6D28D9),
        luminousColor = Color(0xFFDDD6FE),
        template = GradientTemplateStyle.COBALT_STIPPLE
    )
    val BurnishedBronzeGold = ShaderPaletteSpec(
        voidColor = Color(0xFF1A120B),
        midColor = Color(0xFF9A5B13),
        luminousColor = Color(0xFFF6C26B),
        template = GradientTemplateStyle.EMBER_RIBBON
    )
    val CosmicCyanObsidian = ShaderPaletteSpec(
        voidColor = Color(0xFF07131D),
        midColor = Color(0xFF0E7490),
        luminousColor = Color(0xFF67E8F9),
        template = GradientTemplateStyle.GOOGLE_PRISM
    )
    val LotusEmeraldObsidian = ShaderPaletteSpec(
        voidColor = Color(0xFF071612),
        midColor = Color(0xFF047857),
        luminousColor = Color(0xFFFCD34D),
        template = GradientTemplateStyle.AURORA_SILK
    )

    val allCurated: List<ShaderPaletteSpec> = listOf(
        ObsidianSapphire,
        AuroraEmerald,
        ThermalEmberTeal,
        StippledCobaltLilac,
        ImperialJadeGold,
        ArcticCyanIndigo,
        VelvetPlumRose,
        MidnightAmethyst,
        VelvetIndigoGold,
        ConstitutionalSapphireCrimson,
        RoyalAmethystViolet,
        BurnishedBronzeGold,
        CosmicCyanObsidian,
        LotusEmeraldObsidian
    )
}

@Immutable
data class CatalogSlotAppearance(
    val palette: ShaderPaletteSpec,
    val phaseOffset: Float
)

@Immutable
data class CatalogSessionPalettePlan(
    val header: CatalogSlotAppearance,
    val courseAppearances: Map<String, CatalogSlotAppearance>,
    val topicAppearances: Map<String, CatalogSlotAppearance>
) {
    fun forCourse(courseId: String): CatalogSlotAppearance =
        courseAppearances[courseId] ?: CatalogSlotAppearance(
            palette = when (courseId) {
                CourseRegistry.COURSE_INDIAN_HISTORY -> CatalogShaderPalettes.ThermalEmberTeal
                CourseRegistry.COURSE_INDIAN_POLITY -> CatalogShaderPalettes.VelvetIndigoGold
                CourseRegistry.COURSE_COMPARATIVE_POLITY -> CatalogShaderPalettes.ArcticCyanIndigo
                CourseRegistry.COURSE_CONSTITUTIONAL_THEORY -> CatalogShaderPalettes.VelvetPlumRose
                CourseRegistry.COURSE_GOVERNANCE_GLOBAL -> CatalogShaderPalettes.ImperialJadeGold
                CourseRegistry.COURSE_LOGIC_EPISTEMOLOGY -> CatalogShaderPalettes.RoyalAmethystViolet
                CourseRegistry.COURSE_ETHICS_MORAL -> CatalogShaderPalettes.BurnishedBronzeGold
                CourseRegistry.COURSE_METAPHYSICS_MIND -> CatalogShaderPalettes.CosmicCyanObsidian
                CourseRegistry.COURSE_GLOBAL_PHILOSOPHY -> CatalogShaderPalettes.LotusEmeraldObsidian
                else -> CatalogShaderPalettes.AuroraEmerald
            },
            phaseOffset = 7.3f
        )

    fun forTopic(topicId: String): CatalogSlotAppearance =
        topicAppearances[topicId] ?: CatalogSlotAppearance(
            palette = if (topicId == "polity") {
                CatalogShaderPalettes.VelvetIndigoGold
            } else {
                CatalogShaderPalettes.MidnightAmethyst
            },
            phaseOffset = 29.4f
        )
}

/**
 * Deterministically assigns a strictly non-repeating set of vibe-matched [ShaderPaletteSpec]s
 * and asynchronous motion phase offsets for the current session so no two visible Catalog cards
 * ever share the same gradient or animate in lockstep.
 */
fun selectCatalogSessionPalettes(sessionSeed: Int): CatalogSessionPalettePlan {
    val positiveSeed = sessionSeed and 0x7FFFFFFF
    val used = mutableSetOf<ShaderPaletteSpec>()

    fun pickDistinct(
        pool: List<ShaderPaletteSpec>,
        slotSalt: Int,
        avoidTemplate: GradientTemplateStyle? = null
    ): ShaderPaletteSpec {
        val preferred = pool.filter { it !in used && (avoidTemplate == null || it.template != avoidTemplate) }
        val secondary = pool.filter { it !in used }
        val fallback = CatalogShaderPalettes.allCurated.filter { it !in used }
        val candidates = when {
            preferred.isNotEmpty() -> preferred
            secondary.isNotEmpty() -> secondary
            fallback.isNotEmpty() -> fallback
            else -> pool
        }
        val index = ((positiveSeed + slotSalt * 7) and 0x7FFFFFFF) % candidates.size
        val chosen = candidates[index]
        used.add(chosen)
        return chosen
    }

    // Header: calm Obsidian Sapphire (GOOGLE_PRISM or COBALT_STIPPLE) — never AURORA_SILK
    val headerPool = listOf(
        CatalogShaderPalettes.ObsidianSapphire,
        CatalogShaderPalettes.ObsidianSapphireCobalt
    )
    val headerPalette = pickDistinct(headerPool, slotSalt = 1)

    // World History: iconic cool aurora/amethyst vibe, guaranteed distinct from Header
    val worldPool = listOf(
        CatalogShaderPalettes.AuroraEmerald,
        CatalogShaderPalettes.MidnightAmethyst
    )
    val worldPalette = pickDistinct(worldPool, slotSalt = 2, avoidTemplate = headerPalette.template)

    // Indian History: warm thermal ember ribbon, preserving ImperialJadeGold exclusively for Governance & Global
    val indiaPool = listOf(
        CatalogShaderPalettes.ThermalEmberTeal
    )
    val indiaPalette = pickDistinct(indiaPool, slotSalt = 3, avoidTemplate = worldPalette.template)

    // Indian Polity: distinct Velvet Indigo-Gold or Constitutional Sapphire-Crimson (COBALT_STIPPLE)
    val polityPool = listOf(
        CatalogShaderPalettes.VelvetIndigoGold,
        CatalogShaderPalettes.ConstitutionalSapphireCrimson
    )
    val polityPalette = pickDistinct(polityPool, slotSalt = 4, avoidTemplate = indiaPalette.template)

    // Comparative Political Systems: distinct Arctic Cyan-Indigo (COBALT_STIPPLE), unmistakably distinct from Indian Polity
    val comparativePolityPalette = pickDistinct(
        pool = listOf(CatalogShaderPalettes.ArcticCyanIndigo),
        slotSalt = 6
    )

    // Constitutionalism & Rule of Law: distinct Velvet Plum-Rose (EMBER_RIBBON), visually unmistakable from Indian & Comparative Polity
    val constitutionalTheoryPalette = pickDistinct(
        pool = listOf(CatalogShaderPalettes.VelvetPlumRose),
        slotSalt = 7
    )

    // Governance & Global Institutions: distinct Imperial Jade-Gold (AURORA_SILK), visually unmistakable from all 3 other Polity courses
    val governanceGlobalPalette = pickDistinct(
        pool = listOf(CatalogShaderPalettes.ImperialJadeGold),
        slotSalt = 9
    )

    // Logic, Reason & Epistemology (Philosophy): distinct Royal Amethyst-Violet (COBALT_STIPPLE), guaranteed distinct from all 6 History & Polity courses
    val logicEpistemologyPalette = pickDistinct(
        pool = listOf(CatalogShaderPalettes.RoyalAmethystViolet),
        slotSalt = 10
    )

    // Ethics & Moral Philosophy (Philosophy): distinct Burnished Bronze-Gold (EMBER_RIBBON), guaranteed distinct from all 7 other live courses
    val ethicsMoralPalette = pickDistinct(
        pool = listOf(CatalogShaderPalettes.BurnishedBronzeGold),
        slotSalt = 12
    )

    // Metaphysics, Mind & Reality (Philosophy): distinct Cosmic Cyan-Obsidian (GOOGLE_PRISM), guaranteed distinct from all 8 other live courses
    val metaphysicsMindPalette = pickDistinct(
        pool = listOf(CatalogShaderPalettes.CosmicCyanObsidian),
        slotSalt = 13
    )

    // Global Philosophical Traditions (Philosophy): distinct Lotus Emerald-Saffron Obsidian (AURORA_SILK), guaranteed distinct from all 9 other live courses
    val globalPhilosophyPalette = pickDistinct(
        pool = listOf(CatalogShaderPalettes.LotusEmeraldObsidian),
        slotSalt = 14
    )

    // Discipline cards: vibe-matched pools from the remaining curated palettes
    val philosophyPalette = pickDistinct(
        pool = listOf(
            CatalogShaderPalettes.StippledCobaltLilac,
            CatalogShaderPalettes.MidnightAmethyst,
            CatalogShaderPalettes.RoyalAmethystViolet
        ),
        slotSalt = 5
    )
    val economicsPalette = pickDistinct(
        pool = listOf(
            CatalogShaderPalettes.ImperialJadeGold,
            CatalogShaderPalettes.VelvetPlumRose,
            CatalogShaderPalettes.ThermalEmberTeal
        ),
        slotSalt = 8
    )
    val sciencePalette = pickDistinct(
        pool = listOf(
            CatalogShaderPalettes.ArcticCyanIndigo,
            CatalogShaderPalettes.MidnightAmethyst,
            CatalogShaderPalettes.StippledCobaltLilac
        ),
        slotSalt = 11
    )

    val phaseBase = ((positiveSeed % 17) * 0.73f)
    return CatalogSessionPalettePlan(
        header = CatalogSlotAppearance(headerPalette, phaseOffset = phaseBase + 0.0f),
        courseAppearances = mapOf(
            CourseRegistry.COURSE_WORLD_HISTORY to CatalogSlotAppearance(worldPalette, phaseOffset = phaseBase + 6.8f),
            CourseRegistry.COURSE_INDIAN_HISTORY to CatalogSlotAppearance(indiaPalette, phaseOffset = phaseBase + 15.4f),
            CourseRegistry.COURSE_INDIAN_POLITY to CatalogSlotAppearance(polityPalette, phaseOffset = phaseBase + 21.6f),
            CourseRegistry.COURSE_COMPARATIVE_POLITY to CatalogSlotAppearance(comparativePolityPalette, phaseOffset = phaseBase + 28.9f),
            CourseRegistry.COURSE_CONSTITUTIONAL_THEORY to CatalogSlotAppearance(constitutionalTheoryPalette, phaseOffset = phaseBase + 36.2f),
            CourseRegistry.COURSE_GOVERNANCE_GLOBAL to CatalogSlotAppearance(governanceGlobalPalette, phaseOffset = phaseBase + 43.5f),
            CourseRegistry.COURSE_LOGIC_EPISTEMOLOGY to CatalogSlotAppearance(logicEpistemologyPalette, phaseOffset = phaseBase + 50.8f),
            CourseRegistry.COURSE_ETHICS_MORAL to CatalogSlotAppearance(ethicsMoralPalette, phaseOffset = phaseBase + 58.1f),
            CourseRegistry.COURSE_METAPHYSICS_MIND to CatalogSlotAppearance(metaphysicsMindPalette, phaseOffset = phaseBase + 65.4f),
            CourseRegistry.COURSE_GLOBAL_PHILOSOPHY to CatalogSlotAppearance(globalPhilosophyPalette, phaseOffset = phaseBase + 72.7f)
        ),
        topicAppearances = mapOf(
            "history" to CatalogSlotAppearance(worldPalette, phaseOffset = phaseBase + 6.8f),
            "polity" to CatalogSlotAppearance(polityPalette, phaseOffset = phaseBase + 21.6f),
            "philosophy" to CatalogSlotAppearance(philosophyPalette, phaseOffset = phaseBase + 23.1f),
            "economics" to CatalogSlotAppearance(economicsPalette, phaseOffset = phaseBase + 31.7f),
            "science" to CatalogSlotAppearance(sciencePalette, phaseOffset = phaseBase + 41.3f)
        )
    )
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

    // Module I (Polity): The Constitutional Compact — Velvet Indigo-Gold (COBALT_STIPPLE)
    "pol_mod1" -> EraAccentPalette(
        primary = Color(0xFFF3C969),
        secondary = GoogleSkyDark,
        gradientStart = Color(0xFF141230),
        gradientMid = Color(0xFF4338CA),
        gradientEnd = Color(0xFF7A5618),
        voidColor = Color(0xFF100E22),
        midColor = Color(0xFF4338CA),
        luminousColor = Color(0xFFF3C969),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleSkyDarkContainer,
        onContainer = OnGoogleSkyDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Cobalt Noir · Constitutional Gold"
    )

    // Module II (Polity): Rights, Writs & Conscience — Constitutional Sapphire-Crimson (COBALT_STIPPLE)
    "pol_mod2" -> EraAccentPalette(
        primary = Color(0xFF93C5FD),
        secondary = GoogleCoralDark,
        gradientStart = Color(0xFF171026),
        gradientMid = Color(0xFF881D40),
        gradientEnd = Color(0xFF2B468B),
        voidColor = Color(0xFF140D1E),
        midColor = Color(0xFF881D40),
        luminousColor = Color(0xFF93C5FD),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleLavenderDarkContainer,
        onContainer = OnGoogleLavenderDarkContainer,
        folderStock = FolderStockRoseDark,
        paletteLabel = "Cobalt Noir · Rights & Writs"
    )

    // Module III (Polity): Parliament, Executive & Accountability — Velvet Crimson-Gold (EMBER_RIBBON)
    "pol_mod3" -> EraAccentPalette(
        primary = Color(0xFFF6C26B),
        secondary = Color(0xFFF48FB1),
        gradientStart = Color(0xFF1C0E14),
        gradientMid = Color(0xFF8C2136),
        gradientEnd = Color(0xFF7C4D12),
        voidColor = Color(0xFF180C12),
        midColor = Color(0xFF8C2136),
        luminousColor = Color(0xFFF6C26B),
        preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
        container = GoogleAmberDarkContainer,
        onContainer = OnGoogleAmberDarkContainer,
        folderStock = FolderStockRoseDark,
        paletteLabel = "Velvet Crimson-Gold · Parliament"
    )

    // Module IV (Polity): Courts & The Basic Structure Doctrine — Midnight Amethyst-Sapphire (AURORA_SILK)
    "pol_mod4" -> EraAccentPalette(
        primary = Color(0xFFC4B5FD),
        secondary = Color(0xFF7DD3FC),
        gradientStart = Color(0xFF0E0B24),
        gradientMid = Color(0xFF4C1D95),
        gradientEnd = Color(0xFF1D4ED8),
        voidColor = Color(0xFF0B091D),
        midColor = Color(0xFF5B21B6),
        luminousColor = Color(0xFF93C5FD),
        preferredTemplate = GradientTemplateStyle.AURORA_SILK,
        container = GoogleLavenderDarkContainer,
        onContainer = OnGoogleLavenderDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Midnight Amethyst · Basic Structure"
    )

    // Module V (Polity): Federalism, States & Fiscal Power — Imperial Jade-Gold (AURORA_SILK)
    "pol_mod5" -> EraAccentPalette(
        primary = Color(0xFFF3C969),
        secondary = Color(0xFF5EEAD4),
        gradientStart = Color(0xFF0A1714),
        gradientMid = Color(0xFF0F766E),
        gradientEnd = Color(0xFF8C6214),
        voidColor = Color(0xFF0A1714),
        midColor = Color(0xFF0F766E),
        luminousColor = Color(0xFFF3C969),
        preferredTemplate = GradientTemplateStyle.AURORA_SILK,
        container = GoogleGreenDarkContainer,
        onContainer = OnGoogleGreenDarkContainer,
        folderStock = FolderStockSageDark,
        paletteLabel = "Imperial Jade-Gold · Federalism"
    )

    // Module VI (Polity): Watchdogs & Grassroots Democracy — Obsidian Sapphire-Teal (GOOGLE_PRISM)
    "pol_mod6" -> EraAccentPalette(
        primary = Color(0xFF7DD3FC),
        secondary = GoogleGreenDark,
        gradientStart = Color(0xFF090D18),
        gradientMid = Color(0xFF1D4ED8),
        gradientEnd = Color(0xFF0F766E),
        voidColor = Color(0xFF090B12),
        midColor = Color(0xFF1D4ED8),
        luminousColor = Color(0xFF5EEAD4),
        preferredTemplate = GradientTemplateStyle.GOOGLE_PRISM,
        container = GoogleBlueDarkContainer,
        onContainer = OnGoogleBlueDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Obsidian Prism · Watchdogs & Civic"
    )

    // Module I (Comparative Polity): States, Democracies & Regimes — Arctic Sapphire-Cyan (COBALT_STIPPLE)
    "comp_mod1" -> EraAccentPalette(
        primary = Color(0xFF7FCFFF),
        secondary = Color(0xFF93C5FD),
        gradientStart = Color(0xFF09131F),
        gradientMid = Color(0xFF0284C7),
        gradientEnd = Color(0xFF1E3A8A),
        voidColor = Color(0xFF09131F),
        midColor = Color(0xFF0284C7),
        luminousColor = Color(0xFF7FCFFF),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleSkyDarkContainer,
        onContainer = OnGoogleSkyDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Arctic Sapphire · Regime Architecture"
    )

    // Module II (Comparative Polity): Executives & Electoral Math — Emerald-Bronze (AURORA_SILK)
    "comp_mod2" -> EraAccentPalette(
        primary = Color(0xFF6EE7B7),
        secondary = Color(0xFFF6C26B),
        gradientStart = Color(0xFF091815),
        gradientMid = Color(0xFF0F766E),
        gradientEnd = Color(0xFF8C5B1A),
        voidColor = Color(0xFF091815),
        midColor = Color(0xFF0F766E),
        luminousColor = Color(0xFFF6C26B),
        preferredTemplate = GradientTemplateStyle.AURORA_SILK,
        container = GoogleGreenDarkContainer,
        onContainer = OnGoogleGreenDarkContainer,
        folderStock = FolderStockSageDark,
        paletteLabel = "Emerald-Bronze · Electoral Math"
    )

    // Module III (Comparative Polity): Federalism, Courts & Global Models — Velvet Plum-Rose (EMBER_RIBBON)
    "comp_mod3" -> EraAccentPalette(
        primary = Color(0xFFFDA4AF),
        secondary = Color(0xFFF6C26B),
        gradientStart = Color(0xFF1A0E18),
        gradientMid = Color(0xFF881337),
        gradientEnd = Color(0xFF7C3A1C),
        voidColor = Color(0xFF1A0E18),
        midColor = Color(0xFF881337),
        luminousColor = Color(0xFFFDA4AF),
        preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
        container = GoogleCoralDarkContainer,
        onContainer = OnGoogleCoralDarkContainer,
        folderStock = FolderStockRoseDark,
        paletteLabel = "Velvet Plum-Rose · Courts & Federalism"
    )

    // Module IV (Comparative Polity): Democratic Backsliding & Survival — Midnight Amethyst-Gold (GOOGLE_PRISM)
    "comp_mod4" -> EraAccentPalette(
        primary = Color(0xFFD7AEFB),
        secondary = Color(0xFFF3C969),
        gradientStart = Color(0xFF110D1F),
        gradientMid = Color(0xFF5B21B6),
        gradientEnd = Color(0xFF8A5A12),
        voidColor = Color(0xFF110D1F),
        midColor = Color(0xFF5B21B6),
        luminousColor = Color(0xFFF3C969),
        preferredTemplate = GradientTemplateStyle.GOOGLE_PRISM,
        container = GoogleLavenderDarkContainer,
        onContainer = OnGoogleLavenderDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Midnight Amethyst · Resilience"
    )

    // Module I (Constitutional Theory): Foundations of Restraint — Velvet Plum-Rose (EMBER_RIBBON)
    "cth_mod1" -> EraAccentPalette(
        primary = Color(0xFFFDA4AF),
        secondary = Color(0xFFF3C969),
        gradientStart = Color(0xFF1A0E18),
        gradientMid = Color(0xFF881337),
        gradientEnd = Color(0xFF6B2145),
        voidColor = Color(0xFF1A0E18),
        midColor = Color(0xFF881337),
        luminousColor = Color(0xFFFDA4AF),
        preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
        container = GoogleCoralDarkContainer,
        onContainer = OnGoogleCoralDarkContainer,
        folderStock = FolderStockRoseDark,
        paletteLabel = "Velvet Plum-Rose · Rule of Law"
    )

    // Module II (Constitutional Theory): Interpretation & Rights — Midnight Amethyst-Gold (AURORA_SILK)
    "cth_mod2" -> EraAccentPalette(
        primary = Color(0xFFD7AEFB),
        secondary = Color(0xFFF3C969),
        gradientStart = Color(0xFF110D1F),
        gradientMid = Color(0xFF5B21B6),
        gradientEnd = Color(0xFF7C5616),
        voidColor = Color(0xFF110D1F),
        midColor = Color(0xFF5B21B6),
        luminousColor = Color(0xFFF3C969),
        preferredTemplate = GradientTemplateStyle.AURORA_SILK,
        container = GoogleLavenderDarkContainer,
        onContainer = OnGoogleLavenderDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Midnight Amethyst-Gold · Rights"
    )

    // Module III (Constitutional Theory): Stress Tests of Liberty — Obsidian Crimson-Bronze (EMBER_RIBBON)
    "cth_mod3" -> EraAccentPalette(
        primary = Color(0xFFF6AD7B),
        secondary = Color(0xFFFDA4AF),
        gradientStart = Color(0xFF140C0E),
        gradientMid = Color(0xFF8C1D35),
        gradientEnd = Color(0xFF7C4A1D),
        voidColor = Color(0xFF140C0E),
        midColor = Color(0xFF8C1D35),
        luminousColor = Color(0xFFF6AD7B),
        preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
        container = GoogleAmberDarkContainer,
        onContainer = OnGoogleAmberDarkContainer,
        folderStock = FolderStockRoseDark,
        paletteLabel = "Obsidian Crimson-Bronze · Stress Tests"
    )

    // Module IV (Constitutional Theory): 21st-Century Constitutionalism — Deep Teal-Sapphire (COBALT_STIPPLE)
    "cth_mod4" -> EraAccentPalette(
        primary = Color(0xFF67E8F9),
        secondary = Color(0xFF93C5FD),
        gradientStart = Color(0xFF07151C),
        gradientMid = Color(0xFF0F766E),
        gradientEnd = Color(0xFF1D4ED8),
        voidColor = Color(0xFF07151C),
        midColor = Color(0xFF0F766E),
        luminousColor = Color(0xFF67E8F9),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleSkyDarkContainer,
        onContainer = OnGoogleSkyDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Deep Teal-Sapphire · Digital & Global"
    )

    // Module I (Governance & Global): State Capacity & Policy — Imperial Jade-Gold (AURORA_SILK)
    "gov_mod1" -> EraAccentPalette(
        primary = Color(0xFFFDD663),
        secondary = Color(0xFF5EEAD4),
        gradientStart = Color(0xFF0B1714),
        gradientMid = Color(0xFF0F766E),
        gradientEnd = Color(0xFF8C6214),
        voidColor = Color(0xFF0B1714),
        midColor = Color(0xFF0F766E),
        luminousColor = Color(0xFFFDD663),
        preferredTemplate = GradientTemplateStyle.AURORA_SILK,
        container = GoogleGreenDarkContainer,
        onContainer = OnGoogleGreenDarkContainer,
        folderStock = FolderStockSageDark,
        paletteLabel = "Imperial Jade-Gold · State Capacity"
    )

    // Module II (Governance & Global): Budgets & Accountability — Obsidian Amber-Teal (EMBER_RIBBON)
    "gov_mod2" -> EraAccentPalette(
        primary = Color(0xFFF6C26B),
        secondary = Color(0xFF5EEAD4),
        gradientStart = Color(0xFF0E1A1C),
        gradientMid = Color(0xFF0F766E),
        gradientEnd = Color(0xFFB45309),
        voidColor = Color(0xFF0E1A1C),
        midColor = Color(0xFF0F766E),
        luminousColor = Color(0xFFF6C26B),
        preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
        container = GoogleAmberDarkContainer,
        onContainer = OnGoogleAmberDarkContainer,
        folderStock = FolderStockApricotDark,
        paletteLabel = "Obsidian Amber-Teal · Public Finance"
    )

    // Module III (Governance & Global): Sovereignty & International Law — Diplomatic Sapphire-Obsidian (COBALT_STIPPLE)
    "gov_mod3" -> EraAccentPalette(
        primary = Color(0xFF93C5FD),
        secondary = Color(0xFFCBD5E1),
        gradientStart = Color(0xFF080E1C),
        gradientMid = Color(0xFF1E3A8A),
        gradientEnd = Color(0xFF3B82F6),
        voidColor = Color(0xFF080E1C),
        midColor = Color(0xFF1E40AF),
        luminousColor = Color(0xFFBFDBFE),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleBlueDarkContainer,
        onContainer = OnGoogleBlueDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Diplomatic Sapphire · Global Law"
    )

    // Module IV (Governance & Global): Global Commons & 21st-Century Order — Deep Teal-Emerald Obsidian (GOOGLE_PRISM)
    "gov_mod4" -> EraAccentPalette(
        primary = Color(0xFF5EEAD4),
        secondary = Color(0xFFFCD34D),
        gradientStart = Color(0xFF071618),
        gradientMid = Color(0xFF0D9488),
        gradientEnd = Color(0xFF15803D),
        voidColor = Color(0xFF071618),
        midColor = Color(0xFF0D9488),
        luminousColor = Color(0xFF99F6E4),
        preferredTemplate = GradientTemplateStyle.GOOGLE_PRISM,
        container = GoogleGreenDarkContainer,
        onContainer = OnGoogleGreenDarkContainer,
        folderStock = FolderStockSageDark,
        paletteLabel = "Teal-Emerald Prism · Global Commons"
    )

    // Module I (Logic & Epistemology): Foundations of Logic & Argumentation — Royal Indigo-Amethyst Obsidian (COBALT_STIPPLE)
    "phil_le_mod1" -> EraAccentPalette(
        primary = Color(0xFFDDD6FE),
        secondary = Color(0xFFA78BFA),
        gradientStart = Color(0xFF120C24),
        gradientMid = Color(0xFF6D28D9),
        gradientEnd = Color(0xFF3730A3),
        voidColor = Color(0xFF120C24),
        midColor = Color(0xFF6D28D9),
        luminousColor = Color(0xFFDDD6FE),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleLavenderDarkContainer,
        onContainer = OnGoogleLavenderDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Royal Amethyst · Formal Logic"
    )

    // Module II (Logic & Epistemology): Theories of Knowledge & Skepticism — Twilight Plum-Gold Obsidian (EMBER_RIBBON)
    "phil_le_mod2" -> EraAccentPalette(
        primary = Color(0xFFF3C969),
        secondary = Color(0xFFD8B4FE),
        gradientStart = Color(0xFF181024),
        gradientMid = Color(0xFF5B21B6),
        gradientEnd = Color(0xFF8C5A16),
        voidColor = Color(0xFF181024),
        midColor = Color(0xFF5B21B6),
        luminousColor = Color(0xFFF3C969),
        preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
        container = GoogleLavenderDarkContainer,
        onContainer = OnGoogleLavenderDarkContainer,
        folderStock = FolderStockRoseDark,
        paletteLabel = "Twilight Plum-Gold · Epistemology"
    )

    // Module III (Logic & Epistemology): Philosophy of Science & Indian Pramāṇas — Sapphire-Indigo Obsidian with Saffron-Silver Glow (AURORA_SILK)
    "phil_le_mod3" -> EraAccentPalette(
        primary = Color(0xFFFBBF24),
        secondary = Color(0xFFE2E8F0),
        gradientStart = Color(0xFF0A1026),
        gradientMid = Color(0xFF1E3A8A),
        gradientEnd = Color(0xFF92400E),
        voidColor = Color(0xFF0A1026),
        midColor = Color(0xFF1E3A8A),
        luminousColor = Color(0xFFFDE68A),
        preferredTemplate = GradientTemplateStyle.AURORA_SILK,
        container = GoogleBlueDarkContainer,
        onContainer = OnGoogleBlueDarkContainer,
        folderStock = FolderStockApricotDark,
        paletteLabel = "Sapphire Saffron-Silver · Science & Pramāṇa"
    )

    // Module IV (Logic & Epistemology): Language, Social Epistemology & AI Knowledge — Midnight-Teal Obsidian with Violet-Cyan Glow (GOOGLE_PRISM)
    "phil_le_mod4" -> EraAccentPalette(
        primary = Color(0xFF67E8F9),
        secondary = Color(0xFFC4B5FD),
        gradientStart = Color(0xFF07161C),
        gradientMid = Color(0xFF0E7490),
        gradientEnd = Color(0xFF5B21B6),
        voidColor = Color(0xFF07161C),
        midColor = Color(0xFF0E7490),
        luminousColor = Color(0xFFC4B5FD),
        preferredTemplate = GradientTemplateStyle.GOOGLE_PRISM,
        container = GoogleSkyDarkContainer,
        onContainer = OnGoogleSkyDarkContainer,
        folderStock = FolderStockSageDark,
        paletteLabel = "Midnight-Teal Violet-Cyan · Language & AI"
    )

    // Module I (Ethics & Moral Philosophy): Normative Ethics — Warm Bronze-Amber Obsidian with Burnished Gold Glow (EMBER_RIBBON)
    "phil_eth_mod1" -> EraAccentPalette(
        primary = Color(0xFFF6C26B),
        secondary = Color(0xFFFBBF24),
        gradientStart = Color(0xFF1A120B),
        gradientMid = Color(0xFF9A5B13),
        gradientEnd = Color(0xFF78350F),
        voidColor = Color(0xFF1A120B),
        midColor = Color(0xFF9A5B13),
        luminousColor = Color(0xFFF6C26B),
        preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
        container = GoogleAmberDarkContainer,
        onContainer = OnGoogleAmberDarkContainer,
        folderStock = FolderStockApricotDark,
        paletteLabel = "Burnished Bronze-Gold · Normative Ethics"
    )

    // Module II (Ethics & Moral Philosophy): Metaethics & Moral Psychology — Deep Burgundy-Slate Obsidian with Rose-Amber Glow (COBALT_STIPPLE)
    "phil_eth_mod2" -> EraAccentPalette(
        primary = Color(0xFFFECDD3),
        secondary = Color(0xFFF6AD7B),
        gradientStart = Color(0xFF191018),
        gradientMid = Color(0xFF7F1D3A),
        gradientEnd = Color(0xFF475569),
        voidColor = Color(0xFF191018),
        midColor = Color(0xFF7F1D3A),
        luminousColor = Color(0xFFF6AD7B),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleCoralDarkContainer,
        onContainer = OnGoogleCoralDarkContainer,
        folderStock = FolderStockRoseDark,
        paletteLabel = "Burgundy-Slate Rose-Amber · Metaethics"
    )

    // Module III (Ethics & Moral Philosophy): Global Moral Traditions — Deep Terracotta-Saffron Obsidian with Warm Ochre-Jade Glow (AURORA_SILK)
    "phil_eth_mod3" -> EraAccentPalette(
        primary = Color(0xFFFCD34D),
        secondary = Color(0xFF6EE7B7),
        gradientStart = Color(0xFF1A100C),
        gradientMid = Color(0xFF9A3412),
        gradientEnd = Color(0xFF115E59),
        voidColor = Color(0xFF1A100C),
        midColor = Color(0xFFB45309),
        luminousColor = Color(0xFF6EE7B7),
        preferredTemplate = GradientTemplateStyle.AURORA_SILK,
        container = GoogleAmberDarkContainer,
        onContainer = OnGoogleAmberDarkContainer,
        folderStock = FolderStockApricotDark,
        paletteLabel = "Terracotta-Saffron Ochre-Jade · Global Ethics"
    )

    // Module IV (Ethics & Moral Philosophy): Applied & Frontier Ethics — Deep Slate-Emerald Obsidian with Luminous Amber-Cyan Glow (GOOGLE_PRISM)
    "phil_eth_mod4" -> EraAccentPalette(
        primary = Color(0xFF67E8F9),
        secondary = Color(0xFFFBBF24),
        gradientStart = Color(0xFF0A1418),
        gradientMid = Color(0xFF047857),
        gradientEnd = Color(0xFF0369A1),
        voidColor = Color(0xFF0A1418),
        midColor = Color(0xFF047857),
        luminousColor = Color(0xFFFBBF24),
        preferredTemplate = GradientTemplateStyle.GOOGLE_PRISM,
        container = GoogleGreenDarkContainer,
        onContainer = OnGoogleGreenDarkContainer,
        folderStock = FolderStockSageDark,
        paletteLabel = "Slate-Emerald Amber-Cyan · Frontier Ethics"
    )

    // Module I (Metaphysics, Mind & Reality): Ontology, Being & Identity — Deep Cosmic Cyan-Indigo Obsidian with Luminous Ice-Teal Glow (GOOGLE_PRISM)
    "phil_mm_mod1" -> EraAccentPalette(
        primary = Color(0xFF67E8F9),
        secondary = Color(0xFFA5F3FC),
        gradientStart = Color(0xFF07131D),
        gradientMid = Color(0xFF0E7490),
        gradientEnd = Color(0xFF1E3A8A),
        voidColor = Color(0xFF07131D),
        midColor = Color(0xFF0E7490),
        luminousColor = Color(0xFF67E8F9),
        preferredTemplate = GradientTemplateStyle.GOOGLE_PRISM,
        container = GoogleSkyDarkContainer,
        onContainer = OnGoogleSkyDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Cosmic Cyan-Indigo · Ontology & Identity"
    )

    // Module II (Metaphysics, Mind & Reality): Philosophy of Mind & Consciousness — Deep Abyssal Teal-Violet Obsidian with Electric Turquoise-Orchid Glow (AURORA_SILK)
    "phil_mm_mod2" -> EraAccentPalette(
        primary = Color(0xFF5EEAD4),
        secondary = Color(0xFFE879F9),
        gradientStart = Color(0xFF09141C),
        gradientMid = Color(0xFF0F766E),
        gradientEnd = Color(0xFF581C87),
        voidColor = Color(0xFF09141C),
        midColor = Color(0xFF115E59),
        luminousColor = Color(0xFFE879F9),
        preferredTemplate = GradientTemplateStyle.AURORA_SILK,
        container = GoogleLavenderDarkContainer,
        onContainer = OnGoogleLavenderDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Abyssal Teal-Violet · Mind & Consciousness"
    )

    // Module III (Metaphysics, Mind & Reality): Free Will, Determinism & Agency — Deep Slate-Cobalt Obsidian with Silver-Cyan Glow (COBALT_STIPPLE)
    "phil_mm_mod3" -> EraAccentPalette(
        primary = Color(0xFF93C5FD),
        secondary = Color(0xFF67E8F9),
        gradientStart = Color(0xFF08101C),
        gradientMid = Color(0xFF1E40AF),
        gradientEnd = Color(0xFF0E7490),
        voidColor = Color(0xFF08101C),
        midColor = Color(0xFF1D4ED8),
        luminousColor = Color(0xFFBAE6FD),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleBlueDarkContainer,
        onContainer = OnGoogleBlueDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Slate-Cobalt Silver-Cyan · Free Will & Agency"
    )

    // Module IV (Metaphysics, Mind & Reality): Phenomenology, Existentialism & Meaning — Deep Charcoal-Plum Obsidian with Warm Ember-Violet Glow (EMBER_RIBBON)
    "phil_mm_mod4" -> EraAccentPalette(
        primary = Color(0xFFFDBA74),
        secondary = Color(0xFFC4B5FD),
        gradientStart = Color(0xFF160E18),
        gradientMid = Color(0xFF6B21A8),
        gradientEnd = Color(0xFF9A3412),
        voidColor = Color(0xFF160E18),
        midColor = Color(0xFF7E22CE),
        luminousColor = Color(0xFFFDBA74),
        preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
        container = GoogleLavenderDarkContainer,
        onContainer = OnGoogleLavenderDarkContainer,
        folderStock = FolderStockApricotDark,
        paletteLabel = "Charcoal-Plum Ember-Violet · Existential Meaning"
    )

    // Module I (Global Philosophical Traditions): Classical Indian Darśanas — Deep Emerald-Saffron Obsidian with Luminous Lotus-Gold Glow (AURORA_SILK)
    "phil_gp_mod1" -> EraAccentPalette(
        primary = Color(0xFFFCD34D),
        secondary = Color(0xFF34D399),
        gradientStart = Color(0xFF071612),
        gradientMid = Color(0xFF047857),
        gradientEnd = Color(0xFF92400E),
        voidColor = Color(0xFF071612),
        midColor = Color(0xFF065F46),
        luminousColor = Color(0xFFFCD34D),
        preferredTemplate = GradientTemplateStyle.AURORA_SILK,
        container = GoogleGreenDarkContainer,
        onContainer = OnGoogleGreenDarkContainer,
        folderStock = FolderStockSageDark,
        paletteLabel = "Emerald-Saffron Lotus-Gold · Indian Darśanas"
    )

    // Module II (Global Philosophical Traditions): East Asian Philosophy — Deep Jade-Ink Obsidian with Misty Celadon-Amber Glow (GOOGLE_PRISM)
    "phil_gp_mod2" -> EraAccentPalette(
        primary = Color(0xFF6EE7B7),
        secondary = Color(0xFFFDE68A),
        gradientStart = Color(0xFF0A1414),
        gradientMid = Color(0xFF0F766E),
        gradientEnd = Color(0xFF1E3A3A),
        voidColor = Color(0xFF0A1414),
        midColor = Color(0xFF115E59),
        luminousColor = Color(0xFF99F6E4),
        preferredTemplate = GradientTemplateStyle.GOOGLE_PRISM,
        container = GoogleSkyDarkContainer,
        onContainer = OnGoogleSkyDarkContainer,
        folderStock = FolderStockSlateDark,
        paletteLabel = "Jade-Ink Celadon-Amber · East Asian Thought"
    )

    // Module III (Global Philosophical Traditions): Islamic, Arabic & Persian Falsafa — Deep Lapis-Gold Obsidian with Luminous Desert-Amber Glow (COBALT_STIPPLE)
    "phil_gp_mod3" -> EraAccentPalette(
        primary = Color(0xFFFBBF24),
        secondary = Color(0xFF60A5FA),
        gradientStart = Color(0xFF090E1C),
        gradientMid = Color(0xFF1E3A8A),
        gradientEnd = Color(0xFF92400E),
        voidColor = Color(0xFF090E1C),
        midColor = Color(0xFF1D4ED8),
        luminousColor = Color(0xFFFDE68A),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleBlueDarkContainer,
        onContainer = OnGoogleBlueDarkContainer,
        folderStock = FolderStockApricotDark,
        paletteLabel = "Lapis-Gold Desert-Amber · Islamic Falsafa"
    )

    // Module IV (Global Philosophical Traditions): African, Latin American & Indigenous Philosophies — Deep Ochre-Emerald Obsidian with Warm Terracotta-Jade Glow (EMBER_RIBBON)
    "phil_gp_mod4" -> EraAccentPalette(
        primary = Color(0xFFFB923C),
        secondary = Color(0xFF34D399),
        gradientStart = Color(0xFF140D09),
        gradientMid = Color(0xFF9A3412),
        gradientEnd = Color(0xFF065F46),
        voidColor = Color(0xFF140D09),
        midColor = Color(0xFFB45309),
        luminousColor = Color(0xFFFDBA74),
        preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
        container = GoogleGreenDarkContainer,
        onContainer = OnGoogleGreenDarkContainer,
        folderStock = FolderStockSageDark,
        paletteLabel = "Ochre-Emerald Terracotta-Jade · World Philosophy"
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
    "polity" -> ContextualGradientPalette(
        label = "Cobalt Noir · Polity",
        primary = Color(0xFFF3C969),
        onAccent = Color.White,
        colors = listOf(Color(0xFF100E22), Color(0xFF4338CA), Color(0xFF7A5618)),
        ambientOrbs = listOf(Color(0xFF100E22), Color(0xFF4338CA), Color(0xFFF3C969)),
        voidColor = Color(0xFF100E22),
        midColor = Color(0xFF4338CA),
        luminousColor = Color(0xFFF3C969),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleSkyDarkContainer,
        onContainer = OnGoogleSkyDarkContainer
    )
    "philosophy" -> ContextualGradientPalette(
        label = "Cobalt Noir · Philosophy",
        primary = Color(0xFFD2B7E3),
        onAccent = Color.White,
        colors = listOf(Color(0xFF161622), Color(0xFF5865F2), Color(0xFFD2B7E3)),
        ambientOrbs = listOf(Color(0xFF161622), Color(0xFF5865F2), Color(0xFFD2B7E3)),
        voidColor = Color(0xFF161622),
        midColor = Color(0xFF5865F2),
        luminousColor = Color(0xFFD2B7E3),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleLavenderDarkContainer,
        onContainer = OnGoogleLavenderDarkContainer
    )
    "economics" -> ContextualGradientPalette(
        label = "Imperial Jade · Economics",
        primary = Color(0xFFFDD663),
        onAccent = Color.White,
        colors = listOf(Color(0xFF0B1714), Color(0xFF0F766E), Color(0xFFFDD663)),
        ambientOrbs = listOf(Color(0xFF0B1714), Color(0xFF0F766E), Color(0xFFFDD663)),
        voidColor = Color(0xFF0B1714),
        midColor = Color(0xFF0F766E),
        luminousColor = Color(0xFFFDD663),
        preferredTemplate = GradientTemplateStyle.AURORA_SILK,
        container = GoogleGreenDarkContainer,
        onContainer = OnGoogleGreenDarkContainer
    )
    else -> ContextualGradientPalette(
        label = "Arctic Cyan · Science",
        primary = Color(0xFF7FCFFF),
        onAccent = Color.White,
        colors = listOf(Color(0xFF09131F), Color(0xFF0284C7), Color(0xFF7FCFFF)),
        ambientOrbs = listOf(Color(0xFF09131F), Color(0xFF0284C7), Color(0xFF7FCFFF)),
        voidColor = Color(0xFF09131F),
        midColor = Color(0xFF0284C7),
        luminousColor = Color(0xFF7FCFFF),
        preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
        container = GoogleSkyDarkContainer,
        onContainer = OnGoogleSkyDarkContainer
    )
}

/**
 * Course palettes mapping World History -> AURORA_SILK, Indian History -> EMBER_RIBBON,
 * and Indian Polity -> COBALT_STIPPLE (Velvet Indigo-Gold).
 */
fun coursePaletteFor(courseId: String, @Suppress("UNUSED_PARAMETER") isDark: Boolean = true): ContextualGradientPalette =
    when (courseId) {
        CourseRegistry.COURSE_INDIAN_HISTORY -> ContextualGradientPalette(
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
        CourseRegistry.COURSE_INDIAN_POLITY -> ContextualGradientPalette(
            label = "Cobalt Noir · Indian Polity",
            primary = Color(0xFFF3C969),
            onAccent = Color.White,
            colors = listOf(Color(0xFF141230), Color(0xFF4338CA), Color(0xFF7A5618)),
            ambientOrbs = listOf(Color(0xFF100E22), Color(0xFF4338CA), Color(0xFFF3C969)),
            voidColor = Color(0xFF100E22),
            midColor = Color(0xFF4338CA),
            luminousColor = Color(0xFFF3C969),
            preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
            container = GoogleSkyDarkContainer,
            onContainer = OnGoogleSkyDarkContainer
        )
        CourseRegistry.COURSE_COMPARATIVE_POLITY -> ContextualGradientPalette(
            label = "Arctic Cyan · Comparative Systems",
            primary = Color(0xFF7FCFFF),
            onAccent = Color.White,
            colors = listOf(Color(0xFF09131F), Color(0xFF0284C7), Color(0xFF1E3A8A)),
            ambientOrbs = listOf(Color(0xFF09131F), Color(0xFF0284C7), Color(0xFF7FCFFF)),
            voidColor = Color(0xFF09131F),
            midColor = Color(0xFF0284C7),
            luminousColor = Color(0xFF7FCFFF),
            preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
            container = GoogleSkyDarkContainer,
            onContainer = OnGoogleSkyDarkContainer
        )
        CourseRegistry.COURSE_CONSTITUTIONAL_THEORY -> ContextualGradientPalette(
            label = "Velvet Plum-Rose · Constitutionalism",
            primary = Color(0xFFFDA4AF),
            onAccent = Color.White,
            colors = listOf(Color(0xFF1A0E18), Color(0xFF881337), Color(0xFF6B2145)),
            ambientOrbs = listOf(Color(0xFF1A0E18), Color(0xFF881337), Color(0xFFFDA4AF)),
            voidColor = Color(0xFF1A0E18),
            midColor = Color(0xFF881337),
            luminousColor = Color(0xFFFDA4AF),
            preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
            container = GoogleCoralDarkContainer,
            onContainer = OnGoogleCoralDarkContainer
        )
        CourseRegistry.COURSE_GOVERNANCE_GLOBAL -> ContextualGradientPalette(
            label = "Imperial Jade-Gold · Governance & Global",
            primary = Color(0xFFFDD663),
            onAccent = Color.White,
            colors = listOf(Color(0xFF0B1714), Color(0xFF0F766E), Color(0xFF8C6214)),
            ambientOrbs = listOf(Color(0xFF0B1714), Color(0xFF0F766E), Color(0xFFFDD663)),
            voidColor = Color(0xFF0B1714),
            midColor = Color(0xFF0F766E),
            luminousColor = Color(0xFFFDD663),
            preferredTemplate = GradientTemplateStyle.AURORA_SILK,
            container = GoogleGreenDarkContainer,
            onContainer = OnGoogleGreenDarkContainer
        )
        CourseRegistry.COURSE_LOGIC_EPISTEMOLOGY -> ContextualGradientPalette(
            label = "Royal Amethyst · Logic & Epistemology",
            primary = Color(0xFFDDD6FE),
            onAccent = Color.White,
            colors = listOf(Color(0xFF120C24), Color(0xFF6D28D9), Color(0xFF3730A3)),
            ambientOrbs = listOf(Color(0xFF120C24), Color(0xFF6D28D9), Color(0xFFDDD6FE)),
            voidColor = Color(0xFF120C24),
            midColor = Color(0xFF6D28D9),
            luminousColor = Color(0xFFDDD6FE),
            preferredTemplate = GradientTemplateStyle.COBALT_STIPPLE,
            container = GoogleLavenderDarkContainer,
            onContainer = OnGoogleLavenderDarkContainer
        )
        CourseRegistry.COURSE_ETHICS_MORAL -> ContextualGradientPalette(
            label = "Burnished Bronze-Gold · Ethics & Moral Philosophy",
            primary = Color(0xFFF6C26B),
            onAccent = Color.White,
            colors = listOf(Color(0xFF1A120B), Color(0xFF9A5B13), Color(0xFF78350F)),
            ambientOrbs = listOf(Color(0xFF1A120B), Color(0xFF9A5B13), Color(0xFFF6C26B)),
            voidColor = Color(0xFF1A120B),
            midColor = Color(0xFF9A5B13),
            luminousColor = Color(0xFFF6C26B),
            preferredTemplate = GradientTemplateStyle.EMBER_RIBBON,
            container = GoogleAmberDarkContainer,
            onContainer = OnGoogleAmberDarkContainer
        )
        CourseRegistry.COURSE_METAPHYSICS_MIND -> ContextualGradientPalette(
            label = "Cosmic Cyan-Indigo · Metaphysics & Mind",
            primary = Color(0xFF67E8F9),
            onAccent = Color.White,
            colors = listOf(Color(0xFF07131D), Color(0xFF0E7490), Color(0xFF1E3A8A)),
            ambientOrbs = listOf(Color(0xFF07131D), Color(0xFF0E7490), Color(0xFF67E8F9)),
            voidColor = Color(0xFF07131D),
            midColor = Color(0xFF0E7490),
            luminousColor = Color(0xFF67E8F9),
            preferredTemplate = GradientTemplateStyle.GOOGLE_PRISM,
            container = GoogleSkyDarkContainer,
            onContainer = OnGoogleSkyDarkContainer
        )
        CourseRegistry.COURSE_GLOBAL_PHILOSOPHY -> ContextualGradientPalette(
            label = "Emerald-Saffron Lotus-Gold · Global Philosophy",
            primary = Color(0xFFFCD34D),
            onAccent = Color.White,
            colors = listOf(Color(0xFF071612), Color(0xFF047857), Color(0xFF92400E)),
            ambientOrbs = listOf(Color(0xFF071612), Color(0xFF047857), Color(0xFFFCD34D)),
            voidColor = Color(0xFF071612),
            midColor = Color(0xFF047857),
            luminousColor = Color(0xFFFCD34D),
            preferredTemplate = GradientTemplateStyle.AURORA_SILK,
            container = GoogleGreenDarkContainer,
            onContainer = OnGoogleGreenDarkContainer
        )
        else -> ContextualGradientPalette(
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
    val context = LocalContext.current
    val reducedMotion = remember(context) { context.isSystemReducedMotion() }
    CompositionLocalProvider(
        LocalChronicleDarkMode provides true,
        LocalAtmosphereChoice provides atmosphere,
        LocalReducedMotion provides reducedMotion
    ) {
        MaterialTheme(
            colorScheme = GoogleDarkColorScheme,
            typography = ChronicleTypography,
            shapes = ChronicleShapes,
            content = content
        )
    }
}

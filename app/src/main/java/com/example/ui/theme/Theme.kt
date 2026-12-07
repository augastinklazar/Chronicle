package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.model.ThemePolarity

@Immutable
data class EraAccentPalette(
    val primary: Color,
    val secondary: Color,
    val container: Color,
    val onContainer: Color,
    val paletteLabel: String
)

val LocalChronicleDarkMode = compositionLocalOf { false }

fun eraAccentFor(eraId: String, isDark: Boolean): EraAccentPalette = when (eraId) {
    "era_1" -> if (isDark) {
        EraAccentPalette(
            primary = Color(0xFFE07452),
            secondary = Color(0xFF7FA6DB),
            container = Color(0xFF3E2219),
            onContainer = Color(0xFFFFDBD0),
            paletteLabel = "Terracotta & Lapis"
        )
    } else {
        EraAccentPalette(
            primary = Color(0xFFB64B2C),
            secondary = Color(0xFF2B4F81),
            container = Color(0xFFF6E2DA),
            onContainer = Color(0xFF4F1D0E),
            paletteLabel = "Terracotta & Lapis"
        )
    }
    "era_2" -> if (isDark) {
        EraAccentPalette(
            primary = Color(0xFFC57AAA),
            secondary = Color(0xFFC9A052),
            container = Color(0xFF3A1E31),
            onContainer = Color(0xFFF8D8EC),
            paletteLabel = "Tyrian & Marble"
        )
    } else {
        EraAccentPalette(
            primary = Color(0xFF75335E),
            secondary = Color(0xFF9A7434),
            container = Color(0xFFF0E0EA),
            onContainer = Color(0xFF3F1431),
            paletteLabel = "Tyrian & Marble"
        )
    }
    "era_3" -> if (isDark) {
        EraAccentPalette(
            primary = Color(0xFF7C98D9),
            secondary = Color(0xFFD6AE5C),
            container = Color(0xFF1F2A42),
            onContainer = Color(0xFFD9E4FF),
            paletteLabel = "Indigo & Gold"
        )
    } else {
        EraAccentPalette(
            primary = Color(0xFF2B3F72),
            secondary = Color(0xFFA67C2E),
            container = Color(0xFFE0E6F5),
            onContainer = Color(0xFF152347),
            paletteLabel = "Indigo & Gold"
        )
    }
    "era_4" -> if (isDark) {
        EraAccentPalette(
            primary = Color(0xFF6DA2C9),
            secondary = Color(0xFFE06362),
            container = Color(0xFF1B3040),
            onContainer = Color(0xFFD2EAFA),
            paletteLabel = "Prussian & Crimson"
        )
    } else {
        EraAccentPalette(
            primary = Color(0xFF1E4663),
            secondary = Color(0xFFA62C2B),
            container = Color(0xFFDCE8F0),
            onContainer = Color(0xFF102A3D),
            paletteLabel = "Prussian & Crimson"
        )
    }
    else -> if (isDark) {
        EraAccentPalette(
            primary = Color(0xFF65B8B5),
            secondary = LuminousVermilion,
            container = Color(0xFF1A3635),
            onContainer = Color(0xFFCFF2F0),
            paletteLabel = "Orbital Teal & Ink"
        )
    } else {
        EraAccentPalette(
            primary = Color(0xFF1F6361),
            secondary = VermilionSeal,
            container = Color(0xFFD9ECEB),
            onContainer = Color(0xFF0E3837),
            paletteLabel = "Orbital Teal & Ink"
        )
    }
}

private val DaylightParchmentScheme = lightColorScheme(
    primary = VermilionSeal,
    onPrimary = WarmFolioSurface,
    primaryContainer = VermilionContainerLight,
    onPrimaryContainer = OnVermilionContainerLight,
    secondary = AntiqueBronze,
    onSecondary = WarmFolioSurface,
    secondaryContainer = BronzeContainerLight,
    onSecondaryContainer = OnBronzeContainerLight,
    tertiary = ArchivalSage,
    onTertiary = WarmFolioSurface,
    tertiaryContainer = SageContainerLight,
    onTertiaryContainer = OnSageContainerLight,
    background = VellumPaper,
    onBackground = SumiCarbonInk,
    surface = WarmFolioSurface,
    onSurface = SumiCarbonInk,
    surfaceVariant = StoneWashVariant,
    onSurfaceVariant = GraphiteNote,
    outline = InkHairlineLight,
    outlineVariant = InkHairlineSubtleLight
)

private val NocturneCharcoalScheme = darkColorScheme(
    primary = LuminousVermilion,
    onPrimary = MatteSumi,
    primaryContainer = VermilionContainerDark,
    onPrimaryContainer = OnVermilionContainerDark,
    secondary = BurnishedOchre,
    onSecondary = MatteSumi,
    secondaryContainer = BronzeContainerDark,
    onSecondaryContainer = OnBronzeContainerDark,
    tertiary = MutedMoss,
    onTertiary = MatteSumi,
    tertiaryContainer = SageContainerDark,
    onTertiaryContainer = OnSageContainerDark,
    background = MatteSumi,
    onBackground = RawIvoryInk,
    surface = SmokedAshSurface,
    onSurface = RawIvoryInk,
    surfaceVariant = WeatheredSlateVariant,
    onSurfaceVariant = WarmPewter,
    outline = ChalkHairlineDark,
    outlineVariant = ChalkHairlineSubtleDark
)

val ChronicleShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(6.dp),
    medium = RoundedCornerShape(10.dp),
    large = RoundedCornerShape(14.dp),
    extraLarge = RoundedCornerShape(20.dp)
)

@Composable
fun ChronicleTheme(
    polarity: ThemePolarity = ThemePolarity.SYSTEM,
    content: @Composable () -> Unit
) {
    val useDark = when (polarity) {
        ThemePolarity.LIGHT -> false
        ThemePolarity.DARK -> true
        ThemePolarity.SYSTEM -> isSystemInDarkTheme()
    }
    val colorScheme = if (useDark) NocturneCharcoalScheme else DaylightParchmentScheme

    CompositionLocalProvider(LocalChronicleDarkMode provides useDark) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = ChronicleTypography,
            shapes = ChronicleShapes,
            content = content
        )
    }
}

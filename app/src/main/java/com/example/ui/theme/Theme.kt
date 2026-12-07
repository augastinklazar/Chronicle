package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.model.ThemePolarity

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

    MaterialTheme(
        colorScheme = colorScheme,
        typography = ChronicleTypography,
        shapes = ChronicleShapes,
        content = content
    )
}

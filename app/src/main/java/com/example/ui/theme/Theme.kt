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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.model.ThemePolarity

@Immutable
data class EraAccentPalette(
    val primary: Color,
    val secondary: Color,
    val gradientStart: Color,
    val gradientEnd: Color,
    val container: Color,
    val onContainer: Color,
    val folderStock: Color,
    val paletteLabel: String
) {
    fun accentBrush(): Brush = Brush.linearGradient(listOf(gradientStart, gradientEnd))

    fun softWashBrush(alphaStart: Float = 0.14f, alphaEnd: Float = 0.03f): Brush =
        Brush.linearGradient(
            listOf(
                gradientStart.copy(alpha = alphaStart),
                gradientEnd.copy(alpha = alphaEnd)
            )
        )
}

val LocalChronicleDarkMode = compositionLocalOf { false }

fun eraAccentFor(eraId: String, isDark: Boolean): EraAccentPalette = when (eraId) {
    "era_1" -> if (isDark) {
        EraAccentPalette(
            primary = Color(0xFFE37454),
            secondary = Color(0xFFFA9B3A),
            gradientStart = Color(0xFFD66444),
            gradientEnd = Color(0xFFF29A3E),
            container = Color(0xFF3E2219),
            onContainer = Color(0xFFFFDFD5),
            folderStock = FolderStockApricotDark,
            paletteLabel = "Terracotta & Clay"
        )
    } else {
        EraAccentPalette(
            primary = Color(0xFFBC4F33),
            secondary = Color(0xFFDF852A),
            gradientStart = Color(0xFFBC4F33),
            gradientEnd = Color(0xFFE68934),
            container = Color(0xFFF9E2D9),
            onContainer = Color(0xFF4D190B),
            folderStock = FolderStockApricot,
            paletteLabel = "Terracotta & Clay"
        )
    }
    "era_2" -> if (isDark) {
        EraAccentPalette(
            primary = Color(0xFF83B891),
            secondary = Color(0xFFFA9B3A),
            gradientStart = Color(0xFF5A946E),
            gradientEnd = Color(0xFF86B89A),
            container = Color(0xFF1D3425),
            onContainer = Color(0xFFD2F0DA),
            folderStock = FolderStockSageDark,
            paletteLabel = "Botanical Olive"
        )
    } else {
        EraAccentPalette(
            primary = Color(0xFF3B634A),
            secondary = Color(0xFFC47A2B),
            gradientStart = Color(0xFF375F46),
            gradientEnd = Color(0xFF5A8465),
            container = Color(0xFFDAEBE0),
            onContainer = Color(0xFF12321E),
            folderStock = FolderStockSage,
            paletteLabel = "Botanical Olive"
        )
    }
    "era_3" -> if (isDark) {
        EraAccentPalette(
            primary = Color(0xFFFA9B3A),
            secondary = Color(0xFFD7B779),
            gradientStart = Color(0xFFE8872A),
            gradientEnd = Color(0xFFF6B45A),
            container = Color(0xFF3F2B13),
            onContainer = Color(0xFFFFE5C7),
            folderStock = FolderStockManilaDark,
            paletteLabel = "Marigold & Sand"
        )
    } else {
        EraAccentPalette(
            primary = Color(0xFFD8791E),
            secondary = Color(0xFF2D3539),
            gradientStart = Color(0xFFD8791E),
            gradientEnd = Color(0xFFF49C38),
            container = Color(0xFFFCE9D1),
            onContainer = Color(0xFF4D2804),
            folderStock = FolderStockManila,
            paletteLabel = "Marigold & Sand"
        )
    }
    "era_4" -> if (isDark) {
        EraAccentPalette(
            primary = Color(0xFFE08C99),
            secondary = Color(0xFFFA9B3A),
            gradientStart = Color(0xFFC96E7E),
            gradientEnd = Color(0xFFE69676),
            container = Color(0xFF3D2228),
            onContainer = Color(0xFFFFDDE3),
            folderStock = FolderStockRoseDark,
            paletteLabel = "Rose Folio & Ink"
        )
    } else {
        EraAccentPalette(
            primary = Color(0xFF9C4654),
            secondary = Color(0xFFD8791E),
            gradientStart = Color(0xFF9C4654),
            gradientEnd = Color(0xFFC96857),
            container = Color(0xFFF6DFE3),
            onContainer = Color(0xFF481620),
            folderStock = FolderStockRose,
            paletteLabel = "Rose Folio & Ink"
        )
    }
    else -> if (isDark) {
        EraAccentPalette(
            primary = Color(0xFF7FB5C9),
            secondary = Color(0xFFFA9B3A),
            gradientStart = Color(0xFF4E89A1),
            gradientEnd = Color(0xFF83B8C8),
            container = Color(0xFF19303A),
            onContainer = Color(0xFFD2ECF5),
            folderStock = FolderStockSlateDark,
            paletteLabel = "Exhibition Slate"
        )
    } else {
        EraAccentPalette(
            primary = Color(0xFF2B4C59),
            secondary = Color(0xFFDF852A),
            gradientStart = Color(0xFF254552),
            gradientEnd = Color(0xFF447182),
            container = Color(0xFFD9E7EC),
            onContainer = Color(0xFF102832),
            folderStock = FolderStockSlate,
            paletteLabel = "Exhibition Slate"
        )
    }
}

private val ExhibitionCreamScheme = lightColorScheme(
    primary = TerracottaClay,
    onPrimary = RagPaperSurface,
    primaryContainer = TerracottaContainerLight,
    onPrimaryContainer = OnTerracottaContainerLight,
    secondary = ExhibitionMarigold,
    onSecondary = DeepExhibitionCharcoal,
    secondaryContainer = MarigoldContainerLight,
    onSecondaryContainer = OnMarigoldContainerLight,
    tertiary = BotanicalOlive,
    onTertiary = RagPaperSurface,
    tertiaryContainer = BotanicalContainerLight,
    onTertiaryContainer = OnBotanicalContainerLight,
    background = ArchivalCreamCanvas,
    onBackground = DeepExhibitionCharcoal,
    surface = RagPaperSurface,
    onSurface = DeepExhibitionCharcoal,
    surfaceVariant = ManilaFolderVariant,
    onSurfaceVariant = MutedGraphiteSlate,
    outline = ExhibitionHairlineLight,
    outlineVariant = ExhibitionHairlineSubtleLight
)

private val ShowroomObsidianScheme = darkColorScheme(
    primary = LuminousMarigold,
    onPrimary = ShowroomObsidian,
    primaryContainer = MarigoldContainerDark,
    onPrimaryContainer = OnMarigoldContainerDark,
    secondary = WarmClayTerracotta,
    onSecondary = ShowroomObsidian,
    secondaryContainer = TerracottaContainerDark,
    onSecondaryContainer = OnTerracottaContainerDark,
    tertiary = PaleBotanicalSage,
    onTertiary = ShowroomObsidian,
    tertiaryContainer = BotanicalContainerDark,
    onTertiaryContainer = OnBotanicalContainerDark,
    background = ShowroomObsidian,
    onBackground = WarmCreamInk,
    surface = GalleryCharcoalSurface,
    onSurface = WarmCreamInk,
    surfaceVariant = UmberSlateVariant,
    onSurfaceVariant = WarmSandNote,
    outline = ExhibitionHairlineDark,
    outlineVariant = ExhibitionHairlineSubtleDark
)

val ChronicleShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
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
    val colorScheme = if (useDark) ShowroomObsidianScheme else ExhibitionCreamScheme

    CompositionLocalProvider(LocalChronicleDarkMode provides useDark) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = ChronicleTypography,
            shapes = ChronicleShapes,
            content = content
        )
    }
}

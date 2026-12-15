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
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.data.model.AppLanguage
import com.example.data.model.PlaceCategory
import com.example.data.model.ThemeMode

private val YatraLightColors = lightColorScheme(
    primary = OceanTealPrimary,
    onPrimary = Color.White,
    primaryContainer = LightPrimaryContainer,
    onPrimaryContainer = LightOnPrimaryContainer,
    secondary = HimalayanTeal,
    onSecondary = Color.White,
    secondaryContainer = LightSecondaryContainer,
    onSecondaryContainer = LightOnSecondaryContainer,
    tertiary = MarigoldSaffron,
    onTertiary = Color.White,
    tertiaryContainer = SaffronSoftLight,
    onTertiaryContainer = Color(0xFF452400),
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = LightOnSurfaceVariant,
    outline = LightOutline
)

private val YatraDarkColors = darkColorScheme(
    primary = DarkPrimary,
    onPrimary = DarkOnPrimary,
    primaryContainer = DarkPrimaryContainer,
    onPrimaryContainer = DarkOnPrimaryContainer,
    secondary = DarkSecondary,
    onSecondary = DarkOnSecondary,
    secondaryContainer = DarkSecondaryContainer,
    onSecondaryContainer = DarkOnSecondaryContainer,
    tertiary = WarmGoldAccent,
    onTertiary = Color(0xFF3E2200),
    tertiaryContainer = SaffronSoftDark,
    onTertiaryContainer = Color(0xFFFFDEA8),
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline
)

private val YatraShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp)
)

@Immutable
data class YatraExtendedColors(
    val heroGradient: Brush,
    val accentGradient: Brush,
    val mapOcean: Color,
    val mapLand: Color,
    val mapBorder: Color,
    val heartColor: Color,
    val isDark: Boolean
)

val LocalYatraColors = staticCompositionLocalOf {
    YatraExtendedColors(
        heroGradient = Brush.linearGradient(listOf(DeepOceanStart, OceanTealPrimary, EmeraldEnd)),
        accentGradient = Brush.horizontalGradient(listOf(OceanTealPrimary, HimalayanTeal)),
        mapOcean = MapOceanLight,
        mapLand = MapLandLight,
        mapBorder = MapBorderLight,
        heartColor = FavoriteHeartRed,
        isDark = false
    )
}

fun categoryColor(category: PlaceCategory): Color = when (category) {
    PlaceCategory.NATIONAL_PARKS -> CategoryParkGreen
    PlaceCategory.RELIGIOUS_PLACES -> CategoryReligiousSaffron
    PlaceCategory.HILL_STATIONS -> CategoryHillIndigo
    PlaceCategory.BEACHES -> CategoryBeachCyan
    PlaceCategory.HISTORICAL_MONUMENTS -> CategoryMonumentTerracotta
    PlaceCategory.WATERFALLS -> CategoryWaterfallAzure
    PlaceCategory.MUSEUMS -> CategoryMuseumPlum
}

@Composable
fun YatraDarshanTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    language: AppLanguage = AppLanguage.ENGLISH,
    content: @Composable () -> Unit
) {
    val isDark = when (themeMode) {
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
    }

    val colorScheme = if (isDark) YatraDarkColors else YatraLightColors
    val extendedColors = if (isDark) {
        YatraExtendedColors(
            heroGradient = Brush.linearGradient(
                listOf(Color(0xFF042D38), Color(0xFF084B59), Color(0xFF0C6B5C))
            ),
            accentGradient = Brush.horizontalGradient(
                listOf(Color(0xFF0D7C8C), Color(0xFF129A81))
            ),
            mapOcean = MapOceanDark,
            mapLand = MapLandDark,
            mapBorder = MapBorderDark,
            heartColor = FavoriteHeartRed,
            isDark = true
        )
    } else {
        YatraExtendedColors(
            heroGradient = Brush.linearGradient(
                listOf(DeepOceanStart, OceanTealPrimary, EmeraldEnd)
            ),
            accentGradient = Brush.horizontalGradient(
                listOf(OceanTealPrimary, HimalayanTeal)
            ),
            mapOcean = MapOceanLight,
            mapLand = MapLandLight,
            mapBorder = MapBorderLight,
            heartColor = FavoriteHeartRed,
            isDark = false
        )
    }

    CompositionLocalProvider(LocalYatraColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = yatraTypography(language),
            shapes = YatraShapes,
            content = content
        )
    }
}

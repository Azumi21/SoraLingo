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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class SoraExtendedColors(
    val streakGold: Color,
    val streakGoldContainer: Color,
    val onStreakGoldContainer: Color,
    val success: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,
)

val LocalSoraColors = staticCompositionLocalOf {
    SoraExtendedColors(
        streakGold = HoneyGold,
        streakGoldContainer = HoneyGoldContainer,
        onStreakGoldContainer = HoneyGoldOnContainer,
        success = MatchaSuccess,
        successContainer = MatchaSuccessContainer,
        onSuccessContainer = MatchaOnSuccessContainer,
    )
}

private val LightColorScheme = lightColorScheme(
    primary = SagePrimary,
    onPrimary = SageOnPrimary,
    primaryContainer = SagePrimaryContainer,
    onPrimaryContainer = SageOnPrimaryContainer,
    secondary = SakuraSecondary,
    onSecondary = SakuraOnSecondary,
    secondaryContainer = SakuraSecondaryContainer,
    onSecondaryContainer = SakuraOnSecondaryContainer,
    tertiary = HanbokTertiary,
    onTertiary = HanbokOnTertiary,
    tertiaryContainer = HanbokTertiaryContainer,
    onTertiaryContainer = HanbokOnTertiaryContainer,
    background = MistBackground,
    onBackground = InkOnBackground,
    surface = AlabasterSurface,
    onSurface = InkOnBackground,
    surfaceVariant = SoftStoneVariant,
    onSurfaceVariant = SlateOnSurfaceVariant,
    outline = SoftOutline,
    outlineVariant = SoftOutlineVariant,
    error = TerracottaError,
    onError = Color.White,
    errorContainer = TerracottaErrorContainer,
    onErrorContainer = TerracottaOnErrorContainer,
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkSagePrimary,
    onPrimary = DarkSageOnPrimary,
    primaryContainer = DarkSagePrimaryContainer,
    onPrimaryContainer = DarkSageOnPrimaryContainer,
    secondary = DarkSakuraSecondary,
    onSecondary = DarkSakuraOnSecondary,
    secondaryContainer = DarkSakuraSecondaryContainer,
    onSecondaryContainer = DarkSakuraOnSecondaryContainer,
    tertiary = DarkHanbokTertiary,
    onTertiary = DarkHanbokOnTertiary,
    tertiaryContainer = DarkHanbokTertiaryContainer,
    onTertiaryContainer = DarkHanbokOnTertiaryContainer,
    background = DarkForestBackground,
    onBackground = DarkOnBackground,
    surface = DarkForestSurface,
    onSurface = DarkOnBackground,
    surfaceVariant = DarkForestSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    error = Color(0xFFE98880),
    onError = Color(0xFF491310),
    errorContainer = Color(0xFF5E201D),
    onErrorContainer = Color(0xFFFCDAD7),
)

private val SoraShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp),
)

@Composable
fun SoraLingoTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) {
        SoraExtendedColors(
            streakGold = DarkHoneyGold,
            streakGoldContainer = DarkHoneyGoldContainer,
            onStreakGoldContainer = DarkHoneyGoldOnContainer,
            success = DarkMatchaSuccess,
            successContainer = DarkMatchaSuccessContainer,
            onSuccessContainer = DarkMatchaOnSuccessContainer,
        )
    } else {
        SoraExtendedColors(
            streakGold = HoneyGold,
            streakGoldContainer = HoneyGoldContainer,
            onStreakGoldContainer = HoneyGoldOnContainer,
            success = MatchaSuccess,
            successContainer = MatchaSuccessContainer,
            onSuccessContainer = MatchaOnSuccessContainer,
        )
    }

    CompositionLocalProvider(LocalSoraColors provides extendedColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = SoraTypography,
            shapes = SoraShapes,
            content = content,
        )
    }
}

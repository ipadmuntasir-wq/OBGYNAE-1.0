package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = TealPrimaryDark,
    onPrimary = OnTealPrimaryDark,
    primaryContainer = TealContainerDark,
    onPrimaryContainer = OnTealContainerDark,
    secondary = CoralSecondaryDark,
    onSecondary = OnCoralSecondaryDark,
    secondaryContainer = CoralContainerDark,
    onSecondaryContainer = OnCoralContainerDark,
    tertiary = AmberTertiaryDark,
    onTertiary = OnAmberTertiaryDark,
    tertiaryContainer = AmberContainerDark,
    onTertiaryContainer = OnAmberContainerDark,
    background = CharcoalBackgroundDark,
    onBackground = OnCharcoalBackgroundDark,
    surface = SlateSurfaceDark,
    onSurface = OnSlateSurfaceDark,
    surfaceVariant = SlateVariantDark,
    onSurfaceVariant = OnSlateVariantDark,
    outline = OutlineDark,
    outlineVariant = OutlineSubtleDark,
    error = CoralSecondaryDark,
    onError = OnCoralSecondaryDark,
    errorContainer = CoralContainerDark,
    onErrorContainer = OnCoralContainerDark
)

private val LightColorScheme = lightColorScheme(
    primary = TealPrimary,
    onPrimary = OnTealPrimary,
    primaryContainer = TealContainer,
    onPrimaryContainer = OnTealContainer,
    secondary = CoralSecondary,
    onSecondary = OnCoralSecondary,
    secondaryContainer = CoralContainer,
    onSecondaryContainer = OnCoralContainer,
    tertiary = AmberTertiary,
    onTertiary = OnAmberTertiary,
    tertiaryContainer = AmberContainer,
    onTertiaryContainer = OnAmberContainer,
    background = IvoryBackground,
    onBackground = OnIvoryBackground,
    surface = AlabasterSurface,
    onSurface = OnAlabasterSurface,
    surfaceVariant = LinenSurfaceVariant,
    onSurfaceVariant = OnLinenSurfaceVariant,
    outline = OutlineWarm,
    outlineVariant = OutlineSubtle,
    error = CoralSecondary,
    onError = OnCoralSecondary,
    errorContainer = CoralContainer,
    onErrorContainer = OnCoralContainer
)

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

data class SemanticColors(
    val success: Color,
    val successContainer: Color,
    val gynaeAccent: Color,
    val gynaeContainer: Color,
    val obsAccent: Color,
    val obsContainer: Color
)

@Composable
fun rememberSemanticColors(darkTheme: Boolean = isSystemInDarkTheme()): SemanticColors {
    return if (darkTheme) {
        SemanticColors(
            success = EmeraldSuccessDark,
            successContainer = EmeraldSuccessContainerDark,
            gynaeAccent = GynaePlumDark,
            gynaeContainer = GynaePlumContainerDark,
            obsAccent = ObsTealDark,
            obsContainer = ObsTealContainerDark
        )
    } else {
        SemanticColors(
            success = EmeraldSuccess,
            successContainer = EmeraldSuccessContainer,
            gynaeAccent = GynaePlum,
            gynaeContainer = GynaePlumContainer,
            obsAccent = ObsTeal,
            obsContainer = ObsTealContainer
        )
    }
}

@Composable
fun ObsGynVivaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}

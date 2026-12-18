package com.qena.arqam.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = PrimaryDark,
    secondary = PrimaryMedium,
    tertiary = PrimaryLight,
    background = SurfaceLight,
    surface = SurfaceWhite,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onTertiary = Color.White,
    onBackground = Zinc900,
    onSurface = Zinc900,
    surfaceVariant = Zinc100,
    onSurfaceVariant = Zinc500,
)

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryMedium,
    secondary = PrimaryLight,
    tertiary = AccentSoft,
    background = Zinc950,
    surface = Color(0xFF1a1a1e),
    onPrimary = Color.White,
    onSecondary = Zinc900,
    onTertiary = Zinc900,
    onBackground = Color.White,
    onSurface = Color.White,
    surfaceVariant = Color(0xFF27272a),
    onSurfaceVariant = Zinc400,
)

// Dark mode state holder
val LocalDarkMode = compositionLocalOf { mutableStateOf(false) }

@Composable
fun QenaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val darkState = remember { mutableStateOf(darkTheme) }
    val colorScheme = if (darkState.value) DarkColorScheme else LightColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = Color.Transparent.toArgb()
            window.navigationBarColor = Color.Transparent.toArgb()
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkState.value
                isAppearanceLightNavigationBars = !darkState.value
            }
        }
    }

    CompositionLocalProvider(LocalDarkMode provides darkState) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}

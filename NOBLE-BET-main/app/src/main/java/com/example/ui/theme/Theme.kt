package com.example.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val NobleColorScheme = lightColorScheme(
    primary = NobleRed,
    onPrimary = NobleWhite,
    primaryContainer = NobleRedLight,
    onPrimaryContainer = NobleRed,
    secondary = NobleDarkGrey,
    onSecondary = NobleWhite,
    secondaryContainer = NobleLightGrey,
    onSecondaryContainer = NobleBlack,
    tertiary = GradientOrange,
    onTertiary = NobleWhite,
    background = NobleWhite,
    onBackground = NobleBlack,
    surface = NobleWhite,
    onSurface = NobleBlack,
    surfaceVariant = NobleLightGrey,
    onSurfaceVariant = NobleDarkGrey,
    outline = NobleRed,
    outlineVariant = NobleCardBorder
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Keep consistent brand colors
    content: @Composable () -> Unit,
) {
    // Keep Noble Bet bright white and brand red consistently
    val colorScheme = NobleColorScheme

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                window.statusBarColor = NobleWhite.toArgb()
                window.navigationBarColor = NobleWhite.toArgb()
                val insetsController = WindowCompat.getInsetsController(window, view)
                insetsController.isAppearanceLightStatusBars = true
                insetsController.isAppearanceLightNavigationBars = true
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

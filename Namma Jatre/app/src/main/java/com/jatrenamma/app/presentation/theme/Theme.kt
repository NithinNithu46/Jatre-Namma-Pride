package com.jatrenamma.app.presentation.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = FestiveOrange,
    onPrimary = SurfaceLight,
    primaryContainer = FestiveOrangeLight,
    onPrimaryContainer = OnSurfaceLight,
    secondary = FestivePurple,
    onSecondary = SurfaceLight,
    secondaryContainer = FestivePurpleLight,
    onSecondaryContainer = SurfaceLight,
    tertiary = FestiveGold,
    onTertiary = OnSurfaceLight,
    tertiaryContainer = FestiveGoldLight,
    onTertiaryContainer = OnSurfaceLight,
    background = BackgroundLight,
    onBackground = OnSurfaceLight,
    surface = SurfaceLight,
    onSurface = OnSurfaceLight,
    error = FestiveRed,
    onError = SurfaceLight
)

private val DarkColorScheme = darkColorScheme(
    primary = FestiveOrangeLight,
    onPrimary = BackgroundDark,
    primaryContainer = FestiveOrangeDark,
    onPrimaryContainer = OnSurfaceDark,
    secondary = FestivePurpleLight,
    onSecondary = BackgroundDark,
    secondaryContainer = FestivePurpleDark,
    onSecondaryContainer = OnSurfaceDark,
    tertiary = FestiveGoldLight,
    onTertiary = BackgroundDark,
    tertiaryContainer = FestiveGoldDark,
    onTertiaryContainer = OnSurfaceDark,
    background = BackgroundDark,
    onBackground = OnSurfaceDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    error = FestiveRedLight,
    onError = BackgroundDark
)

@Composable
fun JatreNammaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false, // Keep festive colors, disable dynamic
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

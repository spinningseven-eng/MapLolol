package com.example.maplol.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary      = PrimaryBlue,
    onPrimary    = SurfaceLight,
    secondary    = AccentOrange,
    background   = SurfaceLight,
    onBackground = OnSurfaceDark,
    surface      = SurfaceLight,
    onSurface    = OnSurfaceDark,
    error        = ErrorRed
)

private val DarkColors = darkColorScheme(
    primary   = PrimaryBlue,
    onPrimary = SurfaceLight,
    secondary = AccentOrange,
    error     = ErrorRed
)

@Composable
fun MapLolTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = AppTypography,
        content = content
    )
}
package com.dollysharon.shambasmart.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val SmartShambaColors = lightColorScheme(
    // Brand anchors
    primary            = GreenPrimary,  // app bars, FABs, primary buttons
    onPrimary          = Color.White,

    secondary          = GreenDark,     // secondary accents
    onSecondary        = Color.White,

    tertiary           = YellowAccent,  // highlights / chips
    onTertiary         = TextPrimary,

    // App backgrounds and surfaces
    background         = BackgroundLight,
    onBackground       = TextPrimary,

    surface            = BackgroundWhite,
    onSurface          = TextPrimary,

    // Soft tile color (matches your Home tiles)
    surfaceVariant     = YellowAccent.copy(alpha = 0.18f),
    onSurfaceVariant   = TextPrimary,

    // States
    error              = ErrorRed,
    onError            = Color.White,

    outline            = TextSecondary
)

@Composable
fun SmartShambaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SmartShambaColors,
        typography  = MaterialTheme.typography, // keep defaults unless you have custom type
        shapes      = MaterialTheme.shapes,
        content     = content
    )
}

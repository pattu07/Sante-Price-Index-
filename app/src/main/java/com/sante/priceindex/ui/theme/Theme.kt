package com.sante.priceindex.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val DarkColors = darkColorScheme(
    primary = SanteYellow,
    secondary = SanteGreen,
    background = SanteBlack,
    surface = SanteSurface,
    onPrimary = SanteBlack,
    onSecondary = SanteYellow,
    onBackground = SanteLight,
    onSurface = SanteLight
)

private val LightColors = lightColorScheme(
    primary = SanteGreen,
    secondary = SanteYellow,
    background = SanteLight,
    surface = androidx.compose.ui.graphics.Color.White,
    onPrimary = androidx.compose.ui.graphics.Color.White,
    onSecondary = SanteBlack,
    onBackground = SanteBlack,
    onSurface = SanteBlack
)

@Composable
fun SantePriceIndexTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = SanteTypography,
        content = content
    )
}

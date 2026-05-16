package com.virasatnamma.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

/**
 * Virasat-Namma Color Scheme
 */
private val VirasatColorScheme = lightColorScheme(
    primary = VirasatColors.Saffron,
    onPrimary = VirasatColors.White,
    primaryContainer = VirasatColors.Gold,
    onPrimaryContainer = VirasatColors.DarkBrown,
    secondary = VirasatColors.Beige,
    onSecondary = VirasatColors.White,
    secondaryContainer = VirasatColors.Cream,
    onSecondaryContainer = VirasatColors.DarkBrown,
    tertiary = VirasatColors.LightBrown,
    onTertiary = VirasatColors.White,
    tertiaryContainer = VirasatColors.DarkBrown,
    onTertiaryContainer = VirasatColors.Cream,
    error = VirasatColors.Error,
    onError = VirasatColors.White,
    errorContainer = VirasatColors.AccentRed,
    onErrorContainer = VirasatColors.White,
    background = VirasatColors.VeryLightGray,
    onBackground = VirasatColors.DarkGray,
    surface = VirasatColors.White,
    onSurface = VirasatColors.DarkGray,
    surfaceVariant = VirasatColors.LightGray,
    onSurfaceVariant = VirasatColors.MediumGray,
    outline = VirasatColors.Beige,
    outlineVariant = VirasatColors.Cream
)

/**
 * Virasat-Namma Theme Composable
 */
@Composable
fun VirasatNammaTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = VirasatColorScheme,
        typography = VirasatTypography,
        content = content
    )
}

package com.renzien.projectcraft.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val ProjectCraftColorScheme = lightColorScheme(
    primary = CraftTerracotta,
    onPrimary = CrispWhite,
    primaryContainer = ApricotTint,
    onPrimaryContainer = CraftTerracotta,
    secondary = DeepRoastDock,
    onSecondary = WarmPorcelain,
    secondaryContainer = SoftIceSlate,
    onSecondaryContainer = SlateSky,
    tertiary = SlateSky,
    onTertiary = CrispWhite,
    background = WarmPorcelain,
    onBackground = EspressoObsidian,
    surface = CrispWhite,
    onSurface = EspressoObsidian,
    surfaceVariant = PorcelainSubtle,
    onSurfaceVariant = WarmSlate,
    outline = PorcelainBorder,
    outlineVariant = WarmBorder,
    error = RustCoral,
    onError = CrispWhite,
    errorContainer = CoralSoft,
    onErrorContainer = RustCoral
)

@Composable
fun ProjectCraftTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ProjectCraftColorScheme,
        typography = ProjectCraftTypography,
        content = content
    )
}
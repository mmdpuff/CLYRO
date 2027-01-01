package com.mmdpuff.clyro.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val darkPrimary = Color(0xFF9ED6FF)
val darkPrimaryContainer = Color(0xFF214363)
val darkBackground = Color(0xFF0C1521)
val darkSurface = Color(0xFF162435)
val darkSurfaceVariant = Color(0xFF203249)
val darkOnSurface = Color(0xFFEFF7FF)
val darkOnSurfaceVariant = Color(0xFFACBED1)
val darkOutline = Color(0xFF2C4057)
val darkSuccess = Color(0xFF95E2BE)
val darkSuccessContainer = Color(0xFF143B34)
val darkError = Color(0xFFFFB4BB)
val darkLink = Color(0xFFF5FAFF)
val darkLinkContainer = Color(0xFFCBDEF1)

val lightPrimary = Color(0xFF18588A)
val lightPrimaryContainer = Color(0xFFD9EEFF)
val lightBackground = Color(0xFFEFF5FA)
val lightSurface = Color(0xFFFFFFFF)
val lightSurfaceVariant = Color(0xFFE5EEF6)
val lightOnSurface = Color(0xFF102439)
val lightOnSurfaceVariant = Color(0xFF465E73)

val lightOutline = Color(0xFFD9E5EF)
val lightSuccess = Color(0xFF176347)
val lightSuccessContainer = Color(0xFFE0F3E9)
val lightError = Color(0xFFA63946)
val lightLink = Color(0xFFF5FAFF)
val lightLinkContainer = Color(0xFFCBDEF1)


val LightColorScheme = lightColorScheme(
    primary = lightPrimary,
    onPrimary = lightBackground,
    primaryContainer = lightPrimaryContainer, //tint
    onPrimaryContainer = lightOnSurface, //ink
    secondary = lightSuccess,
    onSecondary = lightBackground,
    secondaryContainer = lightSuccessContainer,
    onSecondaryContainer = lightSuccess,
    tertiary = lightLink,
    onTertiary = lightBackground,
    tertiaryContainer = lightLinkContainer,
    onTertiaryContainer = lightBackground,
    background = lightBackground,
    onBackground = lightOnSurface,
    surface = lightSurface,
    onSurface = lightOnSurface,
    surfaceVariant = lightSurfaceVariant, //subtle
    onSurfaceVariant = lightOnSurfaceVariant, // muted
    outline = lightOutline,
    outlineVariant = lightSurfaceVariant,
    error = lightError,
    onError = lightBackground,
    scrim = Color.White
)
val DarkColorScheme = darkColorScheme(
    primary = darkPrimary,
    onPrimary = darkBackground,
    primaryContainer = darkPrimaryContainer,
    onPrimaryContainer = darkOnSurface,
    secondary = darkSuccess,
    onSecondary = darkBackground,
    secondaryContainer = darkSuccessContainer,
    onSecondaryContainer = darkSuccess,
    tertiary = darkLink,
    onTertiary = darkBackground,
    tertiaryContainer = darkLinkContainer,
    onTertiaryContainer = darkBackground,
    background = darkBackground,
    onBackground = darkOnSurface,
    surface = darkSurface,
    onSurface = darkOnSurface,
    surfaceVariant = darkSurfaceVariant,
    onSurfaceVariant = darkOnSurfaceVariant,
    outline = darkOutline,
    outlineVariant = darkSurfaceVariant,
    error = darkError,
    onError = darkBackground,
    scrim = Color.Black
)

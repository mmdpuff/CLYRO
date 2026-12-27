package com.mmdpuff.clyro.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

@Composable
fun ClyroTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val typography = rememberAppTypography()

    CompositionLocalProvider {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            content = content,
            shapes = AppShapes
        )
    }
}

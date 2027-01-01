package com.mmdpuff.clyro.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

internal fun createTypography(
    fontFamily: FontFamily
): Typography {

    fun style(
        size: Int,
        lineHeight: Int,
        weight: FontWeight = FontWeight.Normal
    ) = TextStyle(
        fontFamily = fontFamily,
        fontWeight = weight,
        fontSize = size.sp,
        lineHeight = lineHeight.sp
    )

    return Typography(
        displayLarge = style(94, 94),
        displayMedium = style(44, 46),
        displaySmall = style(36, 40),
        headlineLarge = style(36, 40),
        headlineMedium = style(22, 25),
        headlineSmall = style(22, 27),
        titleLarge = style(24, 27),
        titleMedium = style(20, 24),
        titleSmall = style(17, 22, weight = FontWeight.SemiBold),
        bodyLarge = style(14, 19),
        bodyMedium = style(14, 18),
        bodySmall = style(12, 16),
        labelLarge = style(13, 17),
        labelMedium = style(11, 15),
        labelSmall = style(10, 14)
    )
}

@Composable
internal fun rememberAppTypography(): Typography {

    val fontFamily = rememberInterFontFamily()

    return remember(fontFamily) {
        createTypography(fontFamily)
    }
}

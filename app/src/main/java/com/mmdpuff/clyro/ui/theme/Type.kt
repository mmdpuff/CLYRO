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
        displayLarge = style(
            94, 94, weight = FontWeight.SemiBold
        ),
        displayMedium = style(
            44, 46, weight = FontWeight.SemiBold
        ),
        displaySmall = style(
            36, 40, weight = FontWeight.SemiBold
        ),
        headlineLarge = style(
            36, 40, weight = FontWeight.SemiBold
        ),
        headlineMedium = style(
            22, 25, weight = FontWeight.SemiBold
        ),
        headlineSmall = style(
            22, 27, weight = FontWeight.SemiBold
        ),
        titleLarge = style(
            24, 27, weight = FontWeight.SemiBold
        ),
        titleMedium = style(
            20, 24, weight = FontWeight.SemiBold
        ),
        titleSmall = style(
            17, 22, weight = FontWeight.SemiBold
        ),
        bodyLarge = style(14, 19),
        bodyMedium = style(
            14, 18, weight = FontWeight.SemiBold
        ),
        bodySmall = style(
            12, 16, weight = FontWeight.Medium
        ),
        labelLarge = style(
            13, 17, weight = FontWeight.SemiBold
        ),
        labelMedium = style(
            11, 15, weight = FontWeight.Medium
        ),
        labelSmall = style(
            10, 14, weight = FontWeight.Medium
        )
    )
}

@Composable
internal fun rememberAppTypography(): Typography {

    val fontFamily = rememberInterFontFamily()

    return remember(fontFamily) {
        createTypography(fontFamily)
    }
}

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

    val defaults = Typography()

    fun TextStyle.withAppFont(): TextStyle = copy(
        fontFamily = fontFamily,
        letterSpacing =letterSpacing
    )

    return defaults.copy(
        displayLarge = defaults.displayLarge.withAppFont(),
        displayMedium = defaults.displayMedium.withAppFont(),
        displaySmall = defaults.displaySmall.withAppFont(),

        headlineLarge = defaults.headlineLarge.withAppFont(),
        headlineMedium = defaults.headlineMedium.withAppFont(),
        headlineSmall = defaults.headlineSmall.withAppFont(),

        titleLarge = defaults.titleLarge.withAppFont()
            .copy(fontWeight = FontWeight.SemiBold, fontSize = 24.sp),
        titleMedium = defaults.titleMedium.withAppFont(),
        titleSmall = defaults.titleSmall.withAppFont(),

        bodyLarge = defaults.bodyLarge.withAppFont(),
        bodyMedium = defaults.bodyMedium.withAppFont(),
        bodySmall = defaults.bodySmall.withAppFont(),

        labelLarge = defaults.labelLarge.withAppFont(),
        labelMedium = defaults.labelMedium.withAppFont(),
        labelSmall = defaults.labelSmall.withAppFont()
    )
}

@Composable
internal fun rememberAppTypography(
): Typography {

    val fontFamily =  rememberInterFontFamily()


    return remember(fontFamily) {
        createTypography(
            fontFamily = fontFamily,
        )
    }
}

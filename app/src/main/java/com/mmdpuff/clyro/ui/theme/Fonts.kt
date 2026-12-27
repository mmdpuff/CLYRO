package com.mmdpuff.clyro.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import com.mmdpuff.clyro.R

@Composable
internal fun rememberInterFontFamily(): FontFamily {
    val fonts = listOf(
        Font(R.font.inter_thin, FontWeight.Thin),
        Font(R.font.inter_extra_light, FontWeight.ExtraLight),
        Font(R.font.inter_light, FontWeight.Light),
        Font(R.font.inter_regular, FontWeight.Normal),
        Font(R.font.inter_medium, FontWeight.Medium),
        Font(R.font.inter_semi_bold, FontWeight.SemiBold),
        Font(R.font.inter_bold, FontWeight.Bold),
        Font(R.font.inter_extra_bold, FontWeight.ExtraBold),
        Font(R.font.inter_black, FontWeight.Black),

        Font(
            R.font.inter_thin_italic,
            FontWeight.Thin,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_extra_light_italic,
            FontWeight.ExtraLight,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_light_italic,
            FontWeight.Light,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_italic,
            FontWeight.Normal,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_medium_italic,
            FontWeight.Medium,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_semi_bold_italic,
            FontWeight.SemiBold,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_bold_italic,
            FontWeight.Bold,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_extra_bold_italic,
            FontWeight.ExtraBold,
            FontStyle.Italic
        ),
        Font(
            R.font.inter_black_italic,
            FontWeight.Black,
            FontStyle.Italic
        )
    )

    return remember(fonts) {
        FontFamily(fonts)
    }
}

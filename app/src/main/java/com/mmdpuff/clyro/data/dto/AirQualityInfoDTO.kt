package com.mmdpuff.clyro.data.dto

import androidx.compose.ui.graphics.Color


data class AirQualityInfoDTO(
    val index: Int,
    val title: String,
    val color: Color,
    val background: Color
)

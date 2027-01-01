package com.mmdpuff.clyro.ui.components

import androidx.compose.ui.graphics.Color
import com.mmdpuff.clyro.data.dto.AirQualityInfoDTO


fun getAirQualityInfo(index: Int): AirQualityInfoDTO {
    val categories = listOf(
        AirQualityInfoDTO(1, "Good", Color(0xFF4CAF91), Color(0xFFE0F2E9)),
        AirQualityInfoDTO(2, "Moderate", Color(0xFFE2C45B), Color(0xFFF8F1D9)),
        AirQualityInfoDTO(3, "Sensitive", Color(0xFFE69B5C), Color(0xFFFFEBDD)),
        AirQualityInfoDTO(4, "Unhealthy", Color(0xFFD97982), Color(0xFFFBE7E9)),
        AirQualityInfoDTO(5, "Very Unhealthy", Color(0xFFAD83B5), Color(0xFFF0E7F3)),
        AirQualityInfoDTO(6, "Hazardous", Color(0xFF987080), Color(0xFFF0E6EA))
    )

    return categories.getOrNull(index - 1) ?: categories.first()
}

package com.mmdpuff.clyro.data.dto

data class DailyForecastDTO(
    val forecastDay: String,
    val forecastCondition: String,
    val lowTemperature: String,
    val highTemperature: String,
    val Icon: Int
)

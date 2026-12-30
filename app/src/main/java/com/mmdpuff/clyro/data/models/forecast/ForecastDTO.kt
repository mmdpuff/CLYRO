package com.mmdpuff.clyro.data.models.forecast

data class ForecastDTO(
    val alerts: Alerts,
    val current: Current,
    val forecast: Forecast,
    val location: Location
)

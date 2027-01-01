package com.mmdpuff.clyro.data.models.forecast

import kotlinx.serialization.Serializable

@Serializable
data class ForecastDTO(
    val alerts: Alerts = Alerts(emptyList()),
    val current: Current,
    val forecast: Forecast,
    val location: Location
)

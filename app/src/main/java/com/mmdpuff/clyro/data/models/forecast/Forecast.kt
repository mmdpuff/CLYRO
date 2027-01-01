package com.mmdpuff.clyro.data.models.forecast

import kotlinx.serialization.Serializable


@Serializable
data class Forecast(
    val forecastday: List<Forecastday>
)

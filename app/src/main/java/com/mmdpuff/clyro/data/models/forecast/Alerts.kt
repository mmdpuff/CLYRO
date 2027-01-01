package com.mmdpuff.clyro.data.models.forecast

import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonObject

@Serializable
data class Alerts(
    val alert: List<JsonObject>
)

package com.mmdpuff.clyro.data.models.forecast

import kotlinx.serialization.Serializable

@Serializable
data class Condition(
    val code: Int,
    val icon: String,
    val text: String
)

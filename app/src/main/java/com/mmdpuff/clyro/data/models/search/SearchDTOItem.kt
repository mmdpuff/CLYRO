package com.mmdpuff.clyro.data.models.search

data class SearchDTOItem(
    val country: String,
    val id: Int,
    val lat: Double,
    val lon: Double,
    val name: String,
    val region: String,
    val url: String
)

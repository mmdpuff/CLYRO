package com.mmdpuff.clyro.features.home

import com.mmdpuff.clyro.data.models.forecast.ForecastDTO

data class HomeUiState(
    var forecast: ForecastDTO? = null,
    var isLoading: Boolean = false,
    var error: String? = null
)

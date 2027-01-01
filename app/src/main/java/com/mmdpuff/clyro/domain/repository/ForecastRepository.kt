package com.mmdpuff.clyro.domain.repository

import com.mmdpuff.clyro.data.models.forecast.ForecastDTO

interface ForecastRepository {
    suspend fun getForecast(): ForecastDTO
}

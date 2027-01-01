package com.mmdpuff.clyro.data.repository

import com.mmdpuff.clyro.core.network.ApiService
import com.mmdpuff.clyro.data.models.forecast.ForecastDTO
import com.mmdpuff.clyro.domain.repository.ForecastRepository

class ForecastRepositoryImpl(val api: ApiService) : ForecastRepository {
    override
    suspend fun getForecast(): ForecastDTO {
        return api.getForecast("64ed83b2041740448c6154455262712", query = "mashhad")
    }
}

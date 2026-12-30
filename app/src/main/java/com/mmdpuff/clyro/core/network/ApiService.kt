package com.mmdpuff.clyro.core.network

import com.mmdpuff.clyro.data.models.forecast.ForecastDTO
import retrofit2.http.GET
import retrofit2.http.Query


interface ApiService {
    @GET("forecast.json")
    suspend fun getForecast(
        @Query("key") apiKey: String,
        @Query("q") query: String,
        @Query("days") days: Int = 3,
        @Query("api") api: String = "yes"
    ): ForecastDTO

    @GET("search.json")
    suspend fun seatchCities(
        @Query("key") apiKey: String,
        @Query("q") query: String
    ): ForecastDTO
}

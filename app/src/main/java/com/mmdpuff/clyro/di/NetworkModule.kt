package com.mmdpuff.clyro.di

import com.mmdpuff.clyro.core.network.ApiService
import com.mmdpuff.clyro.data.fakeRepo.FakeRepositoryImpl
import com.mmdpuff.clyro.domain.repository.ForecastRepository
import kotlinx.serialization.json.Json
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

val networkModule = module {
    single<Retrofit> {
        Retrofit.Builder()
            .baseUrl("https://api.weatherapi.com/v1/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    single {
        Json {
            ignoreUnknownKeys = true
            isLenient = true
        }
    }
    single<ApiService> { get<Retrofit>().create(ApiService::class.java) }

    single<ForecastRepository> {
//        ForecastRepositoryImpl(get())
        FakeRepositoryImpl(json = get())
    }
}

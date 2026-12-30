package com.mmdpuff.clyro.features.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmdpuff.clyro.data.dto.DailyForecastDTO
import com.mmdpuff.clyro.features.home.components.getHourlyForecast
import com.mmdpuff.clyro.ui.components.CurrentConditions
import com.mmdpuff.clyro.ui.components.DailyForecast
import com.mmdpuff.clyro.ui.components.HourlyForecast
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(modifier: Modifier = Modifier, viewModel: HomeViewModel = koinViewModel()) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()


    when {
        uiState.isLoading -> CircularProgressIndicator()
        uiState.error != null -> Text(text = uiState.error!!)
        uiState.forecast != null ->
            with(uiState.forecast!!) {
                LazyColumn(
                    modifier
                        .fillMaxSize()
                        .padding(20.dp, 0.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        CurrentConditions(
                            cityName = location.name,
                            localObservationTime = location.localtime,
                            currentTemperature = current.temp_c.toString(),
                            currentCondition = current.condition.text,
                            feelsLikeAndRange = "Feels like ${current.feelslike_c}°  ·  H ${forecast.forecastday[0].day.maxtemp_c}°  /  L ${forecast.forecastday[0].day.mintemp_c}°"
                        )
                    }
                    item {
                        HourlyForecast(
                            hourlyForecastDTO = getHourlyForecast(
                                current,
                                forecast,
                                location.localtime_epoch
                            )
                        )
                    }
                    item {
                        DailyForecast(
                            dailyForecastDTO = forecast.forecastday.map { item ->
                                DailyForecastDTO(
                                    forecastDay = item.date,
                                    forecastCondition = item.day.condition.text,
                                    highTemperature = "${item.day.maxtemp_c.toInt()}°",
                                    lowTemperature = "${item.day.mintemp_c.toInt()}°"
                                )
                            }
                        )
                    }
                }
            }


    }

}

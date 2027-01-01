package com.mmdpuff.clyro.features.home

import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import com.mmdpuff.clyro.ui.components.WeatherDetailsCard
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(modifier: Modifier = Modifier, viewModel: HomeViewModel = koinViewModel()) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()


    when {
        uiState.isLoading -> CircularProgressIndicator()
        uiState.error != null -> Log.d("Errrr",uiState.error!!)

//            Column(
//            Modifier.fillMaxSize(),
//            verticalArrangement = Arrangement.Center,
//            horizontalAlignment = Alignment.CenterHorizontally
//        ) {
//            Text(text = uiState.error!!)
//        }

        uiState.forecast != null ->
            with(uiState.forecast!!) {
                LazyColumn(
                    modifier
                        .fillMaxSize()
                        .padding(20.dp, 0.dp),
                    verticalArrangement = Arrangement.spacedBy(15.dp)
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
                    item {
                        Text(
                            "Weather details",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )

                        FlowRow(
                            modifier = Modifier
                                .padding(top = 10.dp)
                                .fillMaxWidth(),
                            maxItemsInEachRow = 3,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            WeatherDetailsCard(
                                modifier = Modifier.weight(1f),
                                metricLabel = "Humidity",
                                metricValue = current.humidity.toString()
                            )
                            WeatherDetailsCard(
                                modifier = Modifier.weight(1f),
                                metricLabel = "Wind",
                                metricValue = "${current.wind_dir} · ${current.wind_kph} km/h"
                            )
                            WeatherDetailsCard(
                                modifier = Modifier.weight(1f),
                                metricLabel = "UV index",
                                metricValue = "${current.uv} · Moderate"
                            )
                            WeatherDetailsCard(
                                modifier = Modifier.weight(1f),
                                metricLabel = "Pressure",
                                metricValue = "${current.pressure_mb} hPa"
                            )
                            WeatherDetailsCard(
                                modifier = Modifier.weight(1f),
                                metricLabel = "Visibility",
                                metricValue = "${current.vis_km} km"
                            )
                            WeatherDetailsCard(
                                modifier = Modifier.weight(1f),
                                metricLabel = "Rain chance",
                                metricValue = "${current.chance_of_rain}%"
                            )

                        }
                    }
                }
            }


    }

}

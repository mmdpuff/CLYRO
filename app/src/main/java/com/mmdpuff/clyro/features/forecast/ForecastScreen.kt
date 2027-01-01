package com.mmdpuff.clyro.features.forecast

import android.annotation.SuppressLint
import android.util.Log
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmdpuff.clyro.data.dto.HourlyDetailItemDTO
import com.mmdpuff.clyro.data.dto.HourlyTemperatureDTO
import com.mmdpuff.clyro.features.home.HomeViewModel
import com.mmdpuff.clyro.ui.components.HourlyDetails
import com.mmdpuff.clyro.ui.components.HourlyTemperature
import com.mmdpuff.clyro.ui.components.PrecipitationProbabilities
import org.koin.androidx.compose.koinViewModel

@SuppressLint("DefaultLocale")
@Composable
fun ForecastScreen(modifier: Modifier = Modifier, viewModel: HomeViewModel = koinViewModel()) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    when {
        uiState.isLoading -> CircularProgressIndicator()
        uiState.error != null -> Log.d("Error", uiState.error!!)
        uiState.forecast != null -> with(uiState.forecast!!) {
            LazyColumn(
                modifier
                    .fillMaxSize()
                    .padding(20.dp, 0.dp),
                verticalArrangement = Arrangement.spacedBy(15.dp)
            ) {
                item {
                    Column {
                        Text(
                            location.name,
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            "Forecast",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
                item {
                    HourlyTemperature(
                        hourlyTemperatureDTO = forecast.forecastday[0].hour.map {
                            HourlyTemperatureDTO(
                                time = it.time.substring(11, 16),
                                tempC = it.temp_c
                            )
                        },
                        maxTemp = forecast.forecastday.first().day.maxtemp_c.toString(),
                        minTemp = forecast.forecastday.first().day.mintemp_c.toString()
                    )
                }
                item {
                    PrecipitationProbabilities(
                        chanceRain = current.chance_of_rain.toInt().toString() + "%",
                        chanceSnow = current.chance_of_snow.toInt().toString() + "%"
                    )
                }
                item {
                    HourlyDetails(
                        items = forecast.forecastday[0].hour.filterIndexed { index, _ -> index % 6 == 0 }
                            .take(4)
                            .map {
                                HourlyDetailItemDTO(
                                    time = it.time.substring(11, 16),
                                    temperature = it.temp_c.toString(),
                                    wind = "${it.wind_dir} ${it.wind_kph} km/h",
                                    humidity = it.humidity.toString() + "%"
                                )
                            },
                    )
                }
            }
        }
    }
}












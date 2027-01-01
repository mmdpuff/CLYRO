package com.mmdpuff.clyro.features.airQuality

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
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.mmdpuff.clyro.features.home.HomeViewModel
import com.mmdpuff.clyro.ui.components.AirQualityCard
import com.mmdpuff.clyro.ui.components.PollutantDetailsCard
import org.koin.androidx.compose.koinViewModel

@Composable
fun AirQualityScreen(modifier: Modifier = Modifier, viewModel: HomeViewModel = koinViewModel()) {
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
                            "Air quality",
                            style = MaterialTheme.typography.headlineLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            "Local conditions · ${location.localtime.substring(11, 16)}",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
                item {
                    AirQualityCard(current.air_quality.usEpaIndex)
                }
                item {
                    Text(
                        "Pollutants",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    FlowRow(
                        modifier = Modifier
                            .padding(top = 10.dp)
                            .fillMaxWidth(),
                        maxItemsInEachRow = 2,
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        PollutantDetailsCard(
                            modifier = Modifier.weight(1f),
                            pollutantSymbol = "PM₂.₅",
                            pollutantValue = current.air_quality.pm25.toString(),
                            pollutantName = "Fine particles"
                        )
                        PollutantDetailsCard(
                            modifier = Modifier.weight(1f),
                            pollutantSymbol = "PM₁₀",
                            pollutantValue = current.air_quality.pm10.toString(),
                            pollutantName = "Coarse particles"
                        )
                        PollutantDetailsCard(
                            modifier = Modifier.weight(1f),
                            pollutantSymbol = "CO",
                            pollutantValue = current.air_quality.co.toString(),
                            pollutantName = "Carbon monoxide"
                        )
                        PollutantDetailsCard(
                            modifier = Modifier.weight(1f),
                            pollutantSymbol = "NO₂",
                            pollutantValue = current.air_quality.no2.toString(),
                            pollutantName = "Nitrogen dioxide"
                        )
                        PollutantDetailsCard(
                            modifier = Modifier.weight(1f),
                            pollutantSymbol = "O₃",
                            pollutantValue = current.air_quality.o3.toString(),
                            pollutantName = "Ozone"
                        )
                        PollutantDetailsCard(
                            modifier = Modifier.weight(1f),
                            pollutantSymbol = "SO₂",
                            pollutantValue = current.air_quality.so2.toString(),
                            pollutantName = "Sulfur dioxide"
                        )
                    }
                }
            }
        }
    }
}

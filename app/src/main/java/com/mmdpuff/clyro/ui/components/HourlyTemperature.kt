package com.mmdpuff.clyro.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mmdpuff.clyro.R
import com.mmdpuff.clyro.data.dto.HourlyTemperatureDTO
import com.mmdpuff.clyro.ui.theme.ClyroTheme


@Composable
fun HourlyTemperature(
    modifier: Modifier = Modifier,
    hourlyTemperatureDTO: List<HourlyTemperatureDTO>,
    maxTemp: String = "0",
    minTemp: String = "0"
) {
    Box(
        modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = MaterialTheme.shapes.medium
            )
            .padding(15.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        stringResource(R.string.HourlyTemperatureTitle),
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        stringResource(R.string.LocalTimeLabel),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Text(
                    "$maxTemp / $minTemp",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            TemperatureChart(
                hourlyTemperatureDTO = hourlyTemperatureDTO,
            )

        }
    }
}

@Composable
@Preview(name = "Light")
fun HourlyTemperatureLightPreview() {
    ClyroTheme(darkTheme = false) {
        HourlyTemperature(
            hourlyTemperatureDTO = listOf(
                HourlyTemperatureDTO("2026-12-30 06:00", 15.0),
                HourlyTemperatureDTO("2026-12-30 07:00", 15.4),
                HourlyTemperatureDTO("2026-12-30 08:00", 16.1),
                HourlyTemperatureDTO("2026-12-30 09:00", 17.0),
                HourlyTemperatureDTO("2026-12-30 10:00", 17.6),
                HourlyTemperatureDTO("2026-12-30 11:00", 18.2),
                HourlyTemperatureDTO("2026-12-30 12:00", 18.6),
                HourlyTemperatureDTO("2026-12-30 13:00", 18.9),
                HourlyTemperatureDTO("2026-12-30 14:00", 19.1),
                HourlyTemperatureDTO("2026-12-30 15:00", 19.0),
                HourlyTemperatureDTO("2026-12-30 16:00", 18.5),
                HourlyTemperatureDTO("2026-12-30 17:00", 17.8),
                HourlyTemperatureDTO("2026-12-30 18:00", 17.0),
                HourlyTemperatureDTO("2026-12-30 19:00", 16.3),
                HourlyTemperatureDTO("2026-12-30 20:00", 15.7),
                HourlyTemperatureDTO("2026-12-30 21:00", 15.0)
            )
        )
    }
}

@Composable
@Preview(name = "Dark")
fun HourlyTemperatureDarkPreview() {
    ClyroTheme(darkTheme = true) {
        HourlyTemperature(
            hourlyTemperatureDTO = listOf(
                HourlyTemperatureDTO("2026-12-30 06:00", 15.0),
                HourlyTemperatureDTO("2026-12-30 07:00", 15.4),
                HourlyTemperatureDTO("2026-12-30 08:00", 16.1),
                HourlyTemperatureDTO("2026-12-30 09:00", 17.0),
                HourlyTemperatureDTO("2026-12-30 10:00", 17.6),
                HourlyTemperatureDTO("2026-12-30 11:00", 18.2),
                HourlyTemperatureDTO("2026-12-30 12:00", 18.6),
                HourlyTemperatureDTO("2026-12-30 13:00", 18.9),
                HourlyTemperatureDTO("2026-12-30 14:00", 19.1),
                HourlyTemperatureDTO("2026-12-30 15:00", 19.0),
                HourlyTemperatureDTO("2026-12-30 16:00", 18.5),
                HourlyTemperatureDTO("2026-12-30 17:00", 17.8),
                HourlyTemperatureDTO("2026-12-30 18:00", 17.0),
                HourlyTemperatureDTO("2026-12-30 19:00", 16.3),
                HourlyTemperatureDTO("2026-12-30 20:00", 15.7),
                HourlyTemperatureDTO("2026-12-30 21:00", 15.0)
            )
        )
    }
}



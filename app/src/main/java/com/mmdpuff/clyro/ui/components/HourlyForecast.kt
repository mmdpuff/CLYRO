package com.mmdpuff.clyro.ui.components


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mmdpuff.clyro.R
import com.mmdpuff.clyro.data.dto.HourlyForecastDTO
import com.mmdpuff.clyro.ui.theme.ClyroTheme

@Composable
fun HourlyForecast(modifier: Modifier = Modifier, hourlyForecastDTO: List<HourlyForecastDTO>) {
    Box(
        modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = MaterialTheme.shapes.medium
            )
            .padding(10.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    stringResource(R.string.HourlyForecastTitle),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    stringResource(R.string.LocalTimeLabel),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            LazyRow(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                items(hourlyForecastDTO) { item ->
                    Box(
                        Modifier.background(
                            color = if (item.time == "Now") MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
                            shape = RoundedCornerShape(14.dp)
                        )
                    ) {
                        Column(
                            Modifier
                                .width(55.dp)
                                .height(85.dp)
                                .padding(0.dp, 10.dp),
                            verticalArrangement = Arrangement.SpaceBetween,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                if (item.time != "Now")
                                    "${item.time} ${item.period}"
                                else
                                    item.time,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Icon(
                                painter = painterResource(id = if (item.period == "AM") R.drawable.cloud else R.drawable.sun),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                item.temperature, style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }

            }
        }
    }
}

@Composable
@Preview(name = "Light")
fun HourlyForecastLightPreview() {
    ClyroTheme(darkTheme = false) {
        HourlyForecast(
            hourlyForecastDTO = listOf(
                HourlyForecastDTO(
                    time = "Now",
                    period = "AM",
                    temperature = "16"
                ),
                HourlyForecastDTO(
                    time = "10",
                    period = "AM",
                    temperature = "17"
                ),
                HourlyForecastDTO(
                    time = "11",
                    period = "AM",
                    temperature = "19"
                ),
                HourlyForecastDTO(
                    time = "12",
                    period = "PM",
                    temperature = "20"
                ),
                HourlyForecastDTO(
                    time = "1",
                    period = "PM",
                    temperature = "50"
                ),
                HourlyForecastDTO(
                    time = "2",
                    period = "PM",
                    temperature = "40"
                ),
            )
        )
    }
}

@Composable
@Preview(name = "Dark")
fun HourlyForecastDarkPreview() {
    ClyroTheme(darkTheme = true) {
        HourlyForecast(
            hourlyForecastDTO = listOf(
                HourlyForecastDTO(
                    time = "Now",
                    period = "AM",
                    temperature = "16"
                ),
                HourlyForecastDTO(
                    time = "10",
                    period = "AM",
                    temperature = "17"
                ),
                HourlyForecastDTO(
                    time = "11",
                    period = "AM",
                    temperature = "19"
                ),
                HourlyForecastDTO(
                    time = "12",
                    period = "PM",
                    temperature = "20"
                ),
                HourlyForecastDTO(
                    time = "1",
                    period = "PM",
                    temperature = "50"
                ),
                HourlyForecastDTO(
                    time = "2",
                    period = "PM",
                    temperature = "40"
                ),
            )
        )
    }
}

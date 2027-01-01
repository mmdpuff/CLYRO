package com.mmdpuff.clyro.ui.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mmdpuff.clyro.R
import com.mmdpuff.clyro.data.dto.DailyForecastDTO
import com.mmdpuff.clyro.ui.extensions.toDayName
import com.mmdpuff.clyro.ui.theme.ClyroTheme

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DailyForecast(modifier: Modifier = Modifier, dailyForecastDTO: List<DailyForecastDTO>) {
    Box(
        modifier
            .fillMaxWidth()
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = MaterialTheme.shapes.medium
            )
            .padding(15.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    stringResource(R.string.DailyForecastTitle),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Icon(
                    Icons.AutoMirrored.Filled.ArrowForwardIos,
                    contentDescription = null,
                    Modifier.width(15.dp),
                    tint = MaterialTheme.colorScheme.primary,

                    )
            }
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                dailyForecastDTO.forEach { item ->
                    Row(
                        Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(15.dp)
                    ) {
                        Text(
                            item.forecastDay.toDayName(),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
//                        Icon(
//                            painter = painterResource(item.Icon),
//                            contentDescription = null,
//                            tint = MaterialTheme.colorScheme.primary
//                        )
                        Text(
                            item.forecastCondition,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            item.lowTemperature,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Text(
                            item.highTemperature,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
@Preview(name = "Light")
fun DailyForecastPreviewLight() {
    ClyroTheme(darkTheme = false) {
        DailyForecast(
            dailyForecastDTO =
                listOf(
                    DailyForecastDTO(
                        forecastDay = "Today",
//                        Icon = R.drawable.cloud,
                        forecastCondition = "Partly cloudy",
                        lowTemperature = "13",
                        highTemperature = "16"
                    ),
                    DailyForecastDTO(
                        forecastDay = "Today",
//                        Icon = R.drawable.cloud,
                        forecastCondition = "Partly cloudy",
                        lowTemperature = "13",
                        highTemperature = "16"
                    ),
                    DailyForecastDTO(
                        forecastDay = "Today",
//                        Icon = R.drawable.cloud,
                        forecastCondition = "Partly cloudy",
                        lowTemperature = "13",
                        highTemperature = "16"
                    )
                )
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
@Preview(name = "Dark")
fun DailyForecastPreviewDark() {
    ClyroTheme(darkTheme = true) {
        DailyForecast(
            dailyForecastDTO =
                listOf(
                    DailyForecastDTO(
                        forecastDay = "Today",
//                        Icon = R.drawable.cloud,
                        forecastCondition = "Partly cloudy",
                        lowTemperature = "13",
                        highTemperature = "16"
                    ),
                    DailyForecastDTO(
                        forecastDay = "Today",
//                        Icon = R.drawable.cloud,
                        forecastCondition = "Partly cloudy",
                        lowTemperature = "13",
                        highTemperature = "16"
                    ),
                    DailyForecastDTO(
                        forecastDay = "Today",
//                        Icon = R.drawable.cloud,
                        forecastCondition = "Partly cloudy",
                        lowTemperature = "13",
                        highTemperature = "16"
                    )
                )
        )
    }
}

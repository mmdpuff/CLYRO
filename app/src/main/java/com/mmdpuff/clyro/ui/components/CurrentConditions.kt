package com.mmdpuff.clyro.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mmdpuff.clyro.R
import com.mmdpuff.clyro.ui.theme.ClyroTheme

@Composable
fun CurrentConditions(
    modifier: Modifier = Modifier,
    cityName: String = "San Francisco",
    localObservationTime: String = "MON, OCT 19 · 9:41 AM",
    currentTemperature: String = "16",
    currentCondition: String = "Partly cloudy",
    feelsLikeAndRange: String = "16°  ·  H 19°  /  L 13°"
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f

    val gradientColors = if (isDark) {
        listOf(
            Color(0xFF101D39),
            Color(0xFF252C55)
        )
    } else {
        listOf(
            Color(0xFF102844),
            Color(0xFF294E78)
        )
    }
    Box(
        modifier
            .fillMaxWidth()
            .background(
                brush = Brush.linearGradient(
                    colors = gradientColors,
                    start = Offset(0f, 0f),
                    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                ),
                shape = MaterialTheme.shapes.medium
            )
            .padding(14.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
                Text(
                    cityName,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.tertiary
                )
                Text(
                    localObservationTime,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.tertiaryContainer
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Text(
                        "${currentTemperature}°", style = MaterialTheme.typography.displayLarge,
                        color = MaterialTheme.colorScheme.tertiary
                    )
                    Text(
                        "C", style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.tertiaryContainer
                    )
                }
                Text(
                    currentCondition,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.tertiary
                )
                Text(
                    feelsLikeAndRange,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.tertiaryContainer
                )
            }
            Image(
                painter = painterResource(id = R.drawable.weatherartwork),
                contentDescription = null,
                modifier = Modifier.size(173.28.dp),
                contentScale = ContentScale.Fit
            )
        }

    }
}

@Composable
@Preview(name = "Light")
fun CurrentConditionsLightPreview() {
    ClyroTheme(darkTheme = false) {
        CurrentConditions()
    }
}

@Composable
@Preview(name = "Dark")
fun CurrentConditionsDarkPreview() {
    ClyroTheme(darkTheme = true) {
        CurrentConditions()
    }
}

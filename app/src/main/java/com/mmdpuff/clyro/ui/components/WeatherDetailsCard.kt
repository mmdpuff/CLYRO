package com.mmdpuff.clyro.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mmdpuff.clyro.ui.theme.ClyroTheme

@Composable
fun WeatherDetailsCard(modifier: Modifier = Modifier, metricLabel: String, metricValue: String) {
    Box(
        modifier
            .height(46.dp)
            .width(113.67.dp)
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = MaterialTheme.shapes.small
            )
            .padding(10.dp, 0.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Column {
            Text(
                metricLabel,
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                metricValue,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }

    }
}

@Composable
@Preview(name = "Light")
fun WeatherDetailsCardLightPreview() {
    ClyroTheme(darkTheme = false) {
        WeatherDetailsCard(metricLabel = "Humidity", metricValue = "72%")
    }
}

@Composable
@Preview(name = "Dark")
fun WeatherDetailsCardDarkPreview() {
    ClyroTheme(darkTheme = true) {
        WeatherDetailsCard(metricLabel = "Humidity", metricValue = "3 · Moderate")
    }
}

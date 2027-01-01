package com.mmdpuff.clyro.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mmdpuff.clyro.R
import com.mmdpuff.clyro.data.dto.HourlyDetailItemDTO
import com.mmdpuff.clyro.ui.theme.ClyroTheme


@Composable
fun HourlyDetails(
    modifier: Modifier = Modifier,
    items: List<HourlyDetailItemDTO>
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = MaterialTheme.colorScheme.surface
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = stringResource(R.string.HourlyDetails),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
            ) {
                Text(
                    "Time",
                    Modifier.weight(0.9f),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    "Temp.",
                    Modifier.weight(0.8f),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    "Wind",
                    Modifier.weight(1.5f),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    "Humidity",
                    Modifier.weight(1f),
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.End
                )
            }

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)
            )

            items.forEachIndexed { _, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 5.dp)
                ) {
                    Text(
                        item.time,
                        Modifier.weight(0.9f),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        item.temperature,
                        Modifier.weight(0.8f),
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Text(
                        item.wind,
                        Modifier.weight(1.5f),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1
                    )

                    Text(
                        item.humidity,
                        Modifier.weight(1f),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurface,
                        textAlign = TextAlign.End
                    )
                }
            }
        }
    }
}

@Preview(name = "Light")
@Composable
private fun HourlyDetailsLightPreview() {
    ClyroTheme(darkTheme = false) {
        HourlyDetails(
            items = listOf(
                HourlyDetailItemDTO("09:00", "17°", "W 14 km/h", "74%"),
                HourlyDetailItemDTO("10:00", "18°", "W 18 km/h", "70%"),
                HourlyDetailItemDTO("11:00", "19°", "WNW 20 km/h", "68%"),
                HourlyDetailItemDTO("12:00", "20°", "WNW 16 km/h", "65%"),
                HourlyDetailItemDTO("13:00", "21°", "W 12 km/h", "62%")
            )
        )
    }
}

@Preview(name = "Dark")
@Composable
private fun HourlyDetailsDarkPreview() {
    ClyroTheme(darkTheme = true) {
        HourlyDetails(
            items = listOf(
                HourlyDetailItemDTO("09:00", "17°", "W 14 km/h", "74%"),
                HourlyDetailItemDTO("10:00", "18°", "W 18 km/h", "70%"),
                HourlyDetailItemDTO("11:00", "19°", "WNW 20 km/h", "68%"),
                HourlyDetailItemDTO("12:00", "20°", "WNW 16 km/h", "65%"),
                HourlyDetailItemDTO("13:00", "21°", "W 12 km/h", "62%")
            )
        )
    }
}

package com.mmdpuff.clyro.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mmdpuff.clyro.ui.theme.ClyroTheme


@Composable
fun AirQualityCard(
    epaIndex: Int,
    modifier: Modifier = Modifier
) {
    val info = getAirQualityInfo(epaIndex)

    val colors = listOf(
        Color(0xFF4CAF91),
        Color(0xFFE2C45B),
        Color(0xFFE69B5C),
        Color(0xFFD97982),
        Color(0xFFAD83B5),
        Color(0xFF987080)
    )
    val textColor =
        listOf(
            Color(0xFF176347),
            Color(0xFFEEB70F),
            Color(0xFFF68222),
            Color(0xFFE32539),
            Color(0xFF42164B),
            Color(0xFF421728)
        )
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(MaterialTheme.shapes.medium)
            .background(info.background)
            .padding(20.dp)
    ) {
        Text(
            text = "US EPA CATEGORY",
            style = MaterialTheme.typography.labelMedium,
            color = textColor[epaIndex-1]
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = info.title,
            style = MaterialTheme.typography.displayMedium,
            color = textColor[epaIndex-1]
        )

        Text(
            text = "Category $epaIndex of 6",
            style = MaterialTheme.typography.bodyMedium,
            color = textColor[epaIndex-1]
        )

        Spacer(Modifier.height(16.dp))

        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            colors.forEachIndexed { index, color ->
                Column(
                    Modifier
                        .weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(5.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(if (index == epaIndex - 1) 10.dp else 6.dp)
                            .background(color, CircleShape)
                    )
                    Text(
                        "${index + 1}",
                        color = Color(0xFF17634C),
                        style = MaterialTheme.typography.labelLarge,
                    )


                }
            }
        }

    }
}

@Preview(name = "Light")
@Composable
fun AirQualityCardLightPreview(modifier: Modifier = Modifier) {
    ClyroTheme(darkTheme = false) {
        AirQualityCard(epaIndex = 1)
    }
}

@Preview(name = "Dark")
@Composable
fun AirQualityCardDarkPreview(modifier: Modifier = Modifier) {
    ClyroTheme(darkTheme = true) {
        AirQualityCard(epaIndex = 6)
    }
}

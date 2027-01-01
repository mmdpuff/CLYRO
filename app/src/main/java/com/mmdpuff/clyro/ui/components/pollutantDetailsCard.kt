package com.mmdpuff.clyro.ui.components


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mmdpuff.clyro.ui.theme.ClyroTheme

@Composable
fun PollutantDetailsCard(
    modifier: Modifier = Modifier,
    pollutantSymbol: String,
    pollutantValue: String,
    pollutantName: String
) {
    Box(
        modifier
            .background(
                color = MaterialTheme.colorScheme.surface,
                shape = MaterialTheme.shapes.small
            )
            .padding(12.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(
                pollutantSymbol,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                pollutantValue,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            Text(
                pollutantName,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

    }
}

@Composable
@Preview(name = "Light")
fun PollutantDetailsCardLightPreview() {
    ClyroTheme(darkTheme = false) {
        PollutantDetailsCard(pollutantSymbol = "PM₂.₅", pollutantValue = "72%", pollutantName = "")
    }
}

@Composable
@Preview(name = "Dark")
fun PollutantDetailsCardDarkPreview() {
    ClyroTheme(darkTheme = true) {
        PollutantDetailsCard(
            pollutantSymbol = "PM₁₀",
            pollutantValue = "3 · Moderate",
            pollutantName = ""
        )
    }
}

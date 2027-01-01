package com.mmdpuff.clyro.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mmdpuff.clyro.R
import com.mmdpuff.clyro.ui.theme.ClyroTheme


@Composable
fun OpenAstronomy(modifier: Modifier = Modifier, sunset: String) {
    Box(
        modifier
            .fillMaxWidth()
            .background(
                MaterialTheme.colorScheme.primaryContainer,
                shape = MaterialTheme.shapes.small
            )
            .padding(20.dp)
    ) {
        Row(
            Modifier.fillMaxWidth(),
            Arrangement.spacedBy(5.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(R.drawable.mooniconpath),
                contentDescription = null,
                Modifier.width(12.51.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Text(
                "Sun & moon",
                modifier = Modifier.weight(1f),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                "$sunset sunset",
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary
            )
            Icon(
                Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = null,
                Modifier.width(15.dp),
                tint = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

@Composable
@Preview(name = "Light")
fun OpenAstronomyLightPreview(modifier: Modifier = Modifier) {
    ClyroTheme(darkTheme = false) {
        OpenAstronomy(sunset = "")
    }
}

@Composable
@Preview(name = "Light")
fun OpenAstronomyDarkPreview(modifier: Modifier = Modifier) {
    ClyroTheme(darkTheme = true) {
        OpenAstronomy(sunset = "")
    }
}

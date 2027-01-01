package com.mmdpuff.clyro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.mmdpuff.clyro.features.airQuality.AirQualityScreen
import com.mmdpuff.clyro.ui.theme.ClyroTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ClyroTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AirQualityScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

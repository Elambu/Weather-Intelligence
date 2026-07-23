package com.elam.weatherintelligence

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.elam.weatherintelligence.navigation.AppNavHost
import com.elam.weatherintelligence.ui.theme.WeatherIntelligenceTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            WeatherIntelligenceTheme {
                enableEdgeToEdge()
                AppNavHost()
            }
        }
    }
}
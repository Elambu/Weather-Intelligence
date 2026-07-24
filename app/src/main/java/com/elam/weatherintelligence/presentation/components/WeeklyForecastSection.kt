package com.elam.weatherintelligence.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.elam.weatherintelligence.domain.model.DailyWeather

@Composable
fun WeeklyForecastSection(
    daily: List<DailyWeather>
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Text(
            text = "7-Day Forecast",
            color = Color.White,
            style = MaterialTheme.typography.titleLarge
        )

        daily.forEach {

            DailyForecastItem(weather = it)

        }
    }
}
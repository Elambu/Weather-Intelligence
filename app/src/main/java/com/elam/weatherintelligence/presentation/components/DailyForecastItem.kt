package com.elam.weatherintelligence.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.elam.weatherintelligence.domain.model.DailyWeather

@Composable
fun DailyForecastItem(
    weather: DailyWeather
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Text(
                text = weather.date,
                modifier = Modifier.weight(1f)
            )

            AsyncImage(
                model = weather.icon,
                contentDescription = null,
                modifier = Modifier.size(40.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Text("${weather.maxTemp.toInt()}°")

            Spacer(modifier = Modifier.width(8.dp))

            Text("${weather.minTemp.toInt()}°")
        }
    }
}
package com.elam.weatherintelligence.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.elam.weatherintelligence.domain.model.Weather

@Composable
fun WeatherHighlightsSection(
    weather: Weather
) {

    val items = listOf(
        Triple("💧", "Humidity", "${weather.humidity}%"),
        Triple("🌡", "Feels Like", "${weather.feelsLike.toInt()}°"),
        Triple("🌬", "Wind", "${weather.windSpeed} km/h")
    )

    LazyVerticalGrid(
        columns = GridCells.Fixed(3),
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        userScrollEnabled = false
    ) {

        items(items) { item ->

            HighlightCard(
                emoji = item.first,
                title = item.second,
                value = item.third
            )
        }
    }
}
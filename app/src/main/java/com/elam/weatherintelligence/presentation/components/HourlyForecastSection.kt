package com.elam.weatherintelligence.presentation.components

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.elam.weatherintelligence.domain.model.HourlyWeather

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun HourlyForecastSection(
    hourly: List<HourlyWeather>
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(hourly) { item ->
            HourlyForecastItem(item)
        }
    }
}
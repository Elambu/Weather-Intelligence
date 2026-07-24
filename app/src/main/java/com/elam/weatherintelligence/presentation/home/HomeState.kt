package com.elam.weatherintelligence.presentation.home

import com.elam.weatherintelligence.domain.model.DailyWeather
import com.elam.weatherintelligence.domain.model.HourlyWeather
import com.elam.weatherintelligence.domain.model.Weather

data class HomeState(
    val isLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val weather: Weather? = null,
    val hourly: List<HourlyWeather> = emptyList(),
    val daily: List<DailyWeather> = emptyList(),
    val error: String? = null
)
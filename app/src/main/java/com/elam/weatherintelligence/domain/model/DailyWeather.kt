package com.elam.weatherintelligence.domain.model

data class DailyWeather(
    val date: String,
    val maxTemp: Double,
    val minTemp: Double,
    val condition: String,
    val icon: String
)
package com.elam.weatherintelligence.domain.model

data class HourlyWeather(
    val time: String,
    val temperature: Double,
    val icon: String
)
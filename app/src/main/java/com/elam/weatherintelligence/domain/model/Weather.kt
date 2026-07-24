package com.elam.weatherintelligence.domain.model

data class Weather(

    val city: String,

    val country: String,

    val temperature: Double,

    val feelsLike: Double,

    val humidity: Int,

    val windSpeed: Double,

    val condition: String,

    val icon: String,

    val updatedAt: Long,

    val hourly: List<HourlyWeather> = emptyList(),

    val daily: List<DailyWeather> = emptyList()
)
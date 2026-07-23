package com.elam.weatherintelligence.data.remote.dto

import com.google.gson.annotations.SerializedName

data class CurrentWeatherDto(

    @SerializedName("temp_c")
    val temperature: Double,

    @SerializedName("humidity")
    val humidity: Int,

    @SerializedName("wind_kph")
    val windSpeed: Double,

    @SerializedName("feelslike_c")
    val feelsLike: Double,

    @SerializedName("condition")
    val condition: ConditionDto
)
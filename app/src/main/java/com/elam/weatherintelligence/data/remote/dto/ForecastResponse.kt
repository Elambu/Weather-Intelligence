package com.elam.weatherintelligence.data.remote.dto

import com.google.gson.annotations.SerializedName
import java.util.concurrent.locks.Condition

data class ForecastResponse(
    @SerializedName("location")
    val location: LocationDto,

    @SerializedName("current")
    val current: CurrentWeatherDto,

    @SerializedName("forecast")
    val forecast: ForecastDto

)

data class Forecast(
    @SerializedName("forecastday")
    val forecastDays: List<ForecastDay>
)

data class ForecastDay(
    val date: String,
    val hour: List<Hour>
)

data class Hour(
    @SerializedName("time")
    val time: String,

    @SerializedName("temp_c")
    val temperature: Double,

    val condition: Condition
)
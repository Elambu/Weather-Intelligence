package com.elam.weatherintelligence.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ForecastDto(

    @SerializedName("forecastday")
    val forecastDays: List<ForecastDayDto>
)
package com.elam.weatherintelligence.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ForecastDayDto(

    @SerializedName("date")
    val date: String,

    @SerializedName("day")
    val day: DayDto,

    @SerializedName("hour")
    val hours: List<HourDto>
)
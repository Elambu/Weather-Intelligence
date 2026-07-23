package com.elam.weatherintelligence.data.remote.dto

import com.google.gson.annotations.SerializedName

data class DayDto(

    @SerializedName("maxtemp_c")
    val maxTemp: Double,

    @SerializedName("mintemp_c")
    val minTemp: Double,

    @SerializedName("condition")
    val condition: ConditionDto
)
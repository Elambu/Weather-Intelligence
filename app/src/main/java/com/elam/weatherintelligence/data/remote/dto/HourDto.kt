package com.elam.weatherintelligence.data.remote.dto

import com.google.gson.annotations.SerializedName

data class HourDto(

    @SerializedName("time")
    val time: String,

    @SerializedName("temp_c")
    val temperature: Double,

    @SerializedName("condition")
    val condition: ConditionDto
)
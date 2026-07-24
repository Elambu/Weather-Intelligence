package com.elam.weatherintelligence.data.remote.dto

import com.google.gson.annotations.SerializedName

data class LocationDto(

    @SerializedName("name")
    val name: String,

    @SerializedName("country")
    val country: String,

    @SerializedName("lat")
    val latitude: Double,

    @SerializedName("lon")
    val longitude: Double,

    @SerializedName("localtime")
    val localTime: String
)
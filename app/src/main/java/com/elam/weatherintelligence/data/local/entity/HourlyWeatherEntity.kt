package com.elam.weatherintelligence.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hourly_weather")
data class HourlyWeatherEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val city: String,

    val time: String,

    val temperature: Double,

    val icon: String
)
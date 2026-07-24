package com.elam.weatherintelligence.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "daily_weather")
data class DailyWeatherEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val city: String,

    val date: String,

    val maxTemp: Double,

    val minTemp: Double,

    val condition: String,

    val icon: String
)
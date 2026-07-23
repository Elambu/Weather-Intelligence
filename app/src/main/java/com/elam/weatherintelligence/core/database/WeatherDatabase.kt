package com.elam.weatherintelligence.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.elam.weatherintelligence.data.local.dao.HourlyWeatherDao
import com.elam.weatherintelligence.data.local.dao.WeatherDao
import com.elam.weatherintelligence.data.local.entity.HourlyWeatherEntity
import com.elam.weatherintelligence.data.local.entity.WeatherEntity

@Database(
    entities = [
        WeatherEntity::class,
        HourlyWeatherEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class WeatherDatabase : RoomDatabase() {

    abstract fun weatherDao(): WeatherDao

    abstract fun hourlyWeatherDao(): HourlyWeatherDao
}
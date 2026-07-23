package com.elam.weatherintelligence.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.elam.weatherintelligence.data.local.entity.HourlyWeatherEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface HourlyWeatherDao {

    @Query("SELECT * FROM hourly_weather WHERE city = :city")
    fun getHourlyWeather(city: String): Flow<List<HourlyWeatherEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<HourlyWeatherEntity>)

    @Query("DELETE FROM hourly_weather WHERE city = :city")
    suspend fun clear(city: String)
}
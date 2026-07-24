package com.elam.weatherintelligence.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.elam.weatherintelligence.data.local.entity.DailyWeatherEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface DailyWeatherDao {

    @Query("SELECT * FROM daily_weather WHERE city = :city")
    fun getDailyWeather(city: String): Flow<List<DailyWeatherEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<DailyWeatherEntity>)

    @Query("DELETE FROM daily_weather")
    suspend fun clear()
}
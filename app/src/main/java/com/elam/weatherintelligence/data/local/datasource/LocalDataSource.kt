package com.elam.weatherintelligence.data.local.datasource

import com.elam.weatherintelligence.data.local.dao.DailyWeatherDao
import com.elam.weatherintelligence.data.local.dao.HourlyWeatherDao
import com.elam.weatherintelligence.data.local.dao.WeatherDao
import com.elam.weatherintelligence.data.local.entity.DailyWeatherEntity
import com.elam.weatherintelligence.data.local.entity.HourlyWeatherEntity
import com.elam.weatherintelligence.data.local.entity.WeatherEntity
import jakarta.inject.Inject

class LocalDataSource @Inject constructor(
    private val weatherDao: WeatherDao,
    private val hourlyWeatherDao: HourlyWeatherDao,
    private val dailyWeatherDao: DailyWeatherDao
) {

    fun getWeather() = weatherDao.getWeather()

    fun getHourlyWeather(city: String) =
        hourlyWeatherDao.getHourlyWeather(city)

    suspend fun saveWeather(weather: WeatherEntity) =
        weatherDao.insertWeather(weather)

    suspend fun saveHourlyWeather(items: List<HourlyWeatherEntity>) =
        hourlyWeatherDao.insertAll(items)

    suspend fun clearHourlyWeather() =
        hourlyWeatherDao.clear()

    fun getDailyWeather(city: String) =
        dailyWeatherDao.getDailyWeather(city)


    suspend fun saveDailyWeather(items: List<DailyWeatherEntity>) =
        dailyWeatherDao.insertAll(items)

    suspend fun clearDailyWeather() =
        dailyWeatherDao.clear()
}
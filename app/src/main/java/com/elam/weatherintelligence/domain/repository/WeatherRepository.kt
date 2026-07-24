package com.elam.weatherintelligence.domain.repository

import com.elam.weatherintelligence.domain.model.Weather
import kotlinx.coroutines.flow.Flow

interface WeatherRepository {

    fun getWeather(): Flow<Weather>

    suspend fun refreshWeather(city: String)
}
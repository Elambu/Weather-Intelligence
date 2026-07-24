package com.elam.weatherintelligence.data.repository

import com.elam.weatherintelligence.core.common.Constants
import com.elam.weatherintelligence.data.local.datasource.LocalDataSource
import com.elam.weatherintelligence.data.mapper.toDailyEntities
import com.elam.weatherintelligence.data.mapper.toDomain
import com.elam.weatherintelligence.data.mapper.toEntity
import com.elam.weatherintelligence.data.mapper.toHourlyEntities
import com.elam.weatherintelligence.data.remote.api.WeatherApi
import com.elam.weatherintelligence.domain.model.Weather
import com.elam.weatherintelligence.domain.repository.WeatherRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest

class WeatherRepositoryImpl @Inject constructor(
    private val api: WeatherApi,
    private val localDataSource: LocalDataSource
) : WeatherRepository {



    override fun getWeather(): Flow<Weather> {

        return localDataSource
            .getWeather()
            .filterNotNull()
            .flatMapLatest { weatherEntity ->

                combine(
                    localDataSource.getHourlyWeather(weatherEntity.city),
                    localDataSource.getDailyWeather(weatherEntity.city)
                ) { hourlyEntities, dailyEntities ->

                    weatherEntity.toDomain().copy(
                        hourly = hourlyEntities.map { it.toDomain() },
                        daily = dailyEntities.map { it.toDomain() }
                    )
                }
            }
    }

    override suspend fun refreshWeather(city: String) {
        try {

            val response = api.getForecast(
                apiKey = Constants.API_KEY,
                city = city
            )

            localDataSource.saveWeather(response.toEntity())

            localDataSource.clearHourlyWeather()
            localDataSource.saveHourlyWeather(response.toHourlyEntities())

            localDataSource.clearDailyWeather()
            localDataSource.saveDailyWeather(response.toDailyEntities())

        } catch (e: Exception) {
            e.printStackTrace()
        }
    }


}
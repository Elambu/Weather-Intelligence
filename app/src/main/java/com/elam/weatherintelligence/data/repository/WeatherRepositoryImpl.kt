package com.elam.weatherintelligence.data.repository

import com.elam.weatherintelligence.core.common.Constants
import com.elam.weatherintelligence.data.local.datasource.LocalDataSource
import com.elam.weatherintelligence.data.mapper.toDomain
import com.elam.weatherintelligence.data.mapper.toEntity
import com.elam.weatherintelligence.data.mapper.toHourlyEntities
import com.elam.weatherintelligence.data.remote.api.WeatherApi
import com.elam.weatherintelligence.domain.model.Weather
import com.elam.weatherintelligence.domain.repository.WeatherRepository
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.map

class WeatherRepositoryImpl @Inject constructor(
    private val api: WeatherApi,
    private val localDataSource: LocalDataSource
) : WeatherRepository {

    override fun getWeather(): Flow<Weather> {

        return localDataSource
            .getWeather()
            .filterNotNull()
            .flatMapLatest { weather ->

                localDataSource.getHourlyWeather(weather.city)
                    .map { hourly ->

                        weather.toDomain().copy(
                            hourly = hourly.map { it.toDomain() }
                        )
                    }
            }
    }

    override suspend fun refreshWeather(city: String) {

        val response = api.getForecast(
            apiKey = Constants.API_KEY,
            city = city
        )

        localDataSource.saveWeather(response.toEntity())

        localDataSource.clearHourlyWeather(city)

        localDataSource.saveHourlyWeather(
            response.toHourlyEntities()
        )
    }
}
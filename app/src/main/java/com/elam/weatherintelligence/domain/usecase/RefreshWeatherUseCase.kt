package com.elam.weatherintelligence.domain.usecase

import com.elam.weatherintelligence.domain.repository.WeatherRepository
import jakarta.inject.Inject

class RefreshWeatherUseCase @Inject constructor(
    private val repository: WeatherRepository
) {

    suspend operator fun invoke(city: String) {
        repository.refreshWeather(city)
    }
}
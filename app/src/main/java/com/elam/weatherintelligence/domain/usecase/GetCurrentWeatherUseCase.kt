package com.elam.weatherintelligence.domain.usecase

import com.elam.weatherintelligence.domain.repository.WeatherRepository
import jakarta.inject.Inject

class GetWeatherUseCase @Inject constructor(
    private val repository: WeatherRepository
) {

    operator fun invoke() =
        repository.getWeather()
}
package com.elam.weatherintelligence.domain.usecase

import com.elam.weatherintelligence.domain.repository.WeatherRepository
import javax.inject.Inject

class GetWeatherUseCase @Inject constructor(
    private val repository: WeatherRepository
) {

    operator fun invoke() =
        repository.getWeather()
}
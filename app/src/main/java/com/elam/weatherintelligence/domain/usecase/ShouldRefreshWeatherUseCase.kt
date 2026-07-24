package com.elam.weatherintelligence.domain.usecase

import javax.inject.Inject

class ShouldRefreshWeatherUseCase @Inject constructor() {

    operator fun invoke(lastUpdated: Long): Boolean {

        val thirtyMinutes = 30 * 60 * 1000L

        return System.currentTimeMillis() - lastUpdated > thirtyMinutes
    }
}
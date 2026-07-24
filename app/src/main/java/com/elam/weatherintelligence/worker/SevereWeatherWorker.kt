package com.elam.weatherintelligence.worker

import android.Manifest
import android.content.Context
import androidx.annotation.RequiresPermission
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.elam.weatherintelligence.domain.repository.WeatherRepository
import com.elam.weatherintelligence.notification.NotificationHelper
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.flow.first

@HiltWorker
class SevereWeatherWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val repository: WeatherRepository
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {

        val city = inputData.getString("city") ?: return Result.success()

        repository.refreshWeather(city)

        val weather = repository.getWeather().first()

        if (weather.condition.contains("Mist", true) ||
            weather.condition.contains("thunder", true) ||
            weather.condition.contains("heavy rain", true)) {

            NotificationHelper(applicationContext)
                .showSevereWeather(weather)

        }

        return Result.success()
    }
}
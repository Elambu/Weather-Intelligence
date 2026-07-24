package com.elam.weatherintelligence.worker

import android.content.Context
import androidx.work.*
import java.util.concurrent.TimeUnit

object WorkManagerHelper {

    fun scheduleWeatherSync(
        context: Context,
        city: String
    ) {

        val constraints = Constraints.Builder()
            .setRequiredNetworkType(NetworkType.CONNECTED)
            .build()

        val input = workDataOf(
            WeatherSyncWorker.KEY_CITY to city
        )

        val request =
            PeriodicWorkRequestBuilder<WeatherSyncWorker>(
                30,
                TimeUnit.SECONDS
            )
                .setInputData(input)
                .setConstraints(constraints)
                .build()

        WorkManager.getInstance(context)
            .enqueueUniquePeriodicWork(
                "weather_sync",
                ExistingPeriodicWorkPolicy.UPDATE,
                request
            )
    }
}
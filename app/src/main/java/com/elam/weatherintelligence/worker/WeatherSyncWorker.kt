package com.elam.weatherintelligence.worker

import androidx.hilt.work.HiltWorker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.elam.weatherintelligence.domain.usecase.RefreshWeatherUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import timber.log.Timber

@HiltWorker
class WeatherSyncWorker @AssistedInject constructor(

    @Assisted
    appContext: Context,

    @Assisted
    params: WorkerParameters,

    private val refreshWeatherUseCase: RefreshWeatherUseCase

) : CoroutineWorker(appContext, params) {

    override suspend fun doWork(): Result {

        return try {

            val city = inputData.getString(KEY_CITY) ?: "Chennai"

            refreshWeatherUseCase(city)

            Timber.d("Weather sync successful")

            Result.success()

        } catch (e: Exception) {

            Timber.e(e)

            Result.retry()
        }
    }

    companion object {
        const val KEY_CITY = "city"
    }
}
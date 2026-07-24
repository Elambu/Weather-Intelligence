package com.elam.weatherintelligence.worker

import android.content.Context
import android.util.Log
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.room.Room
import com.elam.weatherintelligence.core.common.Constants
import com.elam.weatherintelligence.core.database.WeatherDatabase
import com.elam.weatherintelligence.data.local.datasource.LocalDataSource
import com.elam.weatherintelligence.data.remote.api.WeatherApi
import com.elam.weatherintelligence.data.repository.WeatherRepositoryImpl
import com.elam.weatherintelligence.notification.NotificationHelper
import kotlinx.coroutines.flow.first
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class SevereWeatherWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {

        return try {

            val city = inputData.getString("city") ?: "Chennai"

            Log.d("WORKER", "Checking weather for $city")

            // Retrofit
            val client = OkHttpClient.Builder()
                .addInterceptor(
                    HttpLoggingInterceptor().apply {
                        level = HttpLoggingInterceptor.Level.BODY
                    }
                )
                .build()

            val retrofit = Retrofit.Builder()
                .baseUrl(Constants.BASE_URL)
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build()

            val api = retrofit.create(WeatherApi::class.java)

            // Room
            val database = Room.databaseBuilder(
                applicationContext,
                WeatherDatabase::class.java,
                "weather.db"
            ).build()

            val localDataSource = LocalDataSource(
                database.weatherDao(),
                database.hourlyWeatherDao(),
                database.dailyWeatherDao()
            )

            val repository = WeatherRepositoryImpl(
                api,
                localDataSource
            )

            repository.refreshWeather(city)

            val weather = repository.getWeather().first()

            Log.d("WORKER", "Condition = ${weather.condition}")

            val condition = weather.condition.lowercase()

            if (
                "rain" in condition ||
                "thunder" in condition ||
                "storm" in condition ||
                "mist" in condition ||
                "fog" in condition
            ) {

                NotificationHelper(applicationContext)
                    .showSevereWeather(weather)

                Log.d("WORKER", "Notification sent")
            }

            Result.success()

        } catch (e: Exception) {

            Log.e("WORKER", "Worker failed", e)

            Result.retry()
        }
    }
}
package com.elam.weatherintelligence

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.elam.weatherintelligence.navigation.AppNavHost
import com.elam.weatherintelligence.ui.theme.WeatherIntelligenceTheme
import com.elam.weatherintelligence.worker.SevereWeatherWorker
import com.elam.weatherintelligence.worker.WorkManagerHelper
import dagger.hilt.android.AndroidEntryPoint
import java.util.concurrent.TimeUnit

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    private val notificationPermissionLauncher =
        registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { granted ->

            if (granted) {
            }
        }
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        createNotificationChannel()
        installSplashScreen()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

            notificationPermissionLauncher.launch(
                Manifest.permission.POST_NOTIFICATIONS
            )
        }
        setContent {
            WeatherIntelligenceTheme {
                enableEdgeToEdge()
                AppNavHost()
            }
        }

        WorkManagerHelper.scheduleWeatherSync(
            context = this,
            city = "Chennai"
        )

        val work = PeriodicWorkRequestBuilder<SevereWeatherWorker>(
            15,
            TimeUnit.MINUTES
        ).build()

        WorkManager.getInstance(this)
            .enqueueUniquePeriodicWork(
                "weather_alert",
                ExistingPeriodicWorkPolicy.UPDATE,
                work
            )


    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun createNotificationChannel() {

        val channel = NotificationChannel(
            "weather_channel",
            "Weather Alerts",
            NotificationManager.IMPORTANCE_HIGH
        )

        getSystemService(NotificationManager::class.java)
            .createNotificationChannel(channel)
    }
}
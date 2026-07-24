package com.elam.weatherintelligence.notification

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.elam.weatherintelligence.R
import com.elam.weatherintelligence.domain.model.Weather

class NotificationHelper(
    private val context: Context
) {

    fun showSevereWeather(weather: Weather) {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

            if (ContextCompat.checkSelfPermission(
                    context,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                return
            }
        }

        val notification =
            NotificationCompat.Builder(
                context,
                "weather_channel"
            )
                .setSmallIcon(R.drawable.weather_logo)
                .setContentTitle("⚠ Severe Weather Alert")
                .setContentText(
                    "${weather.condition} expected in ${weather.city}"
                )
                .setPriority(NotificationCompat.PRIORITY_HIGH)
                .setAutoCancel(true)
                .build()

        NotificationManagerCompat
            .from(context)
            .notify(1001, notification)
    }
}
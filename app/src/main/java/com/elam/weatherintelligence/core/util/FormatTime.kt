package com.elam.weatherintelligence.core.util

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
fun formatTime(time: String): String {

    val inputFormatter =
        DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")

    val outputFormatter =
        DateTimeFormatter.ofPattern("hh a")

    return LocalDateTime
        .parse(time, inputFormatter)
        .format(outputFormatter)
}
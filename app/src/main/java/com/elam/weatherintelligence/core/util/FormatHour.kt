package com.elam.weatherintelligence.core.util

import android.os.Build
import androidx.annotation.RequiresApi
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
fun formatHour(time: String): String {

    val inputFormatter = DateTimeFormatter.ofPattern(
        "yyyy-MM-dd HH:mm",
        Locale.getDefault()
    )

    val outputFormatter = DateTimeFormatter.ofPattern(
        "h a",
        Locale.getDefault()
    )

    return LocalDateTime
        .parse(time, inputFormatter)
        .format(outputFormatter)
}
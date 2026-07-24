package com.elam.weatherintelligence.ui.theme

import androidx.compose.ui.graphics.Color


object WeatherThemeProvider {

    fun background(condition: String): List<Color> {

        val weather = condition.lowercase()

        return when {

            weather.contains("thunder") ||
                    weather.contains("storm") ->
                WeatherColors.Storm

            weather.contains("rain") ||
                    weather.contains("drizzle") ||
                    weather.contains("light rain") ||
                    weather.contains("Patchy rain nearby") ||
                    weather.contains("shower") ->
                WeatherColors.Rainy


            weather.contains("sunny") ||
                    weather.contains("clear") ->
                WeatherColors.Sunny

            weather.contains("cloud") ||
                    weather.contains("overcast") ->
                WeatherColors.Cloudy

            weather.contains("mist") ||
                    weather.contains("fog") ->
                WeatherColors.Cloudy

            else ->
                WeatherColors.Cloudy
        }
    }
}
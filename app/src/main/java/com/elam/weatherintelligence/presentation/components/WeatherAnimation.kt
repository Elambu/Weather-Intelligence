package com.elam.weatherintelligence.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.getValue
import com.airbnb.lottie.compose.*

@Composable
fun WeatherAnimation(
    condition: String,
    modifier: Modifier = Modifier
) {

    val animation = when {
        condition.contains("sun", true) -> "sunny.json"
        condition.contains("cloud", true) -> "cloudy.json"
        condition.contains("rain", true) -> "rain.json"
        condition.contains("Light rain", true) -> "rain.json"
        condition.contains("storm", true) -> "storm.json"
        condition.contains("snow", true) -> "snow.json"
        condition.contains("mist", true) -> "mist.json"
        else -> "sunny.json"
    }

    val composition by rememberLottieComposition(
        LottieCompositionSpec.Asset(animation)
    )

    LottieAnimation(
        composition = composition,
        iterations = LottieConstants.IterateForever,
        modifier = modifier.size(180.dp)
    )
}
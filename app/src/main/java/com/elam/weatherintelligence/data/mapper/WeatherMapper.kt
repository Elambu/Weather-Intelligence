package com.elam.weatherintelligence.data.mapper

import com.elam.weatherintelligence.data.local.entity.DailyWeatherEntity
import com.elam.weatherintelligence.data.local.entity.HourlyWeatherEntity
import com.elam.weatherintelligence.data.local.entity.WeatherEntity
import com.elam.weatherintelligence.data.remote.dto.ForecastResponse
import com.elam.weatherintelligence.domain.model.DailyWeather
import com.elam.weatherintelligence.domain.model.HourlyWeather
import com.elam.weatherintelligence.domain.model.Weather

fun ForecastResponse.toEntity() = WeatherEntity(
    city = location.name,
    country = location.country,
    temperature = current.temperature,
    feelsLike = current.feelsLike,
    humidity = current.humidity,
    windSpeed = current.windSpeed,
    condition = current.condition.text,
    icon = "https:${current.condition.icon}",
    updatedAt = System.currentTimeMillis()
)

fun WeatherEntity.toDomain() = Weather(
    city = city,
    country = country,
    temperature = temperature,
    feelsLike = feelsLike,
    humidity = humidity,
    windSpeed = windSpeed,
    condition = condition,
    icon = icon,
    updatedAt = updatedAt
)

fun HourlyWeatherEntity.toDomain() = HourlyWeather(
    time = time,
    temperature = temperature,
    icon = icon
)


fun ForecastResponse.toHourlyEntities(): List<HourlyWeatherEntity> {

    return forecast.forecastDays.first().hours.map { hour ->

        HourlyWeatherEntity(
            city = location.name,
            time = hour.time,
            temperature = hour.temperature,
            icon = "https:${hour.condition.icon}"
        )
    }
}

fun ForecastResponse.toDailyEntities(): List<DailyWeatherEntity> {

    return forecast.forecastDays.map { day ->

        DailyWeatherEntity(
            city = location.name,
            date = day.date,
            maxTemp = day.day.maxTemp,
            minTemp = day.day.minTemp,
            condition = day.day.condition.text,
            icon = "https:${day.day.condition.icon}"
        )
    }
}

fun DailyWeatherEntity.toDomain() = DailyWeather(
    date = date,
    maxTemp = maxTemp,
    minTemp = minTemp,
    condition = condition,
    icon = icon
)



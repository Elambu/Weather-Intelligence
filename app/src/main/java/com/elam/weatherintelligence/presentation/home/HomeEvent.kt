package com.elam.weatherintelligence.presentation.home

sealed interface HomeEvent {
    data class LoadWeather(val city: String) : HomeEvent
    data object Refresh : HomeEvent
    data object LoadCurrentLocation : HomeEvent
}
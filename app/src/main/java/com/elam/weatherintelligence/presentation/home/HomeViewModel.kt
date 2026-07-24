package com.elam.weatherintelligence.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.elam.weatherintelligence.core.location.LocationTracker
import com.elam.weatherintelligence.domain.usecase.GetWeatherUseCase
import com.elam.weatherintelligence.domain.usecase.RefreshWeatherUseCase
import com.elam.weatherintelligence.domain.usecase.ShouldRefreshWeatherUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getWeatherUseCase: GetWeatherUseCase,
    private val refreshWeatherUseCase: RefreshWeatherUseCase,
    private val shouldRefreshWeatherUseCase: ShouldRefreshWeatherUseCase,
    private val locationTracker: LocationTracker
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState(isLoading = true))
    val state: StateFlow<HomeState> = _state.asStateFlow()

    private var currentCity = "Chennai"

    init {

        refresh("Chennai")
        viewModelScope.launch {

            getWeatherUseCase().collect { weather ->

                if (shouldRefreshWeatherUseCase(weather.updatedAt)) {
                    refresh(weather.city)
                }
                _state.update {
                    it.copy(
                        weather = weather,
                        hourly = weather.hourly,
                        daily = weather.daily,
                        isLoading = false
                    )
                }

            }
        }



    }

    fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.LoadWeather -> {
                currentCity = event.city
                loadWeather(currentCity)
            }

            HomeEvent.Refresh -> {
               refresh(currentCity)
            }

            HomeEvent.LoadCurrentLocation -> {
                loadCurrentLocation()
            }
        }
    }

    private fun loadWeather(city: String) {

        viewModelScope.launch {

            refresh(city)

            getWeatherUseCase().collect { weather ->

                _state.update {
                    it.copy(
                        weather = weather,
                        hourly = weather.hourly,
                        daily = weather.daily,
                        isLoading = false,
                        error = null
                    )
                }
            }
        }
    }

    private fun refresh(city: String) {

        viewModelScope.launch {

            _state.update {
                it.copy(isRefreshing = true)
            }

            try {

                refreshWeatherUseCase(city)

            } catch (e: Exception) {

                _state.update {
                    it.copy(error = e.message)
                }

            } finally {

                _state.update {
                    it.copy(isRefreshing = false)
                }
            }
        }
    }


    private fun loadCurrentLocation() {

        viewModelScope.launch {

            val location = locationTracker.getCurrentLocation()

            if (location != null) {

                val query = "${location.latitude},${location.longitude}"

                currentCity = query
                refresh(query)

            } else {

                _state.update {
                    it.copy(error = "Unable to get current location")
                }
            }
        }
    }
}
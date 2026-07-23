package com.elam.weatherintelligence.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.elam.weatherintelligence.domain.usecase.GetWeatherUseCase
import com.elam.weatherintelligence.domain.usecase.RefreshWeatherUseCase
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
    private val refreshWeatherUseCase: RefreshWeatherUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState(isLoading = true))
    val state: StateFlow<HomeState> = _state.asStateFlow()

    private var currentCity = "Chennai"

    init {

        viewModelScope.launch {

            getWeatherUseCase().collect { weather ->

                _state.update {

                    it.copy(
                        weather = weather,
                        hourly = weather.hourly,
                        isLoading = false
                    )
                }
            }
        }

        refresh("Chennai")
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
        }
    }

    private fun loadWeather(city: String) {

        viewModelScope.launch {

            refresh(city)

            getWeatherUseCase().collect { weather ->

                _state.update {
                    it.copy(
                        isLoading = false,
                        weather = weather,
                        error = null
                    )
                }
            }
        }
    }

    private fun refresh(city: String) {

        viewModelScope.launch {

            try {
                refreshWeatherUseCase(city)
            } catch (e: Exception) {

                _state.update {
                    it.copy(
                        isLoading = false,
                        error = e.message
                    )
                }
            }
        }
    }
}
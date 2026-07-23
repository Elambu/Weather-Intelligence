package com.elam.weatherintelligence.presentation.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.elam.weatherintelligence.domain.usecase.RefreshWeatherUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val refreshWeatherUseCase: RefreshWeatherUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(SearchState())
    val state = _state.asStateFlow()

    fun onEvent(event: SearchEvent) {

        when (event) {

            is SearchEvent.QueryChanged -> {
                _state.update {
                    it.copy(query = event.query)
                }
            }

            SearchEvent.Search -> {

                viewModelScope.launch {

                    _state.update {
                        it.copy(isLoading = true)
                    }

                    try {

                        refreshWeatherUseCase(state.value.query)

                    } finally {

                        _state.update {
                            it.copy(isLoading = false)
                        }
                    }
                }
            }
        }
    }
}
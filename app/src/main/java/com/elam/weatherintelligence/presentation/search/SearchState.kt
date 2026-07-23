package com.elam.weatherintelligence.presentation.search

data class SearchState(
    val query: String = "",
    val isLoading: Boolean = false,
    val error: String? = null
)
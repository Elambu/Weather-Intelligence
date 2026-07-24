package com.elam.weatherintelligence.presentation.search

sealed interface SearchEvent {

    data class QueryChanged(
        val query: String
    ) : SearchEvent

    data object Search : SearchEvent
}
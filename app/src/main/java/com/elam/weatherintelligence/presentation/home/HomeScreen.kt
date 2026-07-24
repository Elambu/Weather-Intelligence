package com.elam.weatherintelligence.presentation.home

import android.Manifest
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.navigation.NavController
import com.elam.weatherintelligence.navigation.Screen
import com.elam.weatherintelligence.presentation.components.HourlyForecastSection
import com.elam.weatherintelligence.presentation.components.WeatherHeroSection
import com.elam.weatherintelligence.presentation.components.WeatherHighlightsSection
import com.elam.weatherintelligence.presentation.components.WeatherTopBar
import com.elam.weatherintelligence.presentation.components.WeeklyForecastSection
import com.elam.weatherintelligence.ui.theme.WeatherThemeProvider
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {

    val state by viewModel.state.collectAsState()
    val pullToRefreshState = rememberPullToRefreshState()
    val colors = WeatherThemeProvider.background(
        state.weather?.condition.orEmpty()
    )

    val color1 by animateColorAsState(
        targetValue = colors[0],
        animationSpec = tween(1200),
        label = "Gradient1"
    )

    val color2 by animateColorAsState(
        targetValue = colors[1],
        animationSpec = tween(1200),
        label = "Gradient2"
    )

    val color3 by animateColorAsState(
        targetValue = colors[2],
        animationSpec = tween(1200),
        label = "Gradient3"
    )

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { granted ->

            if (granted) {
                viewModel.onEvent(HomeEvent.LoadCurrentLocation)
            }
        }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
            Brush.verticalGradient(
                colors = listOf(
                    color1,
                    color2,
                    color3
                )
            )
        )
    ) {
        Scaffold(
            containerColor = Color.Transparent,

        ) { padding ->

            PullToRefreshBox(
                isRefreshing = state.isRefreshing,
                onRefresh = {
                    viewModel.onEvent(HomeEvent.Refresh)
                },
                state = pullToRefreshState,
                modifier = Modifier.fillMaxSize()
            ) {

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    item {
                        WeatherTopBar(
                            city = state.weather?.city ?: "",
                            onSearchClick = {
                                navController.navigate(Screen.Search.route)
                            },
                            onLocationClick = {
                                permissionLauncher.launch(
                                    Manifest.permission.ACCESS_FINE_LOCATION
                                )
                            }
                        )
                    }

                    item {
                        AnimatedVisibility(
                            visible = state.weather != null,
                            enter = fadeIn() + slideInVertically(
                                initialOffsetY = { -100 }
                            )
                        ) {
                            state.weather?.let {
                                WeatherHeroSection(weather = it)
                            }
                        }
                    }

                    item {
                        AnimatedVisibility(
                            visible = state.weather != null,
                            enter = fadeIn() + slideInVertically(
                                initialOffsetY = { 150 }
                            )
                        ) {
                            state.weather?.let {
                                WeatherHighlightsSection(weather = it)
                            }
                        }
                    }

                    item {
                        AnimatedVisibility(
                            visible = state.hourly.isNotEmpty(),
                            enter = fadeIn() + slideInVertically(
                                initialOffsetY = { 100 }
                            )
                        ) {
                            HourlyForecastSection(
                                hourly = state.hourly
                            )
                        }
                    }

                    item {
                        AnimatedVisibility(
                            visible = state.daily.isNotEmpty(),
                            enter = fadeIn() + slideInVertically(
                                initialOffsetY = { 200 }
                            )
                        ) {
                            WeeklyForecastSection(
                                daily = state.daily
                            )
                        }
                    }
                }
            }
        }
    }
}
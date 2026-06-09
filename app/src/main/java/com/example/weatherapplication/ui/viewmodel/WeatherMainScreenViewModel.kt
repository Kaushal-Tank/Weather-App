package com.example.weatherapplication.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapplication.data.repository.WeatherRepository
import kotlinx.coroutines.launch

class WeatherMainScreenViewModel(
    private val repo: WeatherRepository
) : ViewModel() {
    var temperature by mutableStateOf("")
        private set

    var humidity by mutableStateOf("")
        private set

    var windSpeed by mutableStateOf("")
        private set

    var weatherCode by mutableIntStateOf(0)
        private set

    fun searchWeather(cityName: String) {
        viewModelScope.launch {
            val coordinates = repo.getCityCoordinates(cityName = cityName)

            if (coordinates != null) {
                val weather = repo.getWeatherData(
                    latitude = coordinates.latitude,
                    longitude = coordinates.longitude
                )

                temperature = weather.hourly.temperature_2m.firstOrNull()?.toString() ?: "N/A"
                humidity = weather.hourly.relative_humidity_2m.firstOrNull()?.toString() ?: "N/A"
                windSpeed = weather.hourly.wind_speed_10m.firstOrNull()?.toString() ?: "N/A"
                weatherCode = weather.hourly.weather_code.firstOrNull() ?: 0
            }

        }
    }
}
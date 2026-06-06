package com.example.weatherapplication.data.model

data class WeatherResponse(
    val longitude: Double,
    val latitude: Double,
    val hourly:Hourly
)

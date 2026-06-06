package com.example.weatherapplication.data.model

data class Hourly (
    val time: List<String>,
    val temperature_2m: List<Double>,
    val relative_humidity_2m: List<Int>,
    val wind_speed_10m: List<Double>,
    val weather_code: List<Int>
)
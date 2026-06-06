package com.example.weatherapplication.data.repository

import com.example.weatherapplication.data.model.Coordinates
import com.example.weatherapplication.data.model.WeatherResponse

interface WeatherRepository {

    suspend fun getWeatherData(longitude: Double, latitude:Double): WeatherResponse

    suspend fun getCityCoordinates(cityName: String): Coordinates?

}
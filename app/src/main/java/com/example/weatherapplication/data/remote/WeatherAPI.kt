package com.example.weatherapplication.data.remote

import com.example.weatherapplication.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherAPI {
    @GET("v1/forecast")

    suspend fun getWeather(
        @Query("latitude")
        latitude: Double,

        @Query("longitude")
        longitude: Double,

        @Query("hourly")
        hourly: String = "temperature_2m,relative_humidity_2m,weather_code,wind_speed_10m"

    ): WeatherResponse
}
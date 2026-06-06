package com.example.weatherapplication.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitInstance {

    private const val WEATHER_API = "https://api.open-meteo.com/"

    val api: WeatherAPI by lazy {

        Retrofit.Builder()
            .baseUrl(WEATHER_API)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
            .create(WeatherAPI::class.java)
    }
}
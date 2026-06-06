package com.example.weatherapplication.util

import com.example.weatherapplication.R


object WeatherConditionMapper {
    fun getWeatherIcon(weatherCode: Int): Int {
        return when (weatherCode) {
            0                       -> R.drawable.sunny
            1, 2, 3                 -> R.drawable.partly_cloudy_day
            45, 48                  -> R.drawable.fog
            51, 53, 55, 56, 57      -> R.drawable.rain
            61, 63, 65, 80, 81, 82  -> R.drawable.heavy_rain
            71, 73, 75, 77, 85, 86  -> R.drawable.snowflake
            95, 96, 99              -> R.drawable.thunderstorm
            else                    -> R.drawable.cloudy
        }
    }

    fun getWeatherCondition(weatherCode: Int): String{
        return when (weatherCode) {
            0                       -> "Sunny"
            1, 2, 3                 -> "Partly Cloudy Day"
            45, 48                  -> "Fog"
            51, 53, 55, 56, 57      -> "Rain"
            61, 63, 65, 80, 81, 82  -> "Heavy Rain"
            71, 73, 75, 77, 85, 86  -> "Snowflake"
            95, 96, 99              -> "Thunderstorm"
            else                    -> "Cloudy"
        }
    }

}
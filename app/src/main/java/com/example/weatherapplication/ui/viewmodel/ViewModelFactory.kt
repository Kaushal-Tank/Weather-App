package com.example.weatherapplication.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.weatherapplication.data.repository.WeatherRepository
import com.example.weatherapplication.ui.screen.WeatherMainScreen

@Suppress("UNCHECKED_CAST")
class ViewModelFactory (private val repo: WeatherRepository): ViewModelProvider.Factory{
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(WeatherMainScreenViewModel::class.java)) {
            return WeatherMainScreenViewModel(repo) as T
        }

        throw IllegalArgumentException("Unknown ViewModel Class")
    }
}
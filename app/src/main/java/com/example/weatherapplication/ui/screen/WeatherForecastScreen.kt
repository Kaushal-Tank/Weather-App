package com.example.weatherapplication.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weatherapplication.R
import com.example.weatherapplication.data.remote.RetrofitInstance
import com.example.weatherapplication.data.repository.WeatherRepositoryImp
import com.example.weatherapplication.ui.component.TopSection
import com.example.weatherapplication.ui.component.WeatherInfo
import com.example.weatherapplication.ui.viewmodel.ViewModelFactory
import com.example.weatherapplication.ui.viewmodel.WeatherMainScreenViewModel


@Composable
fun WeatherMainScreen() {

    val context = LocalContext.current
    val repo = WeatherRepositoryImp(
        context,
        RetrofitInstance.api
    )
    val factory = ViewModelFactory(repo)
    val viewModel: WeatherMainScreenViewModel = viewModel(factory = factory)

    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(R.drawable.background),
            contentDescription = "Background"
        )
        TopSection("Amreli")
        WeatherInfo(
            weatherCode = viewModel.weatherCode,
            temperature = viewModel.temperature,
            humidity = viewModel.humidity,
            windSpeed = viewModel.windSpeed
        )
    }
}

@Preview
@Composable
private fun ShowMainScreen() {
    WeatherMainScreen()
}
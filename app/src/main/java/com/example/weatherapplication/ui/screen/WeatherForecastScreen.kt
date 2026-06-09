package com.example.weatherapplication.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.weatherapplication.R
import com.example.weatherapplication.data.remote.RetrofitInstance
import com.example.weatherapplication.data.repository.WeatherRepositoryImp
import com.example.weatherapplication.ui.component.mainscreen.TopSection
import com.example.weatherapplication.ui.component.mainscreen.WeatherInfo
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
            contentDescription = "Background",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            TopSection("Amreli")
            WeatherInfo(
                weatherCode = viewModel.weatherCode,
                temperature = viewModel.temperature,
                humidity = viewModel.humidity,
                windSpeed = viewModel.windSpeed
            )
        }
    }
}

@Preview
@Composable
private fun ShowMainScreen() {
    WeatherMainScreen()
}
package com.example.weatherapplication.ui.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp

@Composable
fun WeatherInfoSection(
    temperature: String,
    humidity: String,
    windSpeed: String
) {
    Column {
        Text(
            modifier = Modifier.fillMaxWidth(),
            text = "Weather Information",
            textAlign = TextAlign.Center,
            fontSize = 26.sp
        )

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            // Left
            Column(horizontalAlignment = Alignment.Start) {
                Text(
                    text = "Temperature: $temperature",
                    fontSize = 12.sp
                )

                Text(
                    text = "Humidity: $humidity",
                    fontSize = 12.sp
                )

                Text(
                    text = "Wind Speed: $windSpeed",
                    fontSize = 12.sp
                )

            }

            // Right
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "Weather Condition: ",
                    fontSize = 12.sp
                )
            }
        }

    }
}
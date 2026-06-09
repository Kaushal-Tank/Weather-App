package com.example.weatherapplication.ui.component.mainscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapplication.R
import com.example.weatherapplication.util.WeatherConditionMapper
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

@Composable
fun WeatherInfo(
    weatherCode: Int,
    temperature: String,
    humidity: String,
    windSpeed: String
) {

    // Declaration
    val overPassFont =
        FontFamily(Font(resId = R.font.overpass_variable_font_wght, weight = FontWeight.Normal))
    val dateFormatter = DateTimeFormatter.ofPattern("d MMMM", Locale.ENGLISH)
    val weatherIcon = WeatherConditionMapper.getWeatherIcon(weatherCode)
    val weatherCondition = WeatherConditionMapper.getWeatherCondition(weatherCode)

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(weatherIcon),
            contentDescription = null
        )

        Box(
            modifier = Modifier
                .width(350.dp)
                .height(340.dp)
                .clip(RoundedCornerShape(32.dp))
                .background(Color.White.copy(alpha = 0.25f))
                .border(
                    width = 2.dp,
                    color = Color.White.copy(alpha = 0.4f),
                    shape = RoundedCornerShape(32.dp)
                )
                .padding(24.dp),
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                // Date
                Text(
                    text = LocalDate.now().format(dateFormatter),
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Light,
                    style = TextStyle(
                        shadow = Shadow(
                            color = Color.Black.copy(alpha = 0.25f),
                            offset = Offset(0f, 4f),
                            blurRadius = 8f
                        )
                    ),
                    fontFamily = overPassFont
                )

                // Temperature
                Text(
                    textAlign = TextAlign.Center,
                    text = "$temperature°",
                    color = Color.White,
                    fontSize = 82.sp,
                    fontWeight = FontWeight.Light,
                    style = TextStyle(
                        shadow = Shadow(
                            color = Color.Black.copy(alpha = 0.25f),
                            offset = Offset(0f, 4f),
                            blurRadius = 8f
                        )
                    ),
                    fontFamily = overPassFont
                )
                Spacer(modifier = Modifier.height(16.dp))

                // Weather Condition
                Text(
                    textAlign = TextAlign.Center,
                    text = weatherCondition,
                    color = Color.White,
                    fontSize = 46.sp,
                    fontWeight = FontWeight.Light,
                    style = TextStyle(
                        shadow = Shadow(
                            color = Color.Black.copy(alpha = 0.25f),
                            offset = Offset(0f, 4f),
                            blurRadius = 8f
                        )
                    ),
                    fontFamily = overPassFont,
                    maxLines = 1
                )

                // Wind
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Icon(
                        modifier = Modifier.size(24.dp),
                        painter = painterResource(R.drawable.windy),
                        contentDescription = null,
                        tint = Color.White
                    )

                    Text(
                        modifier = Modifier.weight(1F),
                        textAlign = TextAlign.Center,
                        text = "Wind",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Light,
                        style = TextStyle(
                            shadow = Shadow(
                                color = Color.Black.copy(alpha = 0.25f),
                                offset = Offset(0f, 4f),
                                blurRadius = 8f
                            )
                        ),
                        fontFamily = overPassFont
                    )

                    Icon(
                        modifier = Modifier.size(24.dp),
                        painter = painterResource(R.drawable.vertical_line),
                        contentDescription = null,
                        tint = Color.White,
                    )

                    Text(
                        modifier = Modifier.weight(1F),
                        textAlign = TextAlign.Center,
                        text = "$windSpeed km/h",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Light,
                        style = TextStyle(
                            shadow = Shadow(
                                color = Color.Black.copy(alpha = 0.25f),
                                offset = Offset(0f, 4f),
                                blurRadius = 8f
                            )
                        ),
                        fontFamily = overPassFont
                    )
                }

                // Humidity
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Icon(
                        modifier = Modifier.width(24.dp),
                        painter = painterResource(R.drawable.ic_hum),
                        contentDescription = null,
                        tint = Color.White
                    )

                    Text(
                        modifier = Modifier.weight(1F),
                        textAlign = TextAlign.Center,
                        text = "Hum",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Light,
                        style = TextStyle(
                            shadow = Shadow(
                                color = Color.Black.copy(alpha = 0.25f),
                                offset = Offset(0f, 4f),
                                blurRadius = 8f
                            )
                        ),
                        fontFamily = overPassFont
                    )

                    Icon(
                        modifier = Modifier.width(24.dp),
                        painter = painterResource(R.drawable.vertical_line),
                        contentDescription = null,
                        tint = Color.White,
                    )

                    Text(
                        modifier = Modifier.weight(1F),
                        textAlign = TextAlign.Center,
                        text = "$humidity%",
                        color = Color.White,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Light,
                        style = TextStyle(
                            shadow = Shadow(
                                color = Color.Black.copy(alpha = 0.25f),
                                offset = Offset(0f, 4f),
                                blurRadius = 8f
                            )
                        ),
                        fontFamily = overPassFont
                    )
                }


            }
        }

    }

}

@Preview(
    showBackground = true,
    backgroundColor = android.graphics.Color.BLUE.toLong()
)
@Composable
private fun ShowScreen() {
    WeatherInfo(
        99, "25","10","15"
    )
}
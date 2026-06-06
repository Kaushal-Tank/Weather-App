package com.example.weatherapplication.data.repository

import android.content.Context
import android.location.Geocoder
import android.os.Build
import android.util.Log
import com.example.weatherapplication.data.model.Coordinates
import java.util.Locale
import com.example.weatherapplication.data.model.WeatherResponse
import com.example.weatherapplication.data.remote.WeatherAPI
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlin.coroutines.resume

class WeatherRepositoryImp(
    context: Context,
    private val api: WeatherAPI
) : WeatherRepository {

    private val geocoder = Geocoder(context, Locale.getDefault())

    override suspend fun getWeatherData(
        longitude: Double,
        latitude: Double
    ): WeatherResponse {
        return api.getWeather(latitude = latitude, longitude = longitude)
    }

    override suspend fun getCityCoordinates(cityName: String): Coordinates? =
        withContext(Dispatchers.IO) {
            if (!Geocoder.isPresent()) return@withContext null

            val cleanQuery = cityName.trim()
            if (cleanQuery.isBlank()) return@withContext null

            try {
                val address = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    suspendCancellableCoroutine { continuation ->
                        geocoder.getFromLocationName(cleanQuery, 1) { addresses ->
                            continuation.resume(addresses.firstOrNull())
                        }
                    }
                } else {
                    @Suppress("DEPRECATION")
                    geocoder.getFromLocationName(cleanQuery, 1)?.firstOrNull()
                }

                address?.let {
                    Coordinates(
                        latitude = it.latitude,
                        longitude = it.longitude
                    )
                }
            } catch (e: Exception) {
                // TODO: Show error for no result
                e.message?.let { Log.e("FETCH_COORDINATE_ERROR", it) }
                null
            }
        }
}
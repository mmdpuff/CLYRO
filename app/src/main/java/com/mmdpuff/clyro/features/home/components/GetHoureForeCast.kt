package com.mmdpuff.clyro.features.home.components

import android.annotation.SuppressLint
import com.mmdpuff.clyro.data.dto.HourlyForecastDTO
import com.mmdpuff.clyro.data.models.forecast.Current
import com.mmdpuff.clyro.data.models.forecast.Forecast

@SuppressLint("DefaultLocale")
fun getHourlyForecast(
    current: Current,
    forecast: Forecast,
    localTimeEpoch: Int
): List<HourlyForecastDTO> {

    val nextHours = forecast.forecastday
        .flatMap { it.hour }
        .filter { it.time_epoch > localTimeEpoch }
        .take(5)

    return listOf(
        HourlyForecastDTO(
            time = "Now",
            period = "",
            temperature = "${current.temp_c.toInt()}°"
        )
    ) + nextHours.map {
        val hour = it.time.substring(11, 16)

        HourlyForecastDTO(
            time = hour.substring(0, 2).toInt().let { h ->
                String.format("%02d", if (h % 12 == 0) 12 else h % 12)
            },
            period = if (hour.substring(0, 2).toInt() < 12) "AM" else "PM",
            temperature = "${it.temp_c.toInt()}°"
        )
    }
}

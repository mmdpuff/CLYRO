package com.mmdpuff.clyro.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mmdpuff.clyro.data.dto.HourlyTemperatureDTO
import com.patrykandpatrick.vico.compose.cartesian.CartesianChartHost
import com.patrykandpatrick.vico.compose.cartesian.Zoom
import com.patrykandpatrick.vico.compose.cartesian.axis.HorizontalAxis
import com.patrykandpatrick.vico.compose.cartesian.axis.VerticalAxis
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberAxisGuidelineComponent
import com.patrykandpatrick.vico.compose.cartesian.axis.rememberAxisLabelComponent
import com.patrykandpatrick.vico.compose.cartesian.data.CartesianChartModelProducer
import com.patrykandpatrick.vico.compose.cartesian.data.CartesianLayerRangeProvider
import com.patrykandpatrick.vico.compose.cartesian.data.lineModel
import com.patrykandpatrick.vico.compose.cartesian.layer.LineCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberLine
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberLineCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.rememberCartesianChart
import com.patrykandpatrick.vico.compose.cartesian.rememberVicoScrollState
import com.patrykandpatrick.vico.compose.cartesian.rememberVicoZoomState
import com.patrykandpatrick.vico.compose.common.Fill
import java.text.DecimalFormat
import kotlin.math.ceil
import kotlin.math.floor


@Composable
fun TemperatureChart(
    hourlyTemperatureDTO: List<HourlyTemperatureDTO>,
    modifier: Modifier = Modifier
) {
    if (hourlyTemperatureDTO.size < 2) return
    val gridColor = Color(0xFFCFD8DC)
    val modelProducer = remember {
        CartesianChartModelProducer()
    }
    val temperatures = remember(hourlyTemperatureDTO) {
        hourlyTemperatureDTO.map { it.tempC }
    }
    val times = remember(hourlyTemperatureDTO) {
        hourlyTemperatureDTO.map {
            it.time.substringAfter(" ")
        }
    }
    val minY = floor(temperatures.min()) - 1
    val maxY = ceil(temperatures.max()) + 1
    val decimalFormat = remember {
        DecimalFormat("0.#")
    }
    LaunchedEffect(hourlyTemperatureDTO) {
        modelProducer.runTransaction {
            lineModel { series(temperatures) }
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()

            .padding(16.dp)
    ) {
        CartesianChartHost(
            chart = rememberCartesianChart(
                rememberLineCartesianLayer(
                    lineProvider =
                        LineCartesianLayer.LineProvider.series(
                            LineCartesianLayer.rememberLine(
                                fill =
                                    LineCartesianLayer.LineFill.single(
                                        Fill(MaterialTheme.colorScheme.primary)
                                    ),
                                stroke =
                                    LineCartesianLayer.LineStroke.Continuous(
                                        thickness = 3.dp
                                    ),
                                areaFill =
                                    LineCartesianLayer.AreaFill.single(
                                        fill = Fill(
                                            Brush.verticalGradient(
                                                colors = listOf(
                                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.30f),
                                                    MaterialTheme.colorScheme.primary.copy(alpha = 0f)
                                                )
                                            )
                                        ),
                                        splitY = { minY }
                                    ),
                                interpolator =
                                    LineCartesianLayer.Interpolator.cubic(
                                        curvature = 0.4f
                                    )
                            )
                        ),
                    rangeProvider = remember(minY, maxY) {
                        CartesianLayerRangeProvider.fixed(
                            minY = minY,
                            maxY = maxY
                        )
                    }
                ),
                startAxis = VerticalAxis.rememberStart(
                    line = null,
                    tick = null,
                    label = rememberAxisLabelComponent(
                        style = TextStyle(
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            fontSize = 12.sp
                        )
                    ),
                    valueFormatter = { _, value, _ ->
                        "${decimalFormat.format(value)}°"
                    },
                    guideline = rememberAxisGuidelineComponent(
                        fill = Fill(gridColor),
                        thickness = 1.dp
                    )
                ),
                bottomAxis = HorizontalAxis.rememberBottom(
                    line = null,
                    tick = null,
                    guideline = null,
                    label = rememberAxisLabelComponent(
                        style = TextStyle(
                            fontSize = 11.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    ),
                    valueFormatter = { _, value, _ ->
                        times.getOrNull(value.toInt()) ?: ""
                    },
                    itemPlacer = remember {
                        HorizontalAxis.ItemPlacer.aligned(
                            spacing = { 3 }
                        )
                    }
                ),
            ),
            modelProducer = modelProducer,
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp),
            scrollState = rememberVicoScrollState(
                scrollEnabled = false
            ),
            zoomState = rememberVicoZoomState(
                zoomEnabled = false,
                initialZoom = Zoom.Content
            )
        )
    }
}

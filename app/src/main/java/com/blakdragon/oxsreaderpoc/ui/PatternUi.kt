package com.blakdragon.oxsreaderpoc.ui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.rememberTransformableState
import androidx.compose.foundation.gestures.transformable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalWindowInfo
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.toOffset
import androidx.compose.ui.unit.toSize
import com.blakdragon.oxsreaderpoc.reader.models.Pattern
import kotlin.math.abs

val EDGE_OFFSET = 80.dp.value
const val SQUARE_SIZE = 30
const val LINE_WIDTH = 2

const val SQUARE_OFFSET = SQUARE_SIZE + LINE_WIDTH

@Composable
fun PatternUi(
    pattern: Pattern,
) {
    val chartWidth = pattern.overview.chartWidth
    val chartHeight = pattern.overview.chartHeight

    val maxXOffset = EDGE_OFFSET
    val maxYOffset = EDGE_OFFSET
    val minXOffset = minOffset(chartWidth * SQUARE_OFFSET, LocalWindowInfo.current.containerSize.width)
    val minYOffset = minOffset(chartHeight * SQUARE_OFFSET, LocalWindowInfo.current.containerSize.height)

    var scale by remember { mutableFloatStateOf(1f) }
    var offset by remember { mutableStateOf(Offset(maxXOffset, maxYOffset)) }
    val transformState = rememberTransformableState { zoomChange, panChange, _ ->
        scale *= zoomChange
        offset = Offset(
            x = (offset.x + panChange.x).coerceAtMost(maxXOffset).coerceAtLeast(minXOffset),
            y = (offset.y + panChange.y).coerceAtMost(maxYOffset).coerceAtLeast(minYOffset),
        )
    }

    Box(
        Modifier
            .fillMaxSize()
            .transformable(state = transformState)
    ) {
        PatternGrid(chartWidth, chartHeight, scale, offset)
    }
}

@Composable
fun PatternGrid(
    chartWidth: Int,
    chartHeight: Int,
    zoomScale: Float,
    offset: Offset,
) {
    Canvas(Modifier) {
        drawRect(
            topLeft = IntOffset(0, 0).toOffset() + offset,
            size = IntSize(chartWidth * SQUARE_OFFSET, chartHeight * SQUARE_OFFSET).toSize(),
            color = Color.White,
        )

        for (y in 0 until chartWidth) {
            for (x in 0 until chartHeight) {
                drawGridLine(
                    xStart = x * SQUARE_OFFSET,
                    yStart = 0,
                    xEnd = x * SQUARE_OFFSET,
                    yEnd = chartWidth * SQUARE_OFFSET,
                    offset,
                )
            }

            drawGridLine(
                xStart = 0,
                yStart = y * SQUARE_OFFSET,
                xEnd = chartHeight * SQUARE_OFFSET,
                yEnd = y * SQUARE_OFFSET,
                offset,
            )
        }

        drawGridLine(
            xStart = chartWidth * SQUARE_OFFSET,
            yStart = 0,
            xEnd = chartWidth * SQUARE_OFFSET,
            yEnd = chartHeight * SQUARE_OFFSET,
            offset,
        )

        drawGridLine(
            xStart = 0,
            yStart = chartHeight * SQUARE_OFFSET,
            xEnd = chartWidth * SQUARE_OFFSET,
            yEnd = chartHeight * SQUARE_OFFSET,
            offset,
        )
    }
}

private fun minOffset(chartSize: Int, windowSize: Int): Float {
    return if (chartSize < (windowSize - EDGE_OFFSET * 2)) EDGE_OFFSET
        else -(chartSize - windowSize) - EDGE_OFFSET
}

private fun DrawScope.drawGridLine(xStart: Int, yStart: Int, xEnd: Int, yEnd: Int, offset: Offset) {
    drawLine(
        start = Offset(xStart.toFloat(), yStart.toFloat()) + offset,
        end = Offset(xEnd.toFloat(), yEnd.toFloat()) + offset,
        strokeWidth = LINE_WIDTH.toFloat(),
        color = Color.Black,
    )
}
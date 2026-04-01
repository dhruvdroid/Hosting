package com.focuspulse.ui.components.charts

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

data class PieChartEntry(
    val label: String,
    val value: Float,
    val color: Color,
    val targetValue: Float? = null,
)

@Composable
fun PieChart(
    entries: List<PieChartEntry>,
    modifier: Modifier = Modifier,
    showLegend: Boolean = true,
) {
    val total = entries.sumOf { it.value.toDouble() }.toFloat()
    if (total == 0f) return

    Column(modifier = modifier) {
        Canvas(
            modifier = Modifier
                .size(200.dp)
                .align(Alignment.CenterHorizontally),
        ) {
            val canvasSize = size.minDimension
            val radius = canvasSize / 2
            val strokeWidth = canvasSize * 0.2f
            val topLeft = Offset(
                (size.width - canvasSize) / 2 + strokeWidth / 2,
                (size.height - canvasSize) / 2 + strokeWidth / 2,
            )
            val arcSize = Size(canvasSize - strokeWidth, canvasSize - strokeWidth)

            var startAngle = -90f

            entries.forEach { entry ->
                val sweep = (entry.value / total) * 360f
                drawArc(
                    color = entry.color,
                    startAngle = startAngle,
                    sweepAngle = sweep,
                    useCenter = false,
                    topLeft = topLeft,
                    size = arcSize,
                    style = Stroke(width = strokeWidth),
                )
                startAngle += sweep
            }
        }

        if (showLegend) {
            Spacer(modifier = Modifier.size(16.dp))
            entries.forEach { entry ->
                PieLegendItem(entry)
            }
        }
    }
}

@Composable
private fun PieLegendItem(entry: PieChartEntry) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Canvas(modifier = Modifier.size(12.dp)) {
                drawCircle(color = entry.color)
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = entry.label,
                style = MaterialTheme.typography.bodySmall,
            )
        }

        Row {
            Text(
                text = "%.0f%%".format(entry.value),
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Bold,
            )
            entry.targetValue?.let { target ->
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "(target: %.0f%%)".format(target),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

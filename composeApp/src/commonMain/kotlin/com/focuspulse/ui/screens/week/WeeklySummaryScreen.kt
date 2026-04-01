package com.focuspulse.ui.screens.week

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.focuspulse.ui.components.charts.BarChart
import com.focuspulse.ui.components.charts.BarChartEntry
import com.focuspulse.ui.components.charts.PieChart
import com.focuspulse.ui.components.charts.PieChartEntry
import com.focuspulse.ui.theme.CategoryTechFocus
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeeklySummaryScreen(
    onBackClick: () -> Unit,
    onSettingsClick: () -> Unit,
    viewModel: WeeklySummaryViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        IconButton(onClick = { viewModel.navigatePreviousWeek() }) {
                            Text("<", style = MaterialTheme.typography.titleLarge)
                        }
                        Text(
                            text = "Week of ${uiState.weekStart}",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.SemiBold,
                        )
                        IconButton(onClick = { viewModel.navigateNextWeek() }) {
                            Text(">", style = MaterialTheme.typography.titleLarge)
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Text("<", style = MaterialTheme.typography.titleLarge)
                    }
                },
            )
        },
    ) { paddingValues ->
        if (uiState.isLoading) {
            Box(
                modifier = Modifier.fillMaxSize().padding(paddingValues),
                contentAlignment = Alignment.Center,
            ) {
                CircularProgressIndicator()
            }
            return@Scaffold
        }

        val summary = uiState.summary ?: return@Scaffold

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
        ) {
            // Overview cards
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                SummaryCard(
                    title = "Focus Hours",
                    value = "%.1f".format(summary.totalFocusHours),
                    modifier = Modifier.weight(1f),
                )
                SummaryCard(
                    title = "Completion",
                    value = "%.0f%%".format(summary.avgCompletionRate * 100),
                    modifier = Modifier.weight(1f),
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Category distribution pie chart
            Text(
                text = "Category Distribution",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(12.dp))

            val pieEntries = summary.targetVsActual.map { (category, pair) ->
                val (target, actual) = pair
                PieChartEntry(
                    label = category.name,
                    value = actual,
                    color = Color(category.color),
                    targetValue = target.toFloat(),
                )
            }.filter { it.value > 0 }

            if (pieEntries.isNotEmpty()) {
                PieChart(
                    entries = pieEntries,
                    modifier = Modifier.fillMaxWidth(),
                )
            } else {
                Text(
                    text = "No data for this week",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Daily hours bar chart
            Text(
                text = "Daily Focus Hours",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(12.dp))

            val dayLabels = listOf("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun")
            val barEntries = summary.dailySummaries.mapIndexed { index, daily ->
                BarChartEntry(
                    label = dayLabels.getOrElse(index) { "?" },
                    value = daily.totalPlannedMinutes / 60f,
                    color = MaterialTheme.colorScheme.primary,
                )
            }

            BarChart(
                entries = barEntries,
                modifier = Modifier.fillMaxWidth(),
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Target vs Actual breakdown
            Text(
                text = "Target vs Actual",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(12.dp))

            summary.targetVsActual.forEach { (category, pair) ->
                val (target, actual) = pair
                TargetVsActualRow(
                    categoryName = category.name,
                    categoryColor = Color(category.color),
                    targetPercent = target,
                    actualPercent = actual,
                )
            }
        }
    }
}

@Composable
private fun SummaryCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
        ),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimaryContainer,
            )
        }
    }
}

@Composable
private fun TargetVsActualRow(
    categoryName: String,
    categoryColor: Color,
    targetPercent: Int,
    actualPercent: Float,
) {
    val isOnTarget = actualPercent >= targetPercent
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = categoryName,
            style = MaterialTheme.typography.bodyMedium,
            color = categoryColor,
            modifier = Modifier.weight(1f),
        )
        Text(
            text = "%.0f%% / %d%%".format(actualPercent, targetPercent),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium,
            color = if (isOnTarget) {
                Color(0xFF4CAF50)
            } else {
                MaterialTheme.colorScheme.error
            },
        )
    }
}

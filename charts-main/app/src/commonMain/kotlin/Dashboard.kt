package io.github.dautovicharis.charts.app
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import io.github.dautovicharis.charts.BarChart
import io.github.dautovicharis.charts.LineChart
import io.github.dautovicharis.charts.PieChart
import io.github.dautovicharis.charts.StackedBarChart
import io.github.dautovicharis.charts.app.ui.theme.ColorPalette.DataColor.coral
import io.github.dautovicharis.charts.app.ui.theme.ColorPalette.DataColor.darkBlue
import io.github.dautovicharis.charts.app.ui.theme.ColorPalette.DataColor.darkPink
import io.github.dautovicharis.charts.app.ui.theme.ColorPalette.DataColor.deepPurple
import io.github.dautovicharis.charts.app.ui.theme.ColorPalette.DataColor.magenta
import io.github.dautovicharis.charts.app.ui.theme.ColorPalette.DataColor.navyBlue
import io.github.dautovicharis.charts.app.ui.theme.ColorPalette.DataColor.orange
import io.github.dautovicharis.charts.app.ui.theme.ColorPalette.DataColor.yellow
import io.github.dautovicharis.charts.model.toChartDataSet
import io.github.dautovicharis.charts.model.toMultiChartDataSet
import io.github.dautovicharis.charts.style.BarChartDefaults
import io.github.dautovicharis.charts.style.LineChartDefaults
import io.github.dautovicharis.charts.style.PieChartDefaults
import io.github.dautovicharis.charts.style.StackedBarChartDefaults

@Composable
fun DashboardScreen() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = Color(0xFFF5F5F7)
    ) { padding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.padding(padding)
        ) {
            item { ChartCard { AddDefaultPieChart() } }
            item { ChartCard { AddDefaultLineChart() } }
            item { ChartCard { AddDefaultMultiLineChart() } }
            item { ChartCard { AddDefaultBarChart() } }
            item { ChartCard { AddDefaultStackedBarChart() } }

            item { ChartCard { AddCustomPieChart() } }
            item { ChartCard { AddCustomLineChart() } }
            item { ChartCard { AddCustomMultiLineChart() } }
            item { ChartCard { AddCustomBarChart() } }
            item { ChartCard { AddCustomStackedBarChart() } }
        }
    }
}

@Composable
fun ChartCard(content: @Composable () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White, RoundedCornerShape(24.dp))
            .padding(12.dp)
    ) {
        content()
    }
}

@Composable
private fun AddDefaultPieChart() {
    val dataSet = listOf(8.0f, 23.0f, 54.0f, 32.0f, 12.0f, 37.0f, 7.0f, 23.0f, 43.0f)
        .toChartDataSet(title = "Pie Chart", postfix = " °C")
    PieChart(dataSet)
}

@Composable
private fun AddCustomPieChart() {
    val pieColors = listOf(
        Color(0xFF000080), // navyBlue
        Color(0xFF0000FF), // darkBlue
        Color(0xFF673AB7), // deepPurple
        Color(0xFFFF00FF), // magenta
        Color(0xFFE91E63)  // darkPink
    )
    val style = PieChartDefaults.style(donutPercentage = 40f, pieColors = pieColors)
    val dataSet = listOf(8, 23, 54, 32, 12, 37, 7, 23, 43).toChartDataSet(title = "Pie Chart")
    PieChart(dataSet = dataSet, style = style)
}

@Composable
private fun AddDefaultLineChart() {
    val dataSet = listOf(8f, 23f, 54f, 32f, 12f, 37f, 7f, 23f, 43f)
        .toChartDataSet(title = "Line Chart")
    LineChart(dataSet)
}

@Composable
private fun AddCustomLineChart() {
    val style = LineChartDefaults.style(lineColor = deepPurple, pointColor = magenta, bezier = false)
    val dataSet = listOf(10f, 100f, 20f, 50f, 150f, 70f, 10f, 20f, 40f)
        .toChartDataSet(title = "Line Chart")
    LineChart(dataSet = dataSet, style = style)
}

@Composable
private fun AddDefaultMultiLineChart() {
    val items = listOf(
        "Cherry St." to listOf(26000f, 28000f, 32000f, 45000f),
        "Strawberry Mall" to listOf(15261f, 17810f, 40000f, 85000f)
    )
    val dataSet = items.toMultiChartDataSet(title = "Line Chart", categories = listOf("Jan", "Feb", "Mar", "Apr"))
    LineChart(dataSet)
}

@Composable
private fun AddCustomMultiLineChart() {
    val style = LineChartDefaults.style(lineColors = listOf(navyBlue, darkBlue, deepPurple))
    val items = listOf(
        "Cherry St." to listOf(26000f, 28000f, 32000f, 45000f),
        "Strawberry Mall" to listOf(15261f, 17810f, 40000f, 85000f)
    )
    val dataSet = items.toMultiChartDataSet(title = "Line Chart", categories = listOf("Jan", "Feb", "Mar", "Apr"))
    LineChart(dataSet = dataSet, style = style)
}

@Composable
private fun AddDefaultBarChart() {
    val dataSet = listOf(100f, 50f, 5f, 60f, -50f).toChartDataSet(title = "Bar Chart")
    BarChart(dataSet)
}

@Composable
private fun AddCustomBarChart() {
    val style = BarChartDefaults.style(barColor = deepPurple)
    val dataSet = listOf(100f, 50f, 5f, 60f, 1f, 30f).toChartDataSet(title = "Bar Chart")
    BarChart(dataSet = dataSet, style = style)
}

@Composable
private fun AddDefaultStackedBarChart() {
    val items = listOf("Cherry St." to listOf(8261f, 8810f, 30000f), "Lime Av." to listOf(1500f, 2765f, 33245f))
    val dataSet = items.toMultiChartDataSet(title = "Bar Chart", categories = listOf("Jan", "Feb", "Mar"))
    StackedBarChart(dataSet)
}

@Composable
private fun AddCustomStackedBarChart() {
    val style = StackedBarChartDefaults.style(barColors = listOf(navyBlue, darkBlue, deepPurple))
    val items = listOf("Apple Rd." to listOf(5444f, 233f, 67544f), "Lime Av." to listOf(1500f, 2765f, 33245f))
    val dataSet = items.toMultiChartDataSet(title = "Stacked Bar Chart", categories = listOf("Jan", "Feb", "Mar"))
    StackedBarChart(dataSet = dataSet, style = style)
}

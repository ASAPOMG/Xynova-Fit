package com.gael.xynova.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun WorkoutSeriesCard(
    totalSeries: Int,
    seriesCompletadas: List<Boolean>,
    onSerieClick: (Int) -> Unit
) {
    repeat(totalSeries) { index ->
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Serie ${index + 1}",
                style = MaterialTheme.typography.bodyLarge
            )
            Checkbox(
                checked = seriesCompletadas.getOrElse(index) { false },
                onCheckedChange = { onSerieClick(index) }
            )
        }
    }
}

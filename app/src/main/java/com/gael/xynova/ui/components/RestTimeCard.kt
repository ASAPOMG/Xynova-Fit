package com.gael.xynova.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun RestTimerCard(
    descanso: String,
    onStartRest: () -> Unit
) {

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Descanso",
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = descanso,
                style = MaterialTheme.typography.headlineSmall
            )

            Button(
                onClick = onStartRest
            ) {

                Text("Iniciar descanso")

            }

        }

    }

}
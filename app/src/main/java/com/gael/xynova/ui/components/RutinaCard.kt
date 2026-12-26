package com.gael.xynova.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.gael.xynova.model.Rutina

@Composable
fun RutinaCard(
    rutina: Rutina,
    onClick: () -> Unit
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable {
                onClick()
            },

        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = rutina.nombre,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text("Nivel: ${rutina.nivel}")

            Spacer(modifier = Modifier.height(4.dp))

            Text("Duración: ${rutina.duracion}")

            Spacer(modifier = Modifier.height(4.dp))

            Text("${rutina.calorias} kcal")

        }

    }

}
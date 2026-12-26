package com.gael.xynova.screens.rutinas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gael.xynova.data.repository.EjercicioRepository
import com.gael.xynova.data.repository.RutinaRepository
import com.gael.xynova.ui.components.EjercicioCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetalleRutinaScreen(
    rutinaId: Int,
    onEjercicioClick: (Int) -> Unit,
    onIniciarRutina: (Int) -> Unit
) {

    val rutina = RutinaRepository
        .obtenerRutinas()
        .find { it.id == rutinaId }

    if (rutina == null) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "Rutina no encontrada",
                style = MaterialTheme.typography.bodyLarge
            )

        }

        return

    }

    val ejercicios = EjercicioRepository.obtenerEjerciciosPorRutina(rutinaId)

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = rutina.nombre,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )

                }

            )

        }

    ) { padding ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(padding),

            contentPadding = PaddingValues(20.dp),

            verticalArrangement = Arrangement.spacedBy(20.dp)

        ) {

            item {

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 8.dp
                    )
                ) {

                    Column(
                        modifier = Modifier.padding(20.dp)
                    ) {

                        Text(
                            text = "Información de la rutina",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )

                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 16.dp)
                        )

                        InfoRow(
                            "💪 Nivel",
                            rutina.nivel
                        )

                        Spacer16()

                        InfoRow(
                            "⏱ Duración",
                            rutina.duracion
                        )

                        Spacer16()

                        InfoRow(
                            "🔥 Calorías",
                            "${rutina.calorias} kcal"
                        )

                        HorizontalDivider(
                            modifier = Modifier.padding(vertical = 16.dp)
                        )

                        Text(
                            text = rutina.descripcion,
                            style = MaterialTheme.typography.bodyMedium
                        )

                    }

                }

            }

            item {

                Text(
                    text = "Ejercicios",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )

            }

            items(ejercicios) { ejercicio ->

                EjercicioCard(
                    ejercicio = ejercicio,
                    onClick = {
                        onEjercicioClick(ejercicio.id)
                    }
                )

            }

            item {

                Button(
                    onClick = {
                        onIniciarRutina(rutinaId)
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors()
                ) {

                    Text(
                        text = "Comenzar entrenamiento",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                }

            }

        }

    }

}

@Composable
private fun InfoRow(
    titulo: String,
    valor: String
) {

    androidx.compose.foundation.layout.Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = titulo,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Medium
        )

        Text(
            text = valor,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold
        )

    }

}

@Composable
private fun Spacer16() {
    androidx.compose.foundation.layout.Spacer(
        modifier = Modifier.height(12.dp)
    )
}
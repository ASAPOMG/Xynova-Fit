package com.gael.xynova.screens.suplementacion

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gael.xynova.data.repository.SuplementoRepository
import com.gael.xynova.model.Suplemento

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SuplementacionScreen(
    onSuplementoClick: (Int) -> Unit
) {

    var busqueda by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("Todos") }

    val categorias = listOf(
        "Todos",
        "Rendimiento",
        "Recuperación",
        "Salud",
        "Ganancia muscular",
        "Pérdida de grasa"
    )

    val suplementos = remember(busqueda, categoria) {

        val lista =
            if (categoria == "Todos")
                SuplementoRepository.obtenerTodos()
            else
                SuplementoRepository.obtenerPorCategoria(categoria)

        if (busqueda.isBlank())
            lista
        else
            lista.filter {
                it.nombre.contains(busqueda, ignoreCase = true)
            }

    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        item {

            Text(
                text = "Suplementación",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Información basada en evidencia científica.",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = busqueda,
                onValueChange = {
                    busqueda = it
                },
                modifier = Modifier.fillMaxWidth(),
                label = {
                    Text("Buscar suplemento")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                categorias.forEach { categoriaActual ->

                    AssistChip(
                        onClick = {
                            categoria = categoriaActual
                        },
                        label = {
                            Text(categoriaActual)
                        },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor =
                                if (categoria == categoriaActual)
                                    MaterialTheme.colorScheme.primaryContainer
                                else
                                    MaterialTheme.colorScheme.surface
                        )
                    )

                }

            }

        }

        items(suplementos) { suplemento ->

            SuplementoCard(
                suplemento = suplemento,
                onClick = {
                    onSuplementoClick(suplemento.id)
                }
            )

        }

    }

}

@Composable
private fun SuplementoCard(
    suplemento: Suplemento,
    onClick: () -> Unit
) {

    Card(
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        androidx.compose.foundation.layout.Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Text(
                text = suplemento.nombre,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = suplemento.categoria,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Evidencia: ${
                    "★".repeat(suplemento.evidencia)
                }${
                    "☆".repeat(5 - suplemento.evidencia)
                }"
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text("Dosis: ${suplemento.dosis}")

            Text("Momento: ${suplemento.momento}")

            Spacer(modifier = Modifier.height(12.dp))

            HorizontalDivider()

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = suplemento.beneficio,
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(18.dp))

            Button(
                onClick = onClick,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors()
            ) {

                Text("Ver información")

            }

        }

    }

}
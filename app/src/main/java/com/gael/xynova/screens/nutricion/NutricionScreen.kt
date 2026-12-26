package com.gael.xynova.screens.nutricion

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gael.xynova.data.repository.AlimentoRepository

@Composable
fun NutricionScreen() {

    var busqueda by remember { mutableStateOf("") }

    var categoria by remember { mutableStateOf<String?>(null) }
    val categorias = remember { AlimentoRepository.obtenerTodos().map { it.categoria }.distinct() }
    val alimentos = remember(busqueda, categoria) {
        AlimentoRepository.buscar(busqueda.trim()).filter { categoria == null || it.categoria == categoria }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {

        item {

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(
                    bottomStart = 28.dp,
                    bottomEnd = 28.dp
                )
            ) {

                Column(
                    modifier = Modifier.padding(24.dp)
                ) {

                    Text(
                        text = "Nutrición",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Consulta alimentos y sus macronutrientes.",
                        color = MaterialTheme.colorScheme.onPrimary
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    OutlinedTextField(
                        value = busqueda,
                        onValueChange = { busqueda = it },
                        modifier = Modifier.fillMaxWidth(),
                        leadingIcon = {
                            Icon(Icons.Default.Search, null)
                        },
                        label = {
                            Text("Buscar alimento")
                        },
                        singleLine = true
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        categorias.forEach { nombre ->
                            FilterChip(
                                selected = categoria == nombre,
                                onClick = { categoria = if (categoria == nombre) null else nombre },
                                label = { Text(nombre) }
                            )
                        }

                    }

                }

            }

        }

        if (alimentos.isEmpty()) {
            item { Text("Sin coincidencias. Cambia la búsqueda o el filtro.", Modifier.padding(20.dp)) }
        }

        items(alimentos.size) { index ->

            val alimento = alimentos[index]

            Card(
                modifier = Modifier.padding(horizontal = 20.dp),
                elevation = CardDefaults.cardElevation(5.dp)
            ) {

                Column(
                    modifier = Modifier.padding(18.dp)
                ) {

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        Text(
                            text = alimento.nombre,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )

                        Text(
                            text = alimento.categoria,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )

                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(alimento.descripcion)

                    HorizontalDivider(
                        modifier = Modifier.padding(vertical = 12.dp)
                    )

                    NutritionValue("Calorías", "${alimento.calorias} kcal")
                    NutritionValue("Proteínas", "${alimento.proteinas} g")
                    NutritionValue("Carbohidratos", "${alimento.carbohidratos} g")
                    NutritionValue("Grasas", "${alimento.grasas} g")

                }

            }

        }

    }

}

@Composable
private fun NutritionValue(
    titulo: String,
    valor: String
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {

        Text(
            text = titulo,
            fontWeight = FontWeight.Medium
        )

        Text(
            text = valor,
            fontWeight = FontWeight.Bold
        )

    }

}
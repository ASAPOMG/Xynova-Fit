package com.gael.xynova.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QueryStats
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gael.xynova.ui.components.MenuCard
import com.gael.xynova.ui.components.XynovaTopBar

@Composable
fun HomeScreen(
    onRutinasClick: () -> Unit,
    onNutricionClick: () -> Unit = {},
    onPerfilClick: () -> Unit = {},
    onEstadisticasClick: () -> Unit = {},
    onSuplementosClick: () -> Unit = {},
    onRetoSentadillasClick: () -> Unit = {}
) {

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        item {

            XynovaTopBar(
                titulo = "XYNOVA FIT",
                subtitulo = "Bienvenido de nuevo, es hora de entrenar."
            )

        }

        item {

            Card(
                modifier = Modifier.padding(horizontal = 20.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {

                    Text(
                        text = "Resumen de ejemplo",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    HorizontalDivider()

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        DashboardStat(
                            titulo = "Entrenamientos",
                            valor = "24"
                        )

                        DashboardStat(
                            titulo = "Calorías",
                            valor = "7,540"
                        )

                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {

                        DashboardStat(
                            titulo = "Tiempo",
                            valor = "18 h"
                        )

                        DashboardStat(
                            titulo = "Racha",
                            valor = "6 días"
                        )

                    }

                }

            }

        }

        item {

            Column(
                modifier = Modifier.padding(horizontal = 20.dp)
            ) {

                Text(
                    text = "Actividad especial",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

            }

        }

        item {

            Column(
                modifier = Modifier.padding(horizontal = 20.dp)
            ) {

                MenuCard(
                    titulo = "Reto de Sentadillas",
                    descripcion = "Cronometra 60 segundos y registra los resultados de cada participante.",
                    icono = Icons.Default.EmojiEvents,
                    onClick = onRetoSentadillasClick
                )

            }

        }

        item {

            Column(
                modifier = Modifier.padding(horizontal = 20.dp)
            ) {

                Text(
                    text = "Módulos",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

            }

        }

        item {

            Column(
                modifier = Modifier.padding(horizontal = 20.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {

                MenuCard(
                    titulo = "Rutinas",
                    descripcion = "Entrenamientos organizados por grupos musculares.",
                    icono = Icons.Default.FitnessCenter,
                    onClick = onRutinasClick
                )

                MenuCard(
                    titulo = "Nutrición",
                    descripcion = "Consulta alimentos, calorías y macronutrientes.",
                    icono = Icons.Default.Restaurant,
                    onClick = onNutricionClick
                )

                MenuCard(
                    titulo = "Perfil",
                    descripcion = "Información física y objetivos.",
                    icono = Icons.Default.Person,
                    onClick = onPerfilClick
                )

                MenuCard(
                    titulo = "Estadísticas",
                    descripcion = "Consulta un ejemplo de progreso.",
                    icono = Icons.Default.QueryStats,
                    onClick = onEstadisticasClick
                )

                MenuCard(
                    titulo = "Suplementos",
                    descripcion = "Guía básica de suplementación deportiva.",
                    icono = Icons.Default.Science,
                    onClick = onSuplementosClick
                )

            }

        }

        item {

            Card(
                modifier = Modifier.padding(horizontal = 20.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Text(
                        text = "Rutina recomendada",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    HorizontalDivider()

                    Text(
                        text = "Pecho y Tríceps",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {

                        StatChip(
                            icon = Icons.Default.FitnessCenter,
                            texto = "6 ejercicios"
                        )

                        StatChip(
                            icon = Icons.Default.Timer,
                            texto = "45 min"
                        )

                        StatChip(
                            icon = Icons.Default.LocalFireDepartment,
                            texto = "320 kcal"
                        )

                    }

                }

            }

        }

        item {

            Card(
                modifier = Modifier.padding(horizontal = 20.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    Text(
                        text = "Consejo del día",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    HorizontalDivider()

                    Text(
                        text = "La disciplina construye resultados. Completa tu entrenamiento de hoy antes de buscar aumentar la intensidad."
                    )

                }

            }

        }

    }

}

@Composable
private fun DashboardStat(
    titulo: String,
    valor: String
) {

    Column {

        Text(
            text = titulo,
            style = MaterialTheme.typography.bodyMedium
        )

        Text(
            text = valor,
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

    }

}

@Composable
private fun StatChip(
    icon: ImageVector,
    texto: String
) {

    Row(
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {

        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary
        )

        Text(
            text = texto
        )

    }

}
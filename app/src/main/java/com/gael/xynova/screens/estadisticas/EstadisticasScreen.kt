package com.gael.xynova.screens.estadisticas

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.QueryStats
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun EstadisticasScreen() {

    LazyColumn(

        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding(),

        contentPadding = PaddingValues(20.dp),

        verticalArrangement = Arrangement.spacedBy(18.dp)

    ) {

        item {

            Text(
                text = "Estadísticas",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Datos de ejemplo para explorar la pantalla.",
                style = MaterialTheme.typography.bodyMedium
            )

        }

        item {

            FlowRow(

                horizontalArrangement = Arrangement.spacedBy(12.dp),

                verticalArrangement = Arrangement.spacedBy(12.dp)

            ) {

                SummaryCard(
                    "24",
                    "Entrenamientos",
                    Icons.Default.FitnessCenter
                )

                SummaryCard(
                    "7 540",
                    "Calorías",
                    Icons.Default.LocalFireDepartment
                )

                SummaryCard(
                    "18 h",
                    "Tiempo",
                    Icons.Default.Schedule
                )

                SummaryCard(
                    "6",
                    "Racha",
                    Icons.Default.Bolt
                )

            }

        }

        item {

            Card(
                elevation = CardDefaults.cardElevation(6.dp)
            ) {

                androidx.compose.foundation.layout.Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        "Meta semanal",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    LinearProgressIndicator(

                        progress = { 0.8f },

                        modifier = Modifier.fillMaxWidth()

                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        "4 de 5 entrenamientos completados",
                        fontWeight = FontWeight.SemiBold
                    )

                }

            }

        }

        item {

            Card(
                elevation = CardDefaults.cardElevation(6.dp)
            ) {

                androidx.compose.foundation.layout.Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        "Distribución muscular",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    MuscleRow("Pierna",0.95f)
                    MuscleRow("Espalda",0.82f)
                    MuscleRow("Pecho",0.72f)
                    MuscleRow("Hombro",0.58f)
                    MuscleRow("Bíceps",0.43f)
                    MuscleRow("Tríceps",0.39f)
                    MuscleRow("Core",0.66f)

                }

            }

        }

        item {

            Card(
                elevation = CardDefaults.cardElevation(6.dp)
            ) {

                androidx.compose.foundation.layout.Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        "Indicadores",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    IndicatorRow("Series realizadas","482")
                    IndicatorRow("Repeticiones","6 320")
                    IndicatorRow("Peso total","42 500 kg")
                    IndicatorRow("Promedio por sesión","45 min")
                    IndicatorRow("Rutinas completadas","24")

                }

            }

        }

        item {

            Card(
                elevation = CardDefaults.cardElevation(6.dp)
            ) {

                androidx.compose.foundation.layout.Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        "Logros",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    AchievementCard(
                        "Primer entrenamiento",
                        "Completaste tu primera rutina."
                    )

                    AchievementCard(
                        "5 días consecutivos",
                        "Entrenaste durante cinco días seguidos."
                    )

                    AchievementCard(
                        "100 series",
                        "Superaste las 100 series acumuladas."
                    )

                    AchievementCard(
                        "10 horas entrenadas",
                        "Acumulaste más de diez horas de entrenamiento."
                    )

                }

            }

        }

    }

}
@Composable
private fun SummaryCard(
    valor: String,
    titulo: String,
    icono: androidx.compose.ui.graphics.vector.ImageVector
) {

    Card(
        modifier = Modifier.fillMaxWidth(0.47f),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {

        androidx.compose.foundation.layout.Column(
            modifier = Modifier.padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Icon(
                imageVector = icono,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = valor,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = titulo,
                style = MaterialTheme.typography.bodyMedium
            )

        }

    }

}

@Composable
private fun MuscleRow(
    nombre: String,
    progreso: Float
) {

    Spacer(modifier = Modifier.height(10.dp))

    Text(
        text = nombre,
        fontWeight = FontWeight.SemiBold
    )

    Spacer(modifier = Modifier.height(6.dp))

    LinearProgressIndicator(
        progress = { progreso },
        modifier = Modifier.fillMaxWidth()
    )

}

@Composable
private fun IndicatorRow(
    titulo: String,
    valor: String
) {

    androidx.compose.foundation.layout.Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {

        Text(
            text = titulo,
            fontWeight = FontWeight.Medium
        )

        Text(
            text = valor,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )

    }

    HorizontalDivider()

}

@Composable
private fun AchievementCard(
    titulo: String,
    descripcion: String
) {

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {

        androidx.compose.foundation.layout.Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Icon(
                imageVector = Icons.Default.EmojiEvents,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.padding(horizontal = 8.dp))

            androidx.compose.foundation.layout.Column {

                Text(
                    text = titulo,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = descripcion,
                    style = MaterialTheme.typography.bodyMedium
                )

            }

        }

    }

}
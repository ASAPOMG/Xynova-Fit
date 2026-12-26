package com.gael.xynova.screens.entrenamiento

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.gael.xynova.model.Ejercicio
import com.gael.xynova.ui.exercise.ExerciseActionButton
import com.gael.xynova.ui.exercise.ExerciseInfoCard
import com.gael.xynova.ui.exercise.ExerciseVideoCard
import com.gael.xynova.viewmodel.WorkoutSessionViewModel

@Composable
fun WorkoutSessionScreen(
    ejercicios: List<Ejercicio>,
    onFinishWorkout: () -> Unit = {}
) {

    if (ejercicios.isEmpty()) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            Text(
                text = "No hay ejercicios disponibles.",
                style = MaterialTheme.typography.bodyLarge
            )

        }

        return

    }

    val viewModel = remember {
        WorkoutSessionViewModel()
    }

    LaunchedEffect(ejercicios) {

        viewModel.inicializarSeries(
            total = ejercicios.first().series
        )

    }

    if (viewModel.rutinaFinalizada) {

        RutinaFinalizadaContent(
            cantidadEjercicios = ejercicios.size,
            onFinishWorkout = onFinishWorkout,
            onRepeatWorkout = {
                viewModel.reiniciarRutina(
                    seriesPrimerEjercicio = ejercicios.first().series
                )
            }
        )

        return

    }

    val ejercicio =
        ejercicios.getOrNull(viewModel.ejercicioActual) ?: return

    val esUltimoEjercicio =
        viewModel.ejercicioActual == ejercicios.lastIndex

    val progreso =
        (viewModel.ejercicioActual + 1).toFloat() / ejercicios.size.toFloat()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        item {

            Column {

                Text(
                    text = "Entrenamiento",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(
                    modifier = Modifier.height(4.dp)
                )

                Text(
                    text = "Ejercicio ${viewModel.ejercicioActual + 1} de ${ejercicios.size}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

            }

        }

        item {

            Column {

                LinearProgressIndicator(
                    progress = {
                        progreso
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    modifier = Modifier.padding(top = 8.dp),
                    text = "${(progreso * 100).toInt()}% completado",
                    style = MaterialTheme.typography.bodySmall
                )

            }

        }

        if (ejercicio.videoName.isNotBlank()) {

            item {

                ExerciseVideoCard(
                    videoName = ejercicio.videoName
                )

            }

        }

        item {

            ExerciseInfoCard(
                ejercicio = ejercicio
            )

        }

        item {

            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 5.dp
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {

                    Text(
                        text = "Indicaciones de la serie",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Text(
                        text = "Series: ${ejercicio.series}",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "Repeticiones: ${ejercicio.repeticiones}",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "Descanso: ${ejercicio.descanso}",
                        style = MaterialTheme.typography.titleMedium
                    )

                }

            }

        }

        item {

            ExerciseActionButton(
                text = if (esUltimoEjercicio) {
                    "Finalizar rutina"
                } else {
                    "Completar ejercicio"
                },
                onClick = {

                    val seriesSiguienteEjercicio =
                        ejercicios
                            .getOrNull(viewModel.ejercicioActual + 1)
                            ?.series
                            ?: 0

                    viewModel.completarEjercicio(
                        totalEjercicios = ejercicios.size,
                        seriesNuevoEjercicio = seriesSiguienteEjercicio
                    )

                }
            )

        }

    }

}

@Composable
private fun RutinaFinalizadaContent(
    cantidadEjercicios: Int,
    onFinishWorkout: () -> Unit,
    onRepeatWorkout: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(28.dp),
            elevation = CardDefaults.cardElevation(
                defaultElevation = 8.dp
            )
        ) {

            Column(
                modifier = Modifier.padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(120.dp),
                    shape = RoundedCornerShape(24.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {

                    Box(
                        contentAlignment = Alignment.Center
                    ) {

                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primary
                        ) {

                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = null,
                                modifier = Modifier.padding(20.dp),
                                tint = MaterialTheme.colorScheme.onPrimary
                            )

                        }

                    }

                }

                Spacer(
                    modifier = Modifier.height(24.dp)
                )

                Text(
                    text = "¡Rutina completada!",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center
                )

                Spacer(
                    modifier = Modifier.height(10.dp)
                )

                Text(
                    text = "Completaste los $cantidadEjercicios ejercicios del entrenamiento.",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Spacer(
                    modifier = Modifier.height(28.dp)
                )

                Button(
                    onClick = onFinishWorkout,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {

                    Icon(
                        imageVector = Icons.Default.FitnessCenter,
                        contentDescription = null
                    )

                    Spacer(
                        modifier = Modifier.padding(horizontal = 6.dp)
                    )

                    Text(
                        text = "Terminar entrenamiento",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                }

                Spacer(
                    modifier = Modifier.height(12.dp)
                )

                FilledTonalButton(
                    onClick = onRepeatWorkout,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(16.dp)
                ) {

                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = null
                    )

                    Spacer(
                        modifier = Modifier.padding(horizontal = 6.dp)
                    )

                    Text(
                        text = "Repetir rutina"
                    )

                }

            }

        }

    }

}
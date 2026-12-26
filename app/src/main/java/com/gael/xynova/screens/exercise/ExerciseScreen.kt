package com.gael.xynova.screens.exercise

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gael.xynova.model.Ejercicio
import com.gael.xynova.ui.exercise.ExerciseActionButton
import com.gael.xynova.ui.exercise.ExerciseInfoCard
import com.gael.xynova.ui.exercise.ExerciseVideoCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExerciseScreen(
    ejercicio: Ejercicio,
    onStartWorkout: () -> Unit
) {

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = ejercicio.nombre,
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                }

            )

        }

    ) { padding ->

        LazyColumn(

            modifier = androidx.compose.ui.Modifier
                .fillMaxSize(),

            contentPadding = PaddingValues(
                start = 20.dp,
                end = 20.dp,
                top = padding.calculateTopPadding() + 20.dp,
                bottom = 24.dp
            ),

            verticalArrangement = Arrangement.spacedBy(20.dp)

        ) {

            item {

                ExerciseVideoCard(
                    videoName = ejercicio.videoName
                )

            }

            item {

                ExerciseInfoCard(
                    ejercicio = ejercicio
                )

            }

            item {

                ExerciseActionButton(
                    text = "Comenzar entrenamiento",
                    onClick = onStartWorkout
                )

            }

        }

    }

}
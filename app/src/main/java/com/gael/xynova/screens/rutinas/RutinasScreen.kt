package com.gael.xynova.screens.rutinas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gael.xynova.data.repository.RutinaRepository
import com.gael.xynova.ui.components.WorkoutCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RutinasScreen(
    onRutinaClick: (Int) -> Unit
) {

    val rutinas = RutinaRepository.obtenerRutinas()

    Scaffold(

        topBar = {

            TopAppBar(

                title = {

                    Text(
                        text = "Rutinas",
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

            verticalArrangement = Arrangement.spacedBy(16.dp)

        ) {

            item {

                Text(
                    text = "Elige el entrenamiento que deseas realizar.",
                    style = MaterialTheme.typography.bodyLarge
                )

            }

            items(rutinas) { rutina ->

                WorkoutCard(
                    rutina = rutina,
                    onClick = {
                        onRutinaClick(rutina.id)
                    }
                )

            }

        }

    }

}
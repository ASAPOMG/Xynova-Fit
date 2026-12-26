package com.gael.xynova.screens.suplementacion

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Medication
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.gael.xynova.model.Suplemento

@Composable
fun DetalleSuplementoScreen(
    suplemento: Suplemento
) {

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {

        item {

            Surface(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.primaryContainer,
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Icon(
                        imageVector = Icons.Default.Medication,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = suplemento.nombre,
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = suplemento.categoria,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = buildString {
                            append("Evidencia científica\n")
                            append("★".repeat(suplemento.evidencia))
                            append("☆".repeat(5 - suplemento.evidencia))
                        },
                        fontWeight = FontWeight.Bold
                    )

                }

            }

        }

        item {

            InfoCard(
                titulo = "¿Qué es?",
                icono = Icons.Default.Science,
                contenido = suplemento.descripcion
            )

        }

        item {

            InfoCard(
                titulo = "Beneficios",
                icono = Icons.Default.Medication,
                contenido = suplemento.beneficio
            )

        }

        item {

            InfoCard(
                titulo = "Dosis recomendada",
                icono = Icons.Default.Medication,
                contenido = suplemento.dosis
            )

        }

        item {

            InfoCard(
                titulo = "Momento de consumo",
                icono = Icons.Default.Schedule,
                contenido = suplemento.momento
            )

        }

        item {

            InfoCard(
                titulo = "Advertencias",
                icono = Icons.Default.Warning,
                contenido = suplemento.advertencias
            )

        }

        item {

            Card(
                shape = RoundedCornerShape(20.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "Recomendación",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    HorizontalDivider()

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Los suplementos son un complemento de una alimentación adecuada y un programa de entrenamiento bien estructurado. No sustituyen hábitos saludables ni deben consumirse sin considerar las necesidades individuales."
                    )

                }

            }

        }

    }

}

@Composable
private fun InfoCard(
    titulo: String,
    icono: androidx.compose.ui.graphics.vector.ImageVector,
    contenido: String
) {

    Card(
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            androidx.compose.foundation.layout.Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Icon(
                    imageVector = icono,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary
                )

                androidx.compose.foundation.layout.Spacer(
                    modifier = Modifier.padding(horizontal = 6.dp)
                )

                Text(
                    text = titulo,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = contenido,
                style = MaterialTheme.typography.bodyLarge
            )

        }

    }

}
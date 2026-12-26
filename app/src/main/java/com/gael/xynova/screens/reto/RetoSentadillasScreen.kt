package com.gael.xynova.screens.reto

import android.content.Context
import android.media.AudioManager
import android.media.ToneGenerator
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

private const val DURACION_RETO_SEGUNDOS = 60

private data class ResultadoSentadilla(
    val participante: String,
    val sentadillas: Int
)

@Composable
fun RetoSentadillaScreen() {

    val context = LocalContext.current

    var participante by remember {
        mutableStateOf("")
    }

    var segundosRestantes by remember {
        mutableIntStateOf(DURACION_RETO_SEGUNDOS)
    }

    var cronometroActivo by remember {
        mutableStateOf(false)
    }

    var retoIniciado by remember {
        mutableStateOf(false)
    }

    var mostrarDialogoResultado by remember {
        mutableStateOf(false)
    }

    var resultadoCapturado by remember {
        mutableStateOf("")
    }

    val resultados = remember {
        mutableStateListOf<ResultadoSentadilla>()
    }

    val toneGenerator = remember {
        ToneGenerator(
            AudioManager.STREAM_ALARM,
            100
        )
    }

    DisposableEffect(Unit) {

        onDispose {
            toneGenerator.release()
        }

    }

    fun notificarFinalizacion() {

        toneGenerator.startTone(
            ToneGenerator.TONE_CDMA_ALERT_CALL_GUARD,
            900
        )

        vibrarDispositivo(context)

    }

    fun finalizarReto() {

        if (!retoIniciado) {
            return
        }

        cronometroActivo = false
        retoIniciado = false
        mostrarDialogoResultado = true

        notificarFinalizacion()

    }

    fun reiniciarCronometro() {

        cronometroActivo = false
        retoIniciado = false
        segundosRestantes = DURACION_RETO_SEGUNDOS

    }

    LaunchedEffect(
        cronometroActivo,
        segundosRestantes
    ) {

        if (
            cronometroActivo &&
            segundosRestantes > 0
        ) {

            delay(1_000)

            segundosRestantes--

        }

        if (
            cronometroActivo &&
            segundosRestantes == 0
        ) {

            finalizarReto()

        }

    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .navigationBarsPadding(),
        contentPadding = PaddingValues(
            bottom = 28.dp
        ),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        item {

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = MaterialTheme.colorScheme.primary,
                shape = RoundedCornerShape(
                    bottomStart = 30.dp,
                    bottomEnd = 30.dp
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(
                            horizontal = 24.dp,
                            vertical = 30.dp
                        ),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Surface(
                        modifier = Modifier.size(72.dp),
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.onPrimary
                            .copy(alpha = 0.14f)
                    ) {

                        Box(
                            contentAlignment = Alignment.Center
                        ) {

                            Icon(
                                imageVector = Icons.Default.FitnessCenter,
                                contentDescription = null,
                                modifier = Modifier.size(38.dp),
                                tint = MaterialTheme.colorScheme.onPrimary
                            )

                        }

                    }

                    Spacer(
                        modifier = Modifier.height(16.dp)
                    )

                    Text(
                        text = "Reto de Sentadillas",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onPrimary,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(8.dp)
                    )

                    Text(
                        text = "Realiza el mayor número posible de sentadillas durante 60 segundos.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onPrimary,
                        textAlign = TextAlign.Center
                    )

                }

            }

        }

        item {

            Card(
                modifier = Modifier.padding(
                    horizontal = 20.dp
                ),
                shape = RoundedCornerShape(22.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    Text(
                        text = "Participante",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    OutlinedTextField(
                        value = participante,
                        onValueChange = {
                            if (!retoIniciado) {
                                participante = it
                            }
                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text("Nombre del participante")
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = null
                            )
                        },
                        enabled = !retoIniciado,
                        singleLine = true
                    )

                }

            }

        }

        item {

            Card(
                modifier = Modifier.padding(
                    horizontal = 20.dp
                ),
                shape = RoundedCornerShape(24.dp),
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 8.dp
                )
            ) {

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = when {
                            cronometroActivo ->
                                "Reto en curso"

                            retoIniciado ->
                                "Reto en pausa"

                            else ->
                                "Cronómetro"
                        },
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(
                        modifier = Modifier.height(24.dp)
                    )

                    Box(
                        modifier = Modifier.size(230.dp),
                        contentAlignment = Alignment.Center
                    ) {

                        CircularProgressIndicator(
                            progress = {
                                segundosRestantes.toFloat() /
                                        DURACION_RETO_SEGUNDOS.toFloat()
                            },
                            modifier = Modifier.fillMaxSize(),
                            strokeWidth = 14.dp,
                            trackColor = MaterialTheme.colorScheme
                                .surfaceVariant
                        )

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {

                            Text(
                                text = formatearTiempo(
                                    segundosRestantes
                                ),
                                style = MaterialTheme.typography.displayLarge,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = "segundos",
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme
                                    .onSurfaceVariant
                            )

                        }

                    }

                    Spacer(
                        modifier = Modifier.height(28.dp)
                    )

                    if (!retoIniciado) {

                        Button(
                            onClick = {
                                segundosRestantes =
                                    DURACION_RETO_SEGUNDOS

                                retoIniciado = true
                                cronometroActivo = true
                            },
                            enabled = participante
                                .trim()
                                .isNotEmpty(),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(56.dp),
                            shape = RoundedCornerShape(16.dp)
                        ) {

                            Icon(
                                imageVector = Icons.Default.PlayArrow,
                                contentDescription = null
                            )

                            Spacer(
                                modifier = Modifier.padding(
                                    horizontal = 5.dp
                                )
                            )

                            Text(
                                text = "Comenzar reto",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                        }

                    } else {

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(
                                12.dp
                            )
                        ) {

                            FilledTonalButton(
                                onClick = {
                                    cronometroActivo =
                                        !cronometroActivo
                                },
                                modifier = Modifier.weight(1f)
                            ) {

                                Icon(
                                    imageVector =
                                        if (cronometroActivo) {
                                            Icons.Default.Pause
                                        } else {
                                            Icons.Default.PlayArrow
                                        },
                                    contentDescription = null
                                )

                                Spacer(
                                    modifier = Modifier.padding(
                                        horizontal = 4.dp
                                    )
                                )

                                Text(
                                    text =
                                        if (cronometroActivo) {
                                            "Pausar"
                                        } else {
                                            "Continuar"
                                        }
                                )

                            }

                            Button(
                                onClick = {
                                    finalizarReto()
                                },
                                modifier = Modifier.weight(1f)
                            ) {

                                Icon(
                                    imageVector = Icons.Default.Stop,
                                    contentDescription = null
                                )

                                Spacer(
                                    modifier = Modifier.padding(
                                        horizontal = 4.dp
                                    )
                                )

                                Text("Finalizar")

                            }

                        }

                    }

                    Spacer(
                        modifier = Modifier.height(12.dp)
                    )

                    OutlinedButton(
                        onClick = {
                            reiniciarCronometro()
                        },
                        enabled =
                            segundosRestantes !=
                                    DURACION_RETO_SEGUNDOS ||
                                    retoIniciado,
                        modifier = Modifier.fillMaxWidth()
                    ) {

                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = null
                        )

                        Spacer(
                            modifier = Modifier.padding(
                                horizontal = 4.dp
                            )
                        )

                        Text("Reiniciar cronómetro")

                    }

                }

            }

        }

        item {

            Text(
                text = "Resultados de la sesión",
                modifier = Modifier.padding(
                    horizontal = 20.dp
                ),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )

        }

        if (resultados.isEmpty()) {

            item {

                Card(
                    modifier = Modifier.padding(
                        horizontal = 20.dp
                    ),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    )
                ) {

                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(28.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Icon(
                            imageVector = Icons.Default.FitnessCenter,
                            contentDescription = null,
                            modifier = Modifier.size(42.dp),
                            tint = MaterialTheme.colorScheme.primary
                        )

                        Spacer(
                            modifier = Modifier.height(12.dp)
                        )

                        Text(
                            text = "Aún no hay resultados",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(
                            modifier = Modifier.height(4.dp)
                        )

                        Text(
                            text = "Completa el primer reto para comenzar la sesión.",
                            textAlign = TextAlign.Center,
                            color = MaterialTheme.colorScheme
                                .onSurfaceVariant
                        )

                    }

                }

            }

        } else {

            item {

                EstadisticasSesionCard(
                    resultados = resultados
                )

            }

            itemsIndexed(resultados) { index, resultado ->

                ResultadoParticipanteCard(
                    numero = index + 1,
                    resultado = resultado
                )

            }

            item {

                OutlinedButton(
                    onClick = {
                        resultados.clear()
                        participante = ""
                        resultadoCapturado = ""
                        reiniciarCronometro()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp)
                        .height(52.dp)
                ) {

                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = null
                    )

                    Spacer(
                        modifier = Modifier.padding(
                            horizontal = 5.dp
                        )
                    )

                    Text("Limpiar sesión")

                }

            }

        }

    }

    if (mostrarDialogoResultado) {

        AlertDialog(
            onDismissRequest = {},
            title = {
                Text(
                    text = "¡Tiempo terminado!",
                    fontWeight = FontWeight.Bold
                )
            },
            text = {

                Column {

                    Text(
                        text = participante.trim(),
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.SemiBold
                    )

                    Spacer(
                        modifier = Modifier.height(14.dp)
                    )

                    OutlinedTextField(
                        value = resultadoCapturado,
                        onValueChange = { valor ->

                            resultadoCapturado =
                                valor.filter {
                                    it.isDigit()
                                }

                        },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text("Sentadillas realizadas")
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number
                        ),
                        singleLine = true
                    )

                }

            },
            confirmButton = {

                Button(
                    onClick = {

                        val sentadillas =
                            resultadoCapturado.toIntOrNull()
                                ?: return@Button

                        resultados.add(
                            ResultadoSentadilla(
                                participante = participante
                                    .trim(),
                                sentadillas = sentadillas
                            )
                        )

                        participante = ""
                        resultadoCapturado = ""
                        segundosRestantes =
                            DURACION_RETO_SEGUNDOS
                        mostrarDialogoResultado = false

                    },
                    enabled =
                        resultadoCapturado.toIntOrNull() != null
                ) {

                    Text("Guardar resultado")

                }

            },
            dismissButton = {

                TextButton(
                    onClick = {

                        resultadoCapturado = ""
                        segundosRestantes =
                            DURACION_RETO_SEGUNDOS
                        mostrarDialogoResultado = false

                    }
                ) {

                    Text("Descartar")

                }

            }

        )

    }

}

@Composable
private fun EstadisticasSesionCard(
    resultados: List<ResultadoSentadilla>
) {

    val promedio =
        resultados.map {
            it.sentadillas
        }.average()

    val mayor =
        resultados.maxOfOrNull {
            it.sentadillas
        } ?: 0

    val menor =
        resultados.minOfOrNull {
            it.sentadillas
        } ?: 0

    Card(
        modifier = Modifier.padding(
            horizontal = 20.dp
        ),
        shape = RoundedCornerShape(20.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        )
    ) {

        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Text(
                text = "Resumen",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            HorizontalDivider(
                modifier = Modifier.padding(
                    vertical = 14.dp
                )
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                EstadisticaItem(
                    valor = resultados.size.toString(),
                    titulo = "Participantes"
                )

                EstadisticaItem(
                    valor = promedio.roundToInt().toString(),
                    titulo = "Promedio"
                )

            }

            Spacer(
                modifier = Modifier.height(18.dp)
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {

                EstadisticaItem(
                    valor = mayor.toString(),
                    titulo = "Mayor"
                )

                EstadisticaItem(
                    valor = menor.toString(),
                    titulo = "Menor"
                )

            }

        }

    }

}

@Composable
private fun EstadisticaItem(
    valor: String,
    titulo: String
) {

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = valor,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.primary,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = titulo,
            style = MaterialTheme.typography.bodyMedium
        )

    }

}

@Composable
private fun ResultadoParticipanteCard(
    numero: Int,
    resultado: ResultadoSentadilla
) {

    Card(
        modifier = Modifier.padding(
            horizontal = 20.dp
        ),
        shape = RoundedCornerShape(18.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Surface(
                modifier = Modifier.size(42.dp),
                shape = CircleShape,
                color = MaterialTheme.colorScheme.primaryContainer
            ) {

                Box(
                    contentAlignment = Alignment.Center
                ) {

                    Text(
                        text = numero.toString(),
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme
                            .onPrimaryContainer
                    )

                }

            }

            Spacer(
                modifier = Modifier.padding(
                    horizontal = 8.dp
                )
            )

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = resultado.participante,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = "Resultado registrado",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme
                        .onSurfaceVariant
                )

            }

            Text(
                text = "${resultado.sentadillas}",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )

            Spacer(
                modifier = Modifier.padding(
                    horizontal = 3.dp
                )
            )

            Text(
                text = "sentadillas",
                style = MaterialTheme.typography.bodySmall
            )

        }

    }

}

private fun formatearTiempo(
    segundosTotales: Int
): String {

    val minutos =
        segundosTotales / 60

    val segundos =
        segundosTotales % 60

    return "%02d:%02d".format(
        minutos,
        segundos
    )

}

private fun vibrarDispositivo(
    context: Context
) {

    val vibrator =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {

            val vibratorManager =
                context.getSystemService(
                    Context.VIBRATOR_MANAGER_SERVICE
                ) as VibratorManager

            vibratorManager.defaultVibrator

        } else {

            @Suppress("DEPRECATION")
            context.getSystemService(
                Context.VIBRATOR_SERVICE
            ) as Vibrator

        }

    if (
        Build.VERSION.SDK_INT >=
        Build.VERSION_CODES.O
    ) {

        vibrator.vibrate(
            VibrationEffect.createOneShot(
                700,
                VibrationEffect.DEFAULT_AMPLITUDE
            )
        )

    } else {

        @Suppress("DEPRECATION")
        vibrator.vibrate(700)

    }

}
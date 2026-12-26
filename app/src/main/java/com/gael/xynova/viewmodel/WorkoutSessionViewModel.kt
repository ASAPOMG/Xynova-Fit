package com.gael.xynova.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class WorkoutSessionViewModel {

    private var timerJob: Job? = null

    var ejercicioActual by mutableIntStateOf(0)
        private set

    val seriesCompletadas = mutableStateListOf<Boolean>()

    var descansoActivo by mutableStateOf(false)
        private set

    var tiempoRestante by mutableIntStateOf(0)
        private set

    var rutinaFinalizada by mutableStateOf(false)
        private set

    fun inicializarSeries(total: Int) {

        if (seriesCompletadas.isEmpty()) {

            repeat(total) {
                seriesCompletadas.add(false)
            }

        }

    }

    fun marcarSerie(index: Int) {

        if (index in seriesCompletadas.indices) {
            seriesCompletadas[index] = !seriesCompletadas[index]
        }

    }

    fun iniciarDescanso(segundos: Int) {

        timerJob?.cancel()

        descansoActivo = true
        tiempoRestante = segundos.coerceAtLeast(0)

        timerJob = CoroutineScope(Dispatchers.Main).launch {

            while (tiempoRestante > 0) {
                delay(1_000)
                tiempoRestante--
            }

            descansoActivo = false

        }

    }

    fun completarEjercicio(
        totalEjercicios: Int,
        seriesNuevoEjercicio: Int
    ) {

        if (rutinaFinalizada) {
            return
        }

        if (ejercicioActual < totalEjercicios - 1) {

            ejercicioActual++

            seriesCompletadas.clear()

            repeat(seriesNuevoEjercicio.coerceAtLeast(0)) {
                seriesCompletadas.add(false)
            }

        } else {

            finalizarRutina()

        }

    }

    fun finalizarRutina() {

        timerJob?.cancel()

        descansoActivo = false
        tiempoRestante = 0
        rutinaFinalizada = true

    }

    fun reiniciarRutina(seriesPrimerEjercicio: Int) {

        timerJob?.cancel()

        ejercicioActual = 0
        rutinaFinalizada = false
        descansoActivo = false
        tiempoRestante = 0

        seriesCompletadas.clear()

        repeat(seriesPrimerEjercicio.coerceAtLeast(0)) {
            seriesCompletadas.add(false)
        }

    }

}
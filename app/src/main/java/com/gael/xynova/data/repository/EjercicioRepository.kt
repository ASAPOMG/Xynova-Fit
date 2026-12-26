package com.gael.xynova.data.repository

import com.gael.xynova.data.datasource.EjercicioDataSource
import com.gael.xynova.model.Ejercicio

object EjercicioRepository {

    private val ejercicios: List<Ejercicio>
        get() = EjercicioDataSource.ejercicios

    fun obtenerTodosLosEjercicios(): List<Ejercicio> =
        ejercicios

    fun obtenerEjercicioPorId(id: Int): Ejercicio? =
        ejercicios.firstOrNull { it.id == id }

    fun obtenerEjerciciosPorRutina(rutinaId: Int): List<Ejercicio> {

        val relaciones = RutinaEjercicioRepository.relaciones
            .asSequence()
            .filter { it.rutinaId == rutinaId }
            .sortedBy { it.orden }

        return relaciones.mapNotNull { relacion ->
            obtenerEjercicioPorId(relacion.ejercicioId)
        }.toList()

    }

}
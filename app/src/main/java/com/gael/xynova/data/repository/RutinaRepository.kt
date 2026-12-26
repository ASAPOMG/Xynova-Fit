package com.gael.xynova.data.repository

import com.gael.xynova.model.Rutina

object RutinaRepository {

    fun obtenerRutinas(): List<Rutina> {

        return listOf(

            Rutina(
                id = 1,
                nombre = "Pecho y Tríceps",
                nivel = "Intermedio",
                duracion = "55 min",
                calorias = 360,
                descripcion = "Entrenamiento de empuje para desarrollar el pecho y fortalecer los tríceps mediante ejercicios compuestos y de aislamiento."
            ),

            Rutina(
                id = 2,
                nombre = "Espalda y Bíceps",
                nivel = "Intermedio",
                duracion = "55 min",
                calorias = 370,
                descripcion = "Rutina de tracción enfocada en fortalecer la espalda y desarrollar los bíceps."
            ),

            Rutina(
                id = 3,
                nombre = "Pierna completa",
                nivel = "Intermedio",
                duracion = "65 min",
                calorias = 500,
                descripcion = "Entrenamiento completo para cuádriceps, femorales, glúteos y pantorrillas."
            ),

            Rutina(
                id = 4,
                nombre = "Cardio intenso",
                nivel = "Intermedio",
                duracion = "30 min",
                calorias = 300,
                descripcion = "Circuito cardiovascular con ejercicios dinámicos para mejorar la resistencia y aumentar el gasto energético."
            ),

            Rutina(
                id = 5,
                nombre = "Hombros",
                nivel = "Intermedio",
                duracion = "40 min",
                calorias = 250,
                descripcion = "Rutina enfocada en las tres porciones del deltoides para mejorar fuerza, estabilidad y apariencia del hombro."
            ),

            Rutina(
                id = 6,
                nombre = "Bíceps",
                nivel = "Principiante",
                duracion = "30 min",
                calorias = 190,
                descripcion = "Entrenamiento específico para desarrollar fuerza y volumen en los bíceps y antebrazos."
            ),

            Rutina(
                id = 7,
                nombre = "Tríceps",
                nivel = "Principiante",
                duracion = "30 min",
                calorias = 200,
                descripcion = "Rutina de aislamiento y empuje para fortalecer las distintas porciones del tríceps."
            ),

            Rutina(
                id = 8,
                nombre = "Full Body",
                nivel = "Intermedio",
                duracion = "60 min",
                calorias = 460,
                descripcion = "Entrenamiento de cuerpo completo que combina movimientos de pierna, pecho, espalda, hombros y brazos."
            )

        )

    }

}
package com.gael.xynova.model

data class Ejercicio(

    val id: Int,

    val nombre: String,

    val series: Int,

    val repeticiones: Int,

    val descanso: String,

    val descripcion: String,

    val musculo: String,

    val videoName: String,

    val equipo: String,

    val nivel: String

)
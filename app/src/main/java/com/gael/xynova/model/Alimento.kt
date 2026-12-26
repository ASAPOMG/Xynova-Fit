package com.gael.xynova.model

data class Alimento(

    val id: Int,

    val nombre: String,

    val categoria: String,

    val calorias: Int,

    val proteinas: Double,

    val carbohidratos: Double,

    val grasas: Double,

    val descripcion: String

)
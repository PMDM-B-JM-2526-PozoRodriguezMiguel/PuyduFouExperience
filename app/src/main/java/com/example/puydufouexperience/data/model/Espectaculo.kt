package com.example.puydufouexperience.data.model

data class Espectaculo(
    val id: Int,
    val nombre: String,
    val descripcion: String,
    val duracion: String,
    val horario: String,
    val zona: String,
    val latitud: Double,
    val longitud: Double,
    val imagenResId: Int
)

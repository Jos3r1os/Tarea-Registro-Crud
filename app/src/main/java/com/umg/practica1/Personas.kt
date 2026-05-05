package com.umg.practica1

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "personas")
data class Personas(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre : String,
    val apellido : String,
    val correo : String,
    val edad : Int,
    val telefono : Int
)
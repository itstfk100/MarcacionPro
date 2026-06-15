package com.dam.marcacionpro.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "asistencias")
data class AsistenciaEntity(

    @PrimaryKey(autoGenerate = true)
    val id:Int = 0,

    val tipoMarcacion:String,
    val fechaHora:String,
    val estado:String
)
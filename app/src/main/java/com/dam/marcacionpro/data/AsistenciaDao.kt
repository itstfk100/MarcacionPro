package com.dam.marcacionpro.data

import androidx.room3.Dao
import androidx.room3.Insert
import androidx.room3.Query

@Dao
interface AsistenciaDao {

    @Insert
    fun insertarAsistencia(asistencia: AsistenciaEntity)

    @Query("SELECT * FROM asistencias ORDER BY id DESC")
    fun obtenerHistorial(): List<AsistenciaEntity>
}
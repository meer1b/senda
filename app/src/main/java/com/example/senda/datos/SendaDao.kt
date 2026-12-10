package com.example.senda.datos

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface SendaDao {

    @Insert
    suspend fun insertarPerfil(perfil: Perfil): Long

    @Insert
    suspend fun insertarRutina(rutina: Rutina): Long

    @Insert
    suspend fun insertarTareas(tareas: List<Tarea>)

    @Query("SELECT * FROM perfil ORDER BY nombre")
    suspend fun listarPerfiles(): List<Perfil>

    @Query("SELECT * FROM perfil WHERE id = :id")
    suspend fun perfilPorId(id: Long): Perfil?

    @Query("SELECT * FROM rutina WHERE perfilId = :perfilId ORDER BY nombre")
    suspend fun rutinasDePerfil(perfilId: Long): List<Rutina>

    // Igual que la anterior, pero "en directo": cada vez que cambia la tabla, emite la lista nueva
    @Query("SELECT * FROM rutina WHERE perfilId = :perfilId ORDER BY nombre")
    fun observarRutinasDePerfil(perfilId: Long): Flow<List<Rutina>>

    @Query("SELECT * FROM rutina WHERE id = :id")
    suspend fun rutinaPorId(id: Long): Rutina?

    @Query("SELECT * FROM tarea WHERE rutinaId = :rutinaId ORDER BY orden")
    suspend fun tareasDeRutina(rutinaId: Long): List<Tarea>
}
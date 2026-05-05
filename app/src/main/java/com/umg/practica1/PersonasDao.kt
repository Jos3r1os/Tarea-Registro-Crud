package com.umg.practica1

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface PersonasDao {
@Query("select * from personas")
fun getAllPersonas(): Flow<List<Personas>>

@Insert
suspend fun insertPersona(persona : Personas)

@Query("delete from personas")
suspend fun deleteALl()
}
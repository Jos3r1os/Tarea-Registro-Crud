package com.umg.practica1

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Personas ::class], version = 1)
abstract class AppDatabase : RoomDatabase(){
    abstract fun personasDao() : PersonasDao

    companion object{
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase (context: Context): AppDatabase{
            return INSTANCE ?: synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "personas_database"
                ).build()
                INSTANCE  = instance
                instance
            }
        }
    }

}
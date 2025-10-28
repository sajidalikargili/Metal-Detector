package com.example.metaldetector.roomdatabase

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [MetalData::class], version = 1, exportSchema = false)
 abstract class MetaDatabase:RoomDatabase() {
    abstract fun metaDoa():MetalDao
    companion object{
        @Volatile
        private var INSTANCE:MetaDatabase?=null
        fun getDatabase(context: Context):MetaDatabase{
           return  INSTANCE ?: synchronized(this){
               val intance=Room.databaseBuilder(context.applicationContext,MetaDatabase::class.java,
                   "metal_db").build()
                 INSTANCE=intance
               intance
           }
        }
    }
}
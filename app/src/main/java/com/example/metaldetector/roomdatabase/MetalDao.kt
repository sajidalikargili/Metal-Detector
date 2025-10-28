package com.example.metaldetector.roomdatabase

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import java.util.concurrent.Flow

@Dao
interface MetalDao {
@Insert(onConflict = OnConflictStrategy.REPLACE)
suspend fun insertMetalData(metalData: MetalData)
@Query("SELECT * FROM METAL_DETECTOR ORDER BY timestamp DESC")
fun getAllData():kotlinx.coroutines.flow.Flow<List<MetalData>>
}
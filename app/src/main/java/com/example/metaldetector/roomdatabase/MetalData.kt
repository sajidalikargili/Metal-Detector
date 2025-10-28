package com.example.metaldetector.roomdatabase

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "metal_detector")
data class MetalData(
    @PrimaryKey(autoGenerate = true) val id: Int=0,
    val timestamp: Long,
    val value:Double
)

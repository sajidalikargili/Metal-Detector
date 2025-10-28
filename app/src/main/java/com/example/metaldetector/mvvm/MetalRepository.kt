package com.example.metaldetector.mvvm

import android.util.Log
import androidx.lifecycle.LiveData
import com.example.metaldetector.roomdatabase.MetalData
import com.example.metaldetector.roomdatabase.MetalDao
import kotlinx.coroutines.flow.Flow

class MetalRepository(private val metalDao: MetalDao) {
  suspend  fun insertMetalData(metalData: MetalData){
   try {
     metalDao.insertMetalData(metalData = metalData)
   } catch (e:Exception){
     Log.d("METALREPOSITORY","insert failed",e)
   }
    }
    fun getMetaData():Flow<List<MetalData>>{
      return  metalDao.getAllData()
    }
}
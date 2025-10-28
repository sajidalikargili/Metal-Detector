package com.example.metaldetector.mvvm

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.metaldetector.roomdatabase.MetalData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MetalDataViewModel(private val metalRepository: MetalRepository):ViewModel() {
    val metalDataList:StateFlow<List<MetalData>> = metalRepository.getMetaData().stateIn(scope = viewModelScope,started=SharingStarted.WhileSubscribed(5000), initialValue = emptyList())
    fun insertMetalData(timestamp: Long, value: Double){
      viewModelScope.launch {
          metalRepository.insertMetalData(MetalData(timestamp = timestamp, value = value))
      }
    }
}
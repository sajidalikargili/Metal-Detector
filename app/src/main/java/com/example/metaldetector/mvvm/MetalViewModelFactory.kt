package com.example.metaldetector.mvvm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class MetalViewModelFactory(private val  repository: MetalRepository):ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return  when{
            modelClass.isAssignableFrom(MetalDataViewModel::class.java) ->
                MetalDataViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class :${modelClass.name}")
        }
    }
}
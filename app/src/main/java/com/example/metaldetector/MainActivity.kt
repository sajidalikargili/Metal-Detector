package com.example.metaldetector
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.os.Build
import android.os.Bundle
import android.os.VibrationEffect
import android.os.Vibrator
import android.util.Log
import android.view.MenuItem
import android.widget.ProgressBar
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.metaldetector.R.id.metal_detector
import com.example.metaldetector.databinding.ActivityMainBinding
import com.example.metaldetector.fragment.HistoryDetectorFragment
import com.example.metaldetector.fragment.MetalDetectorFragment
import com.example.metaldetector.mvvm.MetalDataViewModel
import com.example.metaldetector.mvvm.MetalRepository
import com.example.metaldetector.mvvm.MetalViewModelFactory
import com.example.metaldetector.roomdatabase.MetaDatabase
import com.google.android.material.bottomnavigation.BottomNavigationView
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlin.math.sqrt

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
         binding=ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        if (savedInstanceState==null){
            supportFragmentManager.beginTransaction().replace(R.id.fragment_container,MetalDetectorFragment()).commit()
        }
        setUpBottomNavigation()


    }


    private  fun setUpBottomNavigation(){
       binding.bottomNavigation.setOnItemSelectedListener {menuItem->
           when(menuItem.itemId){
               R.id.metal_detector ->{
                    addFragment(MetalDetectorFragment())
                   true
               }
               R.id.history_detector ->{
                    addFragment(HistoryDetectorFragment())
                   true
               }
                else -> true
           }

       }
    }

    private  fun addFragment(fragment: Fragment){
        supportFragmentManager.beginTransaction().replace(R.id.fragment_container,fragment)
            .commit()
    }


}
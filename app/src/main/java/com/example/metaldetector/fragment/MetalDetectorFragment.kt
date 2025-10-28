package com.example.metaldetector.fragment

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
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.content.ContextCompat.getSystemService
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.room.Dao
import com.example.metaldetector.R
import com.example.metaldetector.databinding.FragmentMetalDetectorBinding
import com.example.metaldetector.mvvm.MetalDataViewModel
import com.example.metaldetector.mvvm.MetalRepository
import com.example.metaldetector.mvvm.MetalViewModelFactory
import com.example.metaldetector.roomdatabase.MetaDatabase
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import kotlin.math.sqrt

class MetalDetectorFragment : Fragment(),SensorEventListener {
    private var _binding:FragmentMetalDetectorBinding?=null
    private val binding get() = _binding!!
    private lateinit var viewModel: MetalDataViewModel
    private lateinit var sensorManager: SensorManager
    private var magnetometer: Sensor?=null
    private var isDetecteing:Boolean=false
    private  var metalDetectValue:Double = 0.0
    private var lastDetectionTime=0L
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding= FragmentMetalDetectorBinding.inflate(layoutInflater,container,false)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        sensorManager=requireActivity().getSystemService(Context.SENSOR_SERVICE) as  SensorManager
        magnetometer=sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)
        if (magnetometer==null){
            Toast.makeText(requireActivity(),"Megnetometer Sensor Found", Toast.LENGTH_SHORT).show()
            binding.startButton.isEnabled=false
        }
        Log.d("HISTORY","${metalDetectValue}")
        val dao =MetaDatabase.getDatabase(requireContext()).metaDoa()
        val repository = MetalRepository(dao)
        val factory = MetalViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[MetalDataViewModel::class.java]

        binding.progressBar.max=1000
        setUpListner()

    }
    private  fun setUpListner(){
        startandStopMetalDetector()

    }
    private fun  startandStopMetalDetector(){
        binding.startButton.setOnClickListener {
            if (!isDetecteing){
                isDetecteing=true
                binding.startButton.text="Stop Metal Detector"
                magnetometer.also {
                    sensorManager.registerListener(this,it,SensorManager.SENSOR_DELAY_UI)}
            } else{
                isDetecteing=false
                binding.startButton.text="Start Metal Detecto"
                magnetometer.also {
                    sensorManager.unregisterListener(this)
                }
            }
        }
    }

    override fun onSensorChanged(event: SensorEvent?) {
        if (isDetecteing && event?.sensor?.type == Sensor.TYPE_MAGNETIC_FIELD) {
            val x = event.values[0]
            val y = event.values[1]
            val z = event.values[2]

            val magnitude = sqrt((x * x + y * y + z * z).toDouble())
            binding.statuseText.text = "Magnetic Field: %.2f µT".format(magnitude)
            val value=magnitude.toInt().coerceAtMost(binding.progressBar.max)
            binding.progressBar.progress=value
            metalDetectValue=magnitude

            if (magnitude > 60) { // threshold for metal detection
                val currentTime=System.currentTimeMillis()
                if (currentTime -lastDetectionTime>2000){
                    Toast.makeText(requireContext(), "Metal Detected!", Toast.LENGTH_SHORT).show()
                    val vibrator =requireContext().getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        vibrator.vibrate(VibrationEffect.createOneShot(300, VibrationEffect.DEFAULT_AMPLITUDE))
                    } else {
                        @Suppress("DEPRECATION")
                        vibrator.vibrate(300)
                    }
                    lastDetectionTime=currentTime
                    if (magnitude>100){
                        viewModel.insertMetalData(System.currentTimeMillis(),metalDetectValue)
                    }
                }

            }
        }
    }
    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {

    }
    override fun onPause() {
        super.onPause()
        if (isDetecteing) sensorManager.unregisterListener(this)

    }

    override fun onDestroy() {
        super.onDestroy()
        if (isDetecteing) sensorManager.unregisterListener(this)
    }

}
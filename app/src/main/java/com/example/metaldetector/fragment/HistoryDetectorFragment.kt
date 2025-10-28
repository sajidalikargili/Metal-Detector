package com.example.metaldetector.fragment
import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.metaldetector.adapter.HistoryDetectorAdapter
import com.example.metaldetector.databinding.FragmentHistoryDetectorBinding
import com.example.metaldetector.model.HistoryDetector
import com.example.metaldetector.mvvm.MetalDataViewModel
import com.example.metaldetector.mvvm.MetalRepository
import com.example.metaldetector.mvvm.MetalViewModelFactory
import com.example.metaldetector.roomdatabase.MetaDatabase
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch
import java.sql.Date
import java.text.SimpleDateFormat
import java.util.Locale

class HistoryDetectorFragment : Fragment() {
    private var _binding:FragmentHistoryDetectorBinding?=null
    private val binding get() = _binding!!
    private lateinit var viewModel: MetalDataViewModel
    lateinit var historyDetectorAdapter: HistoryDetectorAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
         _binding= FragmentHistoryDetectorBinding.inflate(layoutInflater,container,false)
        return binding.root
    }

    @SuppressLint("UnsafeRepeatOnLifecycleDetector")
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val dao = MetaDatabase.getDatabase(requireContext()).metaDoa()
        val repository = MetalRepository(dao)
        val factory = MetalViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory)[MetalDataViewModel::class.java]
        historyDetectorAdapter= HistoryDetectorAdapter()
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED){
                viewModel.metalDataList.collectLatest { data->
                    val historyList=data.map { metalData ->
                        HistoryDetector(
                            formateTime = metalData.timestamp.toFormattedDate(),
                            value = metalData.value.toString(),
                        )
                    }
                    historyDetectorAdapter.submitList(historyList)
                    data.forEach {
                        Log.d("HISTRYDATA","Timestamp:${it.timestamp},Value:${it.value}")
                    }
                    }

            }
        }
        setUpRecyclerView()
    }
  private  fun Long.toFormattedDate():String{
        val date=Date(this)
        val formate=SimpleDateFormat("dd,MMM ,yyyy,hh:mm a", Locale.getDefault())
        return  formate.format(date)
    }
    private  fun setUpRecyclerView(){
        binding.recyclerViewHistory.layoutManager=LinearLayoutManager(requireContext())
        binding.recyclerViewHistory.adapter=historyDetectorAdapter
    }
}
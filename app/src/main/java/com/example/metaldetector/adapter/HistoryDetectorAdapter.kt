package com.example.metaldetector.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.metaldetector.databinding.ItemMetalHistoryBinding
import com.example.metaldetector.model.HistoryDetector

class HistoryDetectorAdapter:RecyclerView.Adapter<HistoryDetectorAdapter.HistoryDetectorViewHolder>() {
    val historyDetectorList= mutableListOf<HistoryDetector>()
   class HistoryDetectorViewHolder(private val binding: ItemMetalHistoryBinding):RecyclerView.ViewHolder(binding.root){
       fun bind(historyDetector: HistoryDetector){
           binding.tvTimestamp.text=historyDetector.formateTime
           binding.tvValue.text=historyDetector.value
       }
   }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): HistoryDetectorViewHolder {
        val binding=ItemMetalHistoryBinding.inflate(LayoutInflater.from(parent.context),parent,false)
        return  HistoryDetectorViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return  historyDetectorList.size
    }

    override fun onBindViewHolder(holder: HistoryDetectorViewHolder, position: Int) {
        holder.bind(historyDetectorList[position])
    }
    fun submitList(newList: List<HistoryDetector>){
        historyDetectorList.clear()
        historyDetectorList.addAll(newList)
        notifyDataSetChanged()
    }
}
package com.example.consultlink.ui.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.consultlink.databinding.ItemSlotBinding
import com.example.consultlink.model.ConsultationSlot

class SlotAdapter(
    private val slots: List<ConsultationSlot>,
    private val onBookClick: (ConsultationSlot) -> Unit
) : RecyclerView.Adapter<SlotAdapter.SlotViewHolder>() {

    class SlotViewHolder(val binding: ItemSlotBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SlotViewHolder {
        val binding = ItemSlotBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SlotViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SlotViewHolder, position: Int) {
        val slot = slots[position]
        holder.binding.tvSlotDateTime.text = "${slot.date} | ${slot.startTime} - ${slot.endTime}"
        if (slot.isOpen) {
            holder.binding.tvSlotStatus.text = "Available"
            holder.binding.tvSlotStatus.setTextColor(Color.parseColor("#2E7D32"))
            holder.binding.btnBookSlot.isEnabled = true
            holder.binding.btnBookSlot.visibility = View.VISIBLE
        } else {
            holder.binding.tvSlotStatus.text = "Booked / Taken"
            holder.binding.tvSlotStatus.setTextColor(Color.parseColor("#C62828"))
            holder.binding.btnBookSlot.isEnabled = false
            holder.binding.btnBookSlot.visibility = View.GONE
        }
        holder.binding.btnBookSlot.setOnClickListener { onBookClick(slot) }
    }

    override fun getItemCount(): Int = slots.size
}

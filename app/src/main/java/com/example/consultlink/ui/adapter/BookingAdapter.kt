package com.example.consultlink.ui.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.consultlink.databinding.ItemBookingBinding
import com.example.consultlink.model.Booking
import com.example.consultlink.model.BookingStatus

class BookingAdapter(
    private val bookings: List<Booking>,
    private val isFacultyView: Boolean,
    private val onAction1: (Booking) -> Unit, // e.g. Approve or Cancel
    private val onAction2: (Booking) -> Unit  // e.g. Decline or Complete
) : RecyclerView.Adapter<BookingAdapter.BookingViewHolder>() {

    class BookingViewHolder(val binding: ItemBookingBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookingViewHolder {
        val binding = ItemBookingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BookingViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BookingViewHolder, position: Int) {
        val b = bookings[position]
        if (isFacultyView) {
            holder.binding.tvBookingParty.text = "Student: ${b.studentName}"
        } else {
            holder.binding.tvBookingParty.text = "Faculty: ${b.facultyName}"
        }

        holder.binding.tvBookingDateTime.text = "${b.date} | ${b.startTime} - ${b.endTime}"
        holder.binding.tvBookingTopic.text = "Topic: ${b.topic}"
        holder.binding.tvBookingStatus.text = b.status.name

        // Status color
        when (b.status) {
            BookingStatus.APPROVED -> holder.binding.tvBookingStatus.setTextColor(Color.parseColor("#2E7D32"))
            BookingStatus.PENDING -> holder.binding.tvBookingStatus.setTextColor(Color.parseColor("#EF6C00"))
            BookingStatus.DECLINED, BookingStatus.CANCELLED -> holder.binding.tvBookingStatus.setTextColor(Color.parseColor("#C62828"))
            BookingStatus.COMPLETED -> holder.binding.tvBookingStatus.setTextColor(Color.parseColor("#1565C0"))
        }

        // Action buttons setup
        holder.binding.btnAction1.visibility = View.GONE
        holder.binding.btnAction2.visibility = View.GONE

        if (isFacultyView) {
            if (b.status == BookingStatus.PENDING) {
                holder.binding.btnAction1.text = "Approve"
                holder.binding.btnAction1.visibility = View.VISIBLE
                holder.binding.btnAction1.setOnClickListener { onAction1(b) }

                holder.binding.btnAction2.text = "Decline"
                holder.binding.btnAction2.visibility = View.VISIBLE
                holder.binding.btnAction2.setOnClickListener { onAction2(b) }
            } else if (b.status == BookingStatus.APPROVED) {
                holder.binding.btnAction1.text = "Complete"
                holder.binding.btnAction1.visibility = View.VISIBLE
                holder.binding.btnAction1.setOnClickListener { onAction1(b) }

                holder.binding.btnAction2.text = "Cancel"
                holder.binding.btnAction2.visibility = View.VISIBLE
                holder.binding.btnAction2.setOnClickListener { onAction2(b) }
            }
        } else {
            // Student view
            if (b.status == BookingStatus.PENDING || b.status == BookingStatus.APPROVED) {
                holder.binding.btnAction1.text = "Cancel"
                holder.binding.btnAction1.visibility = View.VISIBLE
                holder.binding.btnAction1.setOnClickListener { onAction1(b) }
            }
        }
    }

    override fun getItemCount(): Int = bookings.size
}

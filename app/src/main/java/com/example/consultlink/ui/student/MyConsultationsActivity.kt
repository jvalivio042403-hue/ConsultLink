package com.example.consultlink.ui.student

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.consultlink.data.ConsultLinkRepository
import com.example.consultlink.databinding.ActivityMyConsultationsBinding
import com.example.consultlink.ui.adapter.BookingAdapter

class MyConsultationsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMyConsultationsBinding
    private lateinit var repo: ConsultLinkRepository
    private lateinit var bookingAdapter: BookingAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMyConsultationsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repo = ConsultLinkRepository(this)
        setSupportActionBar(binding.toolbarMyConsultations)
        supportActionBar?.title = "My Consultations"

        loadBookings()
    }

    private fun loadBookings() {
        val prefs = getSharedPreferences("ConsultLinkPrefs", MODE_PRIVATE)
        val studentId = prefs.getString("loggedInUserId", "") ?: ""

        val bookings = repo.getBookings().filter { it.studentId == studentId }

        bookingAdapter = BookingAdapter(bookings, isFacultyView = false,
            onAction1 = { booking ->
                // Cancel booking
                val (success, message) = repo.cancelBooking(booking.bookingId, studentId)
                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
                if (success) loadBookings()
            },
            onAction2 = {
                // Not used in student view action 2
            }
        )

        binding.rvMyConsultations.layoutManager = LinearLayoutManager(this)
        binding.rvMyConsultations.adapter = bookingAdapter
    }
}

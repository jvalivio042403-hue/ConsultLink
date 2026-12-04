package com.example.consultlink.ui.faculty

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.consultlink.R
import com.example.consultlink.data.ConsultLinkRepository
import com.example.consultlink.databinding.ActivityFacultyHomeBinding
import com.example.consultlink.model.BookingStatus
import com.example.consultlink.ui.adapter.BookingAdapter
import com.example.consultlink.ui.auth.LoginActivity
import com.example.consultlink.ui.student.AlertsActivity

class FacultyHomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFacultyHomeBinding
    private lateinit var repo: ConsultLinkRepository
    private lateinit var bookingAdapter: BookingAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFacultyHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repo = ConsultLinkRepository(this)
        setSupportActionBar(binding.toolbarFaculty)
        supportActionBar?.title = "ConsultLink - Faculty Portal"

        binding.btnSetAvailability.setOnClickListener {
            startActivity(Intent(this, SetAvailabilityActivity::class.java))
        }

        loadRequests()
    }

    override fun onResume() {
        super.onResume()
        loadRequests()
    }

    private fun loadRequests() {
        val prefs = getSharedPreferences("ConsultLinkPrefs", MODE_PRIVATE)
        val facultyId = prefs.getString("loggedInUserId", "") ?: ""

        val bookings = repo.getBookings().filter { it.facultyId == facultyId }

        bookingAdapter = BookingAdapter(bookings, isFacultyView = true,
            onAction1 = { booking ->
                // Action 1: Approve (if PENDING) or Complete (if APPROVED)
                val newStatus = if (booking.status == BookingStatus.PENDING) BookingStatus.APPROVED else BookingStatus.COMPLETED
                val msg = repo.updateBookingStatus(booking.bookingId, newStatus)
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
                loadRequests()
            },
            onAction2 = { booking ->
                // Action 2: Decline (if PENDING) or Cancel (if APPROVED)
                val newStatus = if (booking.status == BookingStatus.PENDING) BookingStatus.DECLINED else BookingStatus.CANCELLED
                val msg = repo.updateBookingStatus(booking.bookingId, newStatus)
                Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
                loadRequests()
            }
        )

        binding.rvFacultyBookings.layoutManager = LinearLayoutManager(this)
        binding.rvFacultyBookings.adapter = bookingAdapter
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.action_alerts -> {
                startActivity(Intent(this, AlertsActivity::class.java))
                return true
            }
            R.id.action_logout -> {
                val prefs = getSharedPreferences("ConsultLinkPrefs", MODE_PRIVATE)
                prefs.edit().clear().apply()
                startActivity(Intent(this, LoginActivity::class.java))
                finish()
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }
}

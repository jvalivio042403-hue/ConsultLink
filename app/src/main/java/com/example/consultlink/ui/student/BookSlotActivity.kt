package com.example.consultlink.ui.student

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.consultlink.data.ConsultLinkRepository
import com.example.consultlink.databinding.ActivityBookSlotBinding
import com.example.consultlink.databinding.DialogBookingTopicBinding
import com.example.consultlink.ui.adapter.SlotAdapter

class BookSlotActivity : AppCompatActivity() {
    private lateinit var binding: ActivityBookSlotBinding
    private lateinit var repo: ConsultLinkRepository
    private lateinit var slotAdapter: SlotAdapter
    private var facultyId: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityBookSlotBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repo = ConsultLinkRepository(this)
        facultyId = intent.getStringExtra("facultyId") ?: ""

        val faculty = repo.getUserById(facultyId)
        binding.tvFacultyDetailName.text = "Slots for ${faculty?.fullName ?: "Faculty"}"

        loadSlots()
    }

    private fun loadSlots() {
        val slots = repo.getSlots().filter { it.facultyId == facultyId }
        slotAdapter = SlotAdapter(slots) { slot ->
            showTopicDialog(slot.slotId)
        }
        binding.rvSlots.layoutManager = LinearLayoutManager(this)
        binding.rvSlots.adapter = slotAdapter
    }

    private fun showTopicDialog(slotId: String) {
        val dialogBinding = DialogBookingTopicBinding.inflate(layoutInflater)
        AlertDialog.Builder(this)
            .setTitle("Book Consultation")
            .setView(dialogBinding.root)
            .setPositiveButton("Confirm Booking") { _, _ ->
                val topic = dialogBinding.etBookingTopic.text.toString().trim()
                if (topic.isEmpty()) {
                    Toast.makeText(this, "Please enter a topic", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                val prefs = getSharedPreferences("ConsultLinkPrefs", MODE_PRIVATE)
                val studentId = prefs.getString("loggedInUserId", "") ?: ""
                val student = repo.getUserById(studentId)

                if (student != null) {
                    val (success, message) = repo.bookSlot(student.userId, student.fullName, slotId, topic)
                    Toast.makeText(this, message, Toast.LENGTH_LONG).show()
                    if (success) {
                        loadSlots()
                    }
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
}

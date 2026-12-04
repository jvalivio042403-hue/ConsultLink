package com.example.consultlink.ui.faculty

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.consultlink.data.ConsultLinkRepository
import com.example.consultlink.databinding.ActivitySetAvailabilityBinding
import com.example.consultlink.model.ConsultationSlot
import com.example.consultlink.ui.adapter.SlotAdapter

class SetAvailabilityActivity : AppCompatActivity() {
    private lateinit var binding: ActivitySetAvailabilityBinding
    private lateinit var repo: ConsultLinkRepository
    private lateinit var slotAdapter: SlotAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySetAvailabilityBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repo = ConsultLinkRepository(this)

        val prefs = getSharedPreferences("ConsultLinkPrefs", MODE_PRIVATE)
        val facultyId = prefs.getString("loggedInUserId", "") ?: ""
        val faculty = repo.getUserById(facultyId)

        binding.btnAddSlot.setOnClickListener {
            val date = binding.etSlotDate.text.toString().trim()
            val startTime = binding.etStartTime.text.toString().trim()
            val endTime = binding.etEndTime.text.toString().trim()

            if (date.isEmpty() || startTime.isEmpty() || endTime.isEmpty()) {
                Toast.makeText(this, "Please fill in all slot details", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // BR-03 check: end time must be later than start time
            if (startTime >= endTime) {
                Toast.makeText(this, "End time must be later than start time (BR-03)", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newSlot = ConsultationSlot(
                slotId = "s_" + System.currentTimeMillis(),
                facultyId = facultyId,
                facultyName = faculty?.fullName ?: "Faculty",
                date = date,
                startTime = startTime,
                endTime = endTime,
                isOpen = true
            )

            repo.addSlot(newSlot)
            Toast.makeText(this, "Consultation slot added successfully!", Toast.LENGTH_SHORT).show()
            binding.etSlotDate.text?.clear()
            binding.etStartTime.text?.clear()
            binding.etEndTime.text?.clear()
            loadMySlots(facultyId)
        }

        loadMySlots(facultyId)
    }

    private fun loadMySlots(facultyId: String) {
        val mySlots = repo.getSlots().filter { it.facultyId == facultyId }
        slotAdapter = SlotAdapter(mySlots) { slot ->
            // Faculty can delete/toggle or view slot
            Toast.makeText(this, "Slot on ${slot.date} (${slot.startTime}-${slot.endTime}) [Status: ${if(slot.isOpen) "Open" else "Booked"}]", Toast.LENGTH_SHORT).show()
        }
        binding.rvMyCreatedSlots.layoutManager = LinearLayoutManager(this)
        binding.rvMyCreatedSlots.adapter = slotAdapter
    }
}

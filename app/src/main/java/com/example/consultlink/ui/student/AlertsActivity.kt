package com.example.consultlink.ui.student

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.consultlink.data.ConsultLinkRepository
import com.example.consultlink.databinding.ActivityAlertsBinding
import com.example.consultlink.ui.adapter.NotificationAdapter

class AlertsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAlertsBinding
    private lateinit var repo: ConsultLinkRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAlertsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repo = ConsultLinkRepository(this)
        setSupportActionBar(binding.toolbarAlerts)
        supportActionBar?.title = "In-App Alerts"

        val prefs = getSharedPreferences("ConsultLinkPrefs", MODE_PRIVATE)
        val userId = prefs.getString("loggedInUserId", "") ?: ""

        val notifications = repo.getNotifications(userId)
        val adapter = NotificationAdapter(notifications)
        binding.rvAlerts.layoutManager = LinearLayoutManager(this)
        binding.rvAlerts.adapter = adapter
    }
}

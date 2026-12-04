package com.example.consultlink.ui.student

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.consultlink.R
import com.example.consultlink.data.ConsultLinkRepository
import com.example.consultlink.databinding.ActivityStudentHomeBinding
import com.example.consultlink.model.UserRole
import com.example.consultlink.ui.adapter.FacultyAdapter
import com.example.consultlink.ui.auth.LoginActivity

class StudentHomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityStudentHomeBinding
    private lateinit var repo: ConsultLinkRepository
    private lateinit var facultyAdapter: FacultyAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStudentHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repo = ConsultLinkRepository(this)
        setSupportActionBar(binding.toolbarStudent)
        supportActionBar?.title = "ConsultLink - Student Portal"

        binding.btnMyConsultations.setOnClickListener {
            startActivity(Intent(this, MyConsultationsActivity::class.java))
        }

        setupRecyclerView()
    }

    override fun onResume() {
        super.onResume()
        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        val allUsers = repo.getUsers()
        val facultyList = allUsers.filter { it.role == UserRole.FACULTY && it.isActive }
        val slots = repo.getSlots()
        val openSlotsMap = slots.filter { it.isOpen }.groupBy { it.facultyId }.mapValues { it.value.size }

        facultyAdapter = FacultyAdapter(facultyList, openSlotsMap) { faculty ->
            val intent = Intent(this, BookSlotActivity::class.java)
            intent.putExtra("facultyId", faculty.userId)
            startActivity(intent)
        }

        binding.rvFacultyList.layoutManager = LinearLayoutManager(this)
        binding.rvFacultyList.adapter = facultyAdapter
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

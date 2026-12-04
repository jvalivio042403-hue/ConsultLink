package com.example.consultlink.ui.admin

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.consultlink.R
import com.example.consultlink.data.ConsultLinkRepository
import com.example.consultlink.databinding.ActivityAdminHomeBinding
import com.example.consultlink.ui.adapter.UserAdapter
import com.example.consultlink.ui.auth.LoginActivity

class AdminHomeActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAdminHomeBinding
    private lateinit var repo: ConsultLinkRepository
    private lateinit var userAdapter: UserAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAdminHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repo = ConsultLinkRepository(this)
        setSupportActionBar(binding.toolbarAdmin)
        supportActionBar?.title = "ConsultLink - Admin Portal"

        loadUsers()
    }

    private fun loadUsers() {
        val users = repo.getUsers()
        userAdapter = UserAdapter(users) { user ->
            // Toggle active status (deactivate inactive faculty profiles / accounts as per FR-12)
            val updated = user.copy(isActive = !user.isActive)
            repo.updateUser(updated)
            Toast.makeText(this, "User ${updated.fullName} status updated to ${if(updated.isActive) "Active" else "Deactivated"}", Toast.LENGTH_SHORT).show()
            loadUsers()
        }
        binding.rvAdminUsers.layoutManager = LinearLayoutManager(this)
        binding.rvAdminUsers.adapter = userAdapter
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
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

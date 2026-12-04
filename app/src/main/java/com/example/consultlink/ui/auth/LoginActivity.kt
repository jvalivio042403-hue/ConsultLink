package com.example.consultlink.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.consultlink.data.ConsultLinkRepository
import com.example.consultlink.databinding.ActivityLoginBinding
import com.example.consultlink.model.UserRole
import com.example.consultlink.ui.admin.AdminHomeActivity
import com.example.consultlink.ui.faculty.FacultyHomeActivity
import com.example.consultlink.ui.student.StudentHomeActivity

class LoginActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLoginBinding
    private lateinit var repo: ConsultLinkRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repo = ConsultLinkRepository(this)

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val user = repo.getUserByEmail(email)
            if (user == null || user.password != password) {
                Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (!user.isActive) {
                Toast.makeText(this, "Account is deactivated by administrator", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Save logged-in user in SharedPreferences
            val prefs = getSharedPreferences("ConsultLinkPrefs", MODE_PRIVATE)
            prefs.edit().putString("loggedInUserId", user.userId).apply()

            Toast.makeText(this, "Welcome, ${user.fullName}!", Toast.LENGTH_SHORT).show()

            when (user.role) {
                UserRole.STUDENT -> {
                    startActivity(Intent(this, StudentHomeActivity::class.java))
                }
                UserRole.FACULTY -> {
                    startActivity(Intent(this, FacultyHomeActivity::class.java))
                }
                UserRole.ADMIN -> {
                    startActivity(Intent(this, AdminHomeActivity::class.java))
                }
            }
            finish()
        }

        binding.tvSwitchToRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}

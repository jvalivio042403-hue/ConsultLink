package com.example.consultlink.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.consultlink.data.ConsultLinkRepository
import com.example.consultlink.databinding.ActivityRegisterBinding
import com.example.consultlink.model.User
import com.example.consultlink.model.UserRole
import java.text.SimpleDateFormat
import java.util.*

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding
    private lateinit var repo: ConsultLinkRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        repo = ConsultLinkRepository(this)

        binding.btnRegister.setOnClickListener {
            val fullName = binding.etFullName.text.toString().trim()
            val idNumber = binding.etIdNumber.text.toString().trim()
            val email = binding.etRegEmail.text.toString().trim()
            val password = binding.etRegPassword.text.toString().trim()
            val role = if (binding.rbStudent.isChecked) UserRole.STUDENT else UserRole.FACULTY

            if (fullName.isEmpty() || idNumber.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (repo.getUserByEmail(email) != null) {
                Toast.makeText(this, "Email is already registered", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val newUser = User(
                userId = "u_" + System.currentTimeMillis(),
                fullName = fullName,
                idNumber = idNumber,
                email = email,
                role = role,
                department = "College of Computer Studies",
                isActive = true,
                createdAt = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date()),
                password = password
            )

            repo.addUser(newUser)
            Toast.makeText(this, "Registration successful! Please login.", Toast.LENGTH_LONG).show()
            finish()
        }

        binding.tvSwitchToLogin.setOnClickListener {
            finish()
        }
    }
}

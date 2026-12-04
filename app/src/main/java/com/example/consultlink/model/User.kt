package com.example.consultlink.model

import java.io.Serializable

enum class UserRole {
    STUDENT, FACULTY, ADMIN
}

data class User(
    val userId: String,
    val fullName: String,
    val idNumber: String,
    val email: String,
    val role: UserRole,
    val department: String,
    val isActive: Boolean = true,
    val createdAt: String,
    val password: String = "password123"
) : Serializable

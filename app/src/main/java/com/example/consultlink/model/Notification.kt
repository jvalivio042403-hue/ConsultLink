package com.example.consultlink.model

import java.io.Serializable

data class Notification(
    val notifId: String,
    val userId: String, // recipient student or faculty id
    val bookingId: String,
    val message: String,
    val isRead: Boolean = false,
    val createdAt: String
) : Serializable

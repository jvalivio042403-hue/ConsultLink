package com.example.consultlink.model

import java.io.Serializable

enum class BookingStatus {
    PENDING, APPROVED, DECLINED, COMPLETED, CANCELLED
}

data class Booking(
    val bookingId: String,
    val studentId: String,
    val studentName: String,
    val facultyId: String,
    val facultyName: String,
    val slotId: String,
    val date: String,
    val startTime: String,
    val endTime: String,
    val topic: String,
    val status: BookingStatus = BookingStatus.PENDING,
    val createdAt: String
) : Serializable

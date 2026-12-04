package com.example.consultlink.model

import java.io.Serializable

data class ConsultationSlot(
    val slotId: String,
    val facultyId: String,
    val facultyName: String,
    val date: String, // e.g. "2026-11-06"
    val startTime: String, // e.g. "13:00"
    val endTime: String, // e.g. "13:30"
    val isOpen: Boolean = true
) : Serializable

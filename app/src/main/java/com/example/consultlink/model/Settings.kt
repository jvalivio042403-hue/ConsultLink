package com.example.consultlink.model

import java.io.Serializable

data class Settings(
    val maxApprovedPerWeek: Int = 3,
    val minHoursBefore: Int = 12,
    val slotMinutes: Int = 30
) : Serializable

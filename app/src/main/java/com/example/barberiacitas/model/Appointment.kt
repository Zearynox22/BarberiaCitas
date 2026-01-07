package com.example.barberiacitas.model

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf


enum class AppointmentStatus {
    PENDING,
    CONFIRMED,
    CANCELLED
}

data class Appointment(
    val service: String,
    val date: String,
    val time: String,
    val price: Double,
    var status: AppointmentStatus = AppointmentStatus.PENDING,
    val branchId: String = "default_branch",
    val providerId: String

)



package com.example.barberiacitas.data

import androidx.compose.runtime.mutableStateListOf
import com.example.barberiacitas.model.Appointment


object AppointmentRepository {

    // Lista observable por Compose
    private val _appointments = mutableStateListOf<Appointment>()

    // Exposición de solo lectura
    val appointments: List<Appointment>
        get() = _appointments

    fun addAppointment(appointment: Appointment) {
        _appointments.add(appointment)
    }

    fun removeAppointment(appointment: Appointment) {
        _appointments.remove(appointment)
    }

    fun clearAll() {
        _appointments.clear()
    }
}

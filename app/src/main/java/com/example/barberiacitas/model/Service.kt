package com.example.barberiacitas.model

data class Service(
    val id: Int,
    var name: String,
    var description: String,
    var price: Double,
    var isActive: Boolean = true
)
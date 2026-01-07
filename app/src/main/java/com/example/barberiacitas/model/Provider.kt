package com.example.barberiacitas.model

data class Provider(
    val id: String,
    val name: String,
    var branchIds: List<String> = listOf() // por defecto vacío
)


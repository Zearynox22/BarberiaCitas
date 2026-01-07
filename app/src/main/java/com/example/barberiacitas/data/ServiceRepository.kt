package com.example.barberiacitas.data

import androidx.compose.runtime.mutableStateListOf
import com.example.barberiacitas.model.Service

object ServiceRepository {

    private var nextId = 1

    val services = mutableStateListOf<Service>()

    fun addService(
        name: String,
        description: String,
        price: Double
    ) {
        services.add(
            Service(
                id = nextId++,
                name = name,
                description = description,
                price = price,
                isActive = true
            )
        )
    }

    fun updateService(
        id: Int,
        name: String,
        description: String,
        price: Double
    ) {
        val index = services.indexOfFirst { it.id == id }
        if (index != -1) {
            services[index] = services[index].copy(
                name = name,
                description = description,
                price = price
            )
        }
    }


    fun deactivateService(serviceId: Int) {
        services.find { it.id == serviceId }?.isActive = false
    }

    fun activateService(serviceId: Int) {
        services.find { it.id == serviceId }?.isActive = true
    }

    fun deleteService(id: Int) {
        services.removeAll { it.id == id }
    }


    fun getActiveServices(): List<Service> {
        return services.filter { it.isActive }
    }
}

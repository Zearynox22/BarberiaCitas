package com.example.barberiacitas.data

import androidx.compose.runtime.mutableStateListOf
import com.example.barberiacitas.model.Provider

object ProviderRepository {

    val providers = mutableStateListOf<Provider>()

    fun addProvider(provider: Provider) {
        providers.add(provider)
    }

    fun updateProvider(updated: Provider) {
        val index = providers.indexOfFirst { it.id == updated.id }
        if (index != -1) {
            providers[index] = updated
        }
    }

    fun deleteProvider(providerId: String) {
        providers.removeAll { it.id == providerId }
    }

    fun getProvidersForBranch(branchId: String): List<Provider> {
        return providers.filter { it.branchIds.contains(branchId) }
    }

    init {
        // Prestadores de ejemplo
        providers.addAll(
            listOf(
                Provider(id = "juan", name = "Juan", branchIds = listOf("default_branch")),
                Provider(id = "pedro", name = "Pedro", branchIds = listOf("default_branch", "north_branch")),
                Provider(id = "maria", name = "María", branchIds = listOf("north_branch"))
            )
        )
    }
    fun assignProviderToBranch(providerId: String, branchId: String) {
        val provider = providers.find { it.id == providerId } ?: return
        if (!provider.branchIds.contains(branchId)) {
            provider.branchIds = provider.branchIds + branchId
        }
    }

    fun removeProviderFromBranch(providerId: String, branchId: String) {
        val provider = providers.find { it.id == providerId } ?: return
        provider.branchIds = provider.branchIds.filter { it != branchId }
    }

    fun getProvidersByBranch(branchId: String): List<Provider> {
        return providers.filter { provider ->
            branchId in provider.branchIds
        }
    }

}



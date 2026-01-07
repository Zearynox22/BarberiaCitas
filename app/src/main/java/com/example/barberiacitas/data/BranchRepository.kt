package com.example.barberiacitas.data

import androidx.compose.runtime.mutableStateListOf
import com.example.barberiacitas.model.Branch

object BranchRepository {

    val branches = mutableStateListOf(
        Branch(
            id = "default_branch",
            name = "Sucursal Centro",
            address = "Av. Principal #123"
        ),
        Branch(
            id = "north_branch",
            name = "Sucursal Norte",
            address = "Blvd. Norte #456"
        )
    )

    fun addBranch(branch: Branch) {
        branches.add(branch)
    }

    fun updateBranch(updated: Branch) {
        val index = branches.indexOfFirst { it.id == updated.id }
        if (index != -1) {
            branches[index] = updated
        }
    }

    fun deleteBranch(branchId: String) {
        branches.removeAll { it.id == branchId }
    }
}


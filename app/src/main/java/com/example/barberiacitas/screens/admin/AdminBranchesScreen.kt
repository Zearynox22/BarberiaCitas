package com.example.barberiacitas.screens.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.barberiacitas.data.BranchRepository
import com.example.barberiacitas.model.Branch
import androidx.compose.material3.FilterChip
import com.example.barberiacitas.data.ProviderRepository


@Composable
fun AdminBranchesScreen() {

    val branches = BranchRepository.branches
    var selectedBranch by remember { mutableStateOf<Branch?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Gestión de sucursales",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f)
        ) {
            items(branches) { branch ->
                BranchItem(
                    branch = branch,
                    onEdit = { selectedBranch = branch },
                    onDelete = {
                        BranchRepository.deleteBranch(branch.id)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { selectedBranch = Branch("", "", "") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar sucursal")
        }
    }

    selectedBranch?.let {
        BranchDialog(
            branch = it,
            onDismiss = { selectedBranch = null }
        )
    }
}


@Composable
fun BranchItem(
    branch: Branch,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {

            Column {
                Text(branch.name, style = MaterialTheme.typography.titleMedium)
                Text(
                    branch.address,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            Row {
                IconButton(onClick = onEdit) {
                    Icon(Icons.Default.Edit, contentDescription = null)
                }
                IconButton(onClick = onDelete) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

@Composable
fun BranchDialog(
    branch: Branch,
    onDismiss: () -> Unit
) {
    var name by remember { mutableStateOf(branch.name) }
    var address by remember { mutableStateOf(branch.address) }
    val isFormValid = name.isNotBlank() && address.isNotBlank()


    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (branch.id.isBlank()) "Nueva sucursal" else "Editar sucursal")
        },
        text = {
            Column {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Nombre") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = address,
                    onValueChange = { address = it },
                    label = { Text("Dirección") },
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text("Prestadores asignados", style = MaterialTheme.typography.labelMedium)

                if (branch.id.isNotBlank()) {
                    ProviderRepository.providers.forEach { provider ->
                        val isAssigned = branch.id in provider.branchIds
                        var assigned by remember { mutableStateOf(isAssigned) }

                        FilterChip(
                            selected = assigned,
                            onClick = {
                                assigned = !assigned
                                if (assigned) {
                                    ProviderRepository.assignProviderToBranch(provider.id, branch.id)
                                } else {
                                    ProviderRepository.removeProviderFromBranch(provider.id, branch.id)
                                }
                            },
                            label = { Text(provider.name) },
                            modifier = Modifier.padding(vertical = 4.dp),
                            colors = FilterChipDefaults.filterChipColors()

                        )
                    }

                }else {
                        Text(
                            text = "Guarda la sucursal para asignar prestadores",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    val finalBranch = if (branch.id.isBlank()) {
                        Branch(
                            id = System.currentTimeMillis().toString(),
                            name = name,
                            address = address
                        )
                    } else {
                        branch.copy(name = name, address = address)
                    }

                    if (branch.id.isBlank()) {
                        BranchRepository.addBranch(finalBranch)
                    } else {
                        BranchRepository.updateBranch(finalBranch)
                    }

                    onDismiss()
                },
                enabled = isFormValid
            ) {
                Text("Guardar")
            }
        }
        ,
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}




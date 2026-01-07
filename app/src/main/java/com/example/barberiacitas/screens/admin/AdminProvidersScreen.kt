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
import com.example.barberiacitas.data.ProviderRepository
import com.example.barberiacitas.model.Provider

@Composable
fun AdminProvidersScreen(
    onBack: () -> Unit
) {
    val providers = ProviderRepository.providers
    var selectedProvider by remember { mutableStateOf<Provider?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Gestión de prestadores",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(providers) { provider ->
                ProviderItem(
                    provider = provider,
                    onEdit = { selectedProvider = provider },
                    onDelete = {
                        ProviderRepository.deleteProvider(provider.id)
                    }
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                selectedProvider = Provider(
                    id = "",
                    name = "",
                    branchIds = emptyList()
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar prestador")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver")
        }
    }

    selectedProvider?.let {
        ProviderDialog(
            provider = it,
            onDismiss = { selectedProvider = null }
        )
    }

}
@Composable
fun ProviderItem(
    provider: Provider,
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

            Text(
                text = provider.name,
                style = MaterialTheme.typography.titleMedium
            )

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
fun ProviderDialog(
    provider: Provider,
    onDismiss: () -> Unit
) {
    var name by remember { mutableStateOf(provider.name) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                if (provider.id.isBlank()) "Nuevo prestador"
                else "Editar prestador"
            )
        },
        text = {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth()
            )
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (name.isBlank()) return@TextButton

                    val finalProvider = if (provider.id.isBlank()) {
                        Provider(
                            id = System.currentTimeMillis().toString(),
                            name = name,
                            branchIds = emptyList()
                        )
                    } else {
                        provider.copy(name = name)
                    }

                    if (provider.id.isBlank()) {
                        ProviderRepository.addProvider(finalProvider)
                    } else {
                        ProviderRepository.updateProvider(finalProvider)
                    }

                    onDismiss()
                }
            ) {
                Text("Guardar")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar")
            }
        }
    )
}




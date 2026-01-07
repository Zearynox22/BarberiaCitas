package com.example.barberiacitas.screens.admin

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.barberiacitas.data.ServiceRepository
import com.example.barberiacitas.data.ServiceRepository.services
import com.example.barberiacitas.model.Service

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManageServicesScreen(
    onBack: () -> Unit
) {
    val services = ServiceRepository.services

    var name by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var price by remember { mutableStateOf("") }
    var serviceBeingEdited by remember { mutableStateOf<Service?>(null) }
    var showDeleteDialog by remember { mutableStateOf<Service?>(null) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Gestión de Servicios",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        // -------- FORMULARIO --------
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Nombre del servicio") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = description,
            onValueChange = { description = it },
            label = { Text("Descripción") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = price,
            onValueChange = { price = it },
            label = { Text("Precio") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(12.dp))

        Button(
            onClick = {
                val priceValue = price.toDoubleOrNull()
                if (name.isNotBlank() && priceValue != null) {

                    if (serviceBeingEdited == null) {
                        ServiceRepository.addService(
                            name = name,
                            description = description,
                            price = priceValue
                        )
                    } else {
                        ServiceRepository.updateService(
                            id = serviceBeingEdited!!.id,
                            name = name,
                            description = description,
                            price = priceValue
                        )
                        serviceBeingEdited = null
                    }

                    name = ""
                    description = ""
                    price = ""
                }
            }
            ,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (serviceBeingEdited == null) "Agregar servicio"
                else "Guardar cambios"
            )

        }

        Spacer(modifier = Modifier.height(24.dp))

        // -------- LISTA --------
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(services) { service ->
                ServiceItem(
                    service = service,
                    onEdit = {
                        serviceBeingEdited = it
                        name = it.name
                        description = it.description
                        price = it.price.toString()
                    },
                    onDelete = {
                        showDeleteDialog = it
                    }
                )
            }

        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Volver")
        }
    }
    if (showDeleteDialog != null) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = null },
            confirmButton = {
                TextButton(onClick = {
                    ServiceRepository.deleteService(showDeleteDialog!!.id)
                    showDeleteDialog = null
                }) {
                    Text("Eliminar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = null }) {
                    Text("Cancelar")
                }
            },
            title = { Text("Eliminar servicio") },
            text = { Text("¿Seguro que deseas eliminar este servicio?") }
        )
    }

}
@Composable
private fun ServiceItem(
    service: Service,
    onEdit: (Service) -> Unit,
    onDelete: (Service) -> Unit
){
    Card {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = service.name,
                style = MaterialTheme.typography.titleMedium
            )

            Text(
                text = service.description,
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "Precio: $${service.price}",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(8.dp))

            AssistChip(
                onClick = {
                    if (service.isActive) {
                        ServiceRepository.deactivateService(service.id)
                    } else {
                        ServiceRepository.activateService(service.id)
                    }
                },
                label = {
                    Text(if (service.isActive) "Activo" else "Inactivo")
                }
            )
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                TextButton(onClick = { onEdit(service) }) {
                    Text("Editar")
                }

                TextButton(
                    onClick = { onDelete(service) },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Eliminar")
                }
            }

        }
    }
}




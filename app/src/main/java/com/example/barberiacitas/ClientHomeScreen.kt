package com.example.barberiacitas.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.barberiacitas.data.AppointmentRepository
import java.util.Calendar
import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import com.example.barberiacitas.model.Appointment
import com.example.barberiacitas.model.AppointmentStatus
import com.example.barberiacitas.data.ServiceRepository
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import com.example.barberiacitas.data.BranchRepository
import com.example.barberiacitas.data.ProviderRepository
import com.example.barberiacitas.data.ProviderRepository.providers


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ClientHomeScreen(
    onLogout: () -> Unit
) {
    BackHandler { }

    var newAppointment by remember { mutableStateOf("") }
    var selectedDate by remember { mutableStateOf("") }
    var selectedTime by remember { mutableStateOf("") }
    val availableTimes = listOf(
        "10:00", "11:00", "12:00",
        "13:00", "14:00", "15:00",
        "16:00", "17:00"
    )

    val appointments = AppointmentRepository.appointments

    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    val services = ServiceRepository.getActiveServices()
    var expanded by remember { mutableStateOf(false) }
    var selectedService by remember { mutableStateOf("") }
    var selectedPrice by remember { mutableStateOf(0.0) }
    val branches = BranchRepository.branches
    var branchExpanded by remember { mutableStateOf(false) }
    var selectedBranchId by remember { mutableStateOf<String?>(null) }
    var selectedBranchName by remember { mutableStateOf("") }
    var providerExpanded by remember { mutableStateOf(false) }
    var selectedProviderId by remember { mutableStateOf<String?>(null) }
    var selectedProviderName by remember { mutableStateOf("") }









    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        // 🔹 TÍTULO
        Text(
            text = "Mis citas",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "Agenda y administra tus citas",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        // 🔹 CARD PARA AGENDAR
        Card(
            modifier = Modifier.fillMaxWidth(),
            elevation = CardDefaults.cardElevation(4.dp)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {

                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded }
                ) {
                    OutlinedTextField(
                        value = selectedService,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Servicio") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                        },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )

                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        services.forEach { serviceItem ->
                            DropdownMenuItem(
                                text = { Text(serviceItem.name) },
                                onClick = {
                                    selectedService = serviceItem.name
                                    selectedPrice = serviceItem.price
                                    expanded = false
                                }

                            )
                            Spacer(modifier = Modifier.height(8.dp))



                        }
                    }
                }

                ExposedDropdownMenuBox(
                    expanded = branchExpanded,
                    onExpandedChange = { branchExpanded = !branchExpanded }
                ) {
                    OutlinedTextField(
                        value = selectedBranchName,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Sucursal") },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = branchExpanded)
                        },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                    )

                    ExposedDropdownMenu(
                        expanded = branchExpanded,
                        onDismissRequest = { branchExpanded = false }
                    ) {
                        branches.forEach { branch ->
                            DropdownMenuItem(
                                text = { Text(branch.name) },
                                onClick = {
                                    selectedBranchId = branch.id
                                    selectedBranchName = branch.name
                                    branchExpanded = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                if (selectedBranchId != null) {

                    val providersForBranch =
                        ProviderRepository.getProvidersByBranch(selectedBranchId!!)

                    Spacer(modifier = Modifier.height(8.dp))

                    ExposedDropdownMenuBox(
                        expanded = providerExpanded,
                        onExpandedChange = { providerExpanded = !providerExpanded }
                    ) {
                        OutlinedTextField(
                            value = selectedProviderName,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Prestador") },
                            trailingIcon = {
                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = providerExpanded)
                            },
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth()
                        )

                        ExposedDropdownMenu(
                            expanded = providerExpanded,
                            onDismissRequest = { providerExpanded = false }
                        ) {
                            providersForBranch.forEach { provider ->
                                DropdownMenuItem(
                                    text = { Text(provider.name) },
                                    onClick = {
                                        selectedProviderId = provider.id
                                        selectedProviderName = provider.name
                                        providerExpanded = false
                                    }
                                )
                            }
                        }

                    }

                }

                Spacer(modifier = Modifier.height(8.dp))

                OutlinedTextField(
                    value = if (selectedPrice > 0) "$$selectedPrice" else "",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Precio") },
                    modifier = Modifier.fillMaxWidth()
                )


                Spacer(modifier = Modifier.height(8.dp))


                OutlinedButton(
                    onClick = {
                        DatePickerDialog(
                            context,
                            { _, year, month, day ->
                                selectedDate = "${day}/${month + 1}/${year}"
                            },
                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)
                        ).show()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (selectedDate.isEmpty())
                            "Seleccionar fecha"
                        else
                            "Fecha: $selectedDate"
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Horas disponibles",
                    style = MaterialTheme.typography.labelLarge
                )

                Spacer(modifier = Modifier.height(8.dp))

                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    availableTimes.forEach { time ->
                        FilterChip(
                            selected = selectedTime == time,
                            onClick = {
                                selectedTime = time
                            },
                            label = {
                                Text(time)
                            }
                        )
                    }
                }

                OutlinedButton(
                    onClick = {
                        TimePickerDialog(
                            context,
                            { _, hour, minute ->
                                val formattedMinute =
                                    minute.toString().padStart(2, '0')
                                selectedTime = "$hour:$formattedMinute"
                            },
                            calendar.get(Calendar.HOUR_OF_DAY),
                            calendar.get(Calendar.MINUTE),
                            true
                        ).show()
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (selectedTime.isEmpty())
                            "Seleccionar hora"
                        else
                            "Hora: $selectedTime"
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = {
                        if (
                            selectedService.isNotBlank() &&
                            selectedDate.isNotEmpty() &&
                            selectedTime.isNotEmpty() &&
                            selectedBranchId != null &&
                            selectedProviderId != null
                        ){

                            val appointment = Appointment(
                                service = selectedService,
                                date = selectedDate,
                                time = selectedTime,
                                branchId = selectedBranchId!!,
                                providerId = selectedProviderId!!,
                                price = selectedPrice
                            )



                            AppointmentRepository.addAppointment(appointment)

                            selectedService = ""
                            selectedPrice = 0.0
                            selectedDate = ""
                            selectedBranchId = null
                            selectedTime = ""
                            selectedBranchName = ""
                            selectedProviderId = null
                            selectedProviderName = ""

                        }
                    },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Text("Agendar")
                }
            }

        }

        Spacer(modifier = Modifier.height(24.dp))

        // 🔹 LISTA DE CITAS
        Text(
            text = "Citas registradas",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        if (appointments.isEmpty()) {
            Text(
                text = "Aún no tienes citas",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
            ) {
                items(appointments) { appointment ->

                // 🔹 Separación simple del texto
                    val title = appointment.service
                    val dateTime = "${appointment.date} a las ${appointment.time}"

                    val statusColor = when (appointment.status) {
                        AppointmentStatus.PENDING -> MaterialTheme.colorScheme.tertiary
                        AppointmentStatus.CONFIRMED -> MaterialTheme.colorScheme.primary
                        AppointmentStatus.CANCELLED -> MaterialTheme.colorScheme.error
                    }
                    val branch = BranchRepository.branches
                        .find { it.id == appointment.branchId }
                    val provider = ProviderRepository.providers
                        .find { it.id == appointment.providerId }


                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        elevation = CardDefaults.cardElevation(4.dp),
                        shape = MaterialTheme.shapes.medium
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = appointment.service,
                                style = MaterialTheme.typography.titleMedium
                            )

                            AssistChip(
                                onClick = {},
                                label = {
                                    Text(
                                        when (appointment.status) {
                                            AppointmentStatus.PENDING -> "Pendiente"
                                            AppointmentStatus.CONFIRMED -> "Confirmada"
                                            AppointmentStatus.CANCELLED -> "Cancelada"
                                        }

                                    )
                                },
                                colors = AssistChipDefaults.assistChipColors(
                                    containerColor = statusColor.copy(alpha = 0.15f),
                                    labelColor = statusColor
                                )
                            )
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            // 🔹 TÍTULO
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            // 🔹 PRECIO DEL SERVICIO
                            Text(
                                text = "Precio: $${appointment.price}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.primary
                            )

                            if (branch != null) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Sucursal: ${branch.name}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (provider != null) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "Prestador: ${provider.name}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }


                            Spacer(modifier = Modifier.height(6.dp))


                            // 🔹 FECHA Y HORA
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.DateRange,
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp),
                                    tint = MaterialTheme.colorScheme.primary
                                )

                                Spacer(modifier = Modifier.width(6.dp))

                                Text(
                                    text = dateTime,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }

                            Spacer(modifier = Modifier.height(12.dp))

                            // 🔹 ACCIÓN
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                TextButton(
                                    onClick = {
                                        appointment.status = AppointmentStatus.CANCELLED
                                    },
                                    enabled = appointment.status != AppointmentStatus.CANCELLED,
                                    colors = ButtonDefaults.textButtonColors(
                                        contentColor = MaterialTheme.colorScheme.error
                                    )
                                ) {
                                    Text("Cancelar")
                                }

                            }
                        }
                    }
                }

            }

        }


        // 🔹 LOGOUT
        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error
            )
        ) {
            Text("Cerrar sesión")
        }
    }
}



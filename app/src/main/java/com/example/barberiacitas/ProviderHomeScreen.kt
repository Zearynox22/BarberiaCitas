package com.example.barberiacitas.screens.provider

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.barberiacitas.data.AppointmentRepository
import com.example.barberiacitas.model.Appointment
import com.example.barberiacitas.model.AppointmentStatus
import com.example.barberiacitas.data.ServiceRepository


@Composable
fun statusColor(status: AppointmentStatus) = when (status) {
    AppointmentStatus.PENDING -> MaterialTheme.colorScheme.tertiary
    AppointmentStatus.CONFIRMED -> MaterialTheme.colorScheme.primary
    AppointmentStatus.CANCELLED -> MaterialTheme.colorScheme.error
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable

fun ProviderHomeScreen(
    providerId: String,
    onLogout: () -> Unit
)
 {
    BackHandler {
        // Bloquea botón atrás
    }

     val appointments = AppointmentRepository.appointments
     val myAppointments = appointments.filter {
         it.providerId == providerId
     }


     var selectedAppointment by remember { mutableStateOf<Appointment?>(null) }

     Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Citas agendadas",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Consulta las citas registradas por los clientes",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        Spacer(modifier = Modifier.height(24.dp))

        if (selectedAppointment == null) {

            // =========================
            // LISTA DE CITAS
            // =========================

            if (myAppointments.isEmpty())
            {
                Text(
                    text = "No hay citas registradas",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(myAppointments){ appointment ->

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedAppointment = appointment
                                },
                            elevation = CardDefaults.cardElevation(2.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp)
                            ) {

                                // TÍTULO / SERVICIO
                                Text(
                                    text = appointment.service,
                                    style = MaterialTheme.typography.titleMedium
                                )
                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = "Precio: $${appointment.price}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                // FECHA Y HORA
                                Row(
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.DateRange,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "${appointment.date} a las ${appointment.time}",
                                        style = MaterialTheme.typography.bodyMedium
                                    )
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                // ESTADO lista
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
                                        containerColor = statusColor(appointment.status).copy(alpha = 0.15f),
                                        labelColor = statusColor(appointment.status)
                                    )
                                )

                            }
                        }
                    }
                }
            }

        } else {

            // =========================
            // DETALLE DE LA CITA
            // =========================
            val serviceDescription = ServiceRepository.services
                .find { it.name == selectedAppointment!!.service }
                ?.description


            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp)
                ) {

                    Text(
                        text = "Detalle de la cita",
                        style = MaterialTheme.typography.titleLarge
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Servicio",
                        style = MaterialTheme.typography.labelMedium
                    )
                    Text(
                        text = selectedAppointment!!.service,
                        style = MaterialTheme.typography.bodyLarge
                    )

                    if (!serviceDescription.isNullOrBlank()) {

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "Descripción",
                            style = MaterialTheme.typography.labelMedium
                        )

                        Text(
                            text = serviceDescription,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Precio",
                        style = MaterialTheme.typography.labelMedium
                    )
                    Text(
                        text = "$${selectedAppointment!!.price}",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Fecha y hora",
                        style = MaterialTheme.typography.labelMedium
                    )
                    Text(
                        text = "${selectedAppointment!!.date} a las ${selectedAppointment!!.time}",
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Estado",
                        style = MaterialTheme.typography.labelMedium
                    )
                    AssistChip(
                        onClick = {},
                        label = {
                            Text(
                                when (selectedAppointment!!.status) {
                                    AppointmentStatus.PENDING -> "Pendiente"
                                    AppointmentStatus.CONFIRMED -> "Confirmada"
                                    AppointmentStatus.CANCELLED -> "Cancelada"
                                }

                            )
                        },
                        colors = AssistChipDefaults.assistChipColors(
                            containerColor = statusColor(selectedAppointment!!.status).copy(alpha = 0.15f),
                            labelColor = statusColor(selectedAppointment!!.status)
                        )
                    )
                    if (selectedAppointment!!.status == AppointmentStatus.PENDING) {

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                selectedAppointment!!.status = AppointmentStatus.CONFIRMED
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Confirmar cita")
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        OutlinedButton(
                            onClick = {
                                selectedAppointment!!.status = AppointmentStatus.CANCELLED
                            },
                            modifier = Modifier.fillMaxWidth(),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = MaterialTheme.colorScheme.error
                            )
                        ) {
                            Text("Cancelar cita")
                        }
                    }




                    Spacer(modifier = Modifier.height(24.dp))

                    Button(
                        onClick = { selectedAppointment = null },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Volver a la lista")
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(16.dp))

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








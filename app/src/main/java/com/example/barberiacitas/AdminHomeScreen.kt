package com.example.barberiacitas.screens.admin

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.barberiacitas.data.AppointmentRepository
import androidx.compose.runtime.getValue
import androidx.compose.ui.text.style.TextAlign


@Composable
fun AdminHomeScreen(
    onLogout: () -> Unit,
    onManageServices: () -> Unit,
    onManageBranches: () -> Unit,
    onManageProviders: () -> Unit
) {
    BackHandler {
        // Bloquea botón atrás
    }

    val appointments = AppointmentRepository.appointments
    val appointmentCount by remember {
        derivedStateOf { appointments.size }
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "Panel de Administrador",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Gestión del sistema",
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { onManageServices() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Gestionar servicios")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = { onManageBranches() },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Gestionar sucursales")
        }
        Spacer(modifier = Modifier.height(8.dp))


        Button(
             onClick = onManageProviders,
             modifier = Modifier.fillMaxWidth()
         ) {
             Text("Gestionar prestadores")
         }

         Spacer(modifier = Modifier.height(8.dp))

         /*Button(
             onClick = onManagePromotions,
             modifier = Modifier.fillMaxWidth()
         ) {
             Text("Gestionar promociones")
         }

         Spacer(modifier = Modifier.height(8.dp))

         Button(
             onClick = onManagePrices,
             modifier = Modifier.fillMaxWidth()
         ) {
             Text("Gestionar listas de precio")
         }

         Spacer(modifier = Modifier.height(24.dp))*/


        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Text(
                text = "Total de citas: $appointmentCount",
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.titleMedium
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                AppointmentRepository.clearAll()
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.error
            )
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            Text("Eliminar todas las citas")
            Spacer(modifier = Modifier.height(24.dp))
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (appointmentCount == 0) {
            Text("No hay citas registradas")
        } else {
            LazyColumn {
                items(appointments) { appointment ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {

                            Text(
                                text = appointment.service,
                                style = MaterialTheme.typography.titleMedium
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = "${appointment.date} a las ${appointment.time}",
                                style = MaterialTheme.typography.bodyMedium
                            )

                            Spacer(modifier = Modifier.height(4.dp))

                            Text(
                                text = "Estado: ${appointment.status.name}",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                }

            }
        }


        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cerrar sesión")
        }


    }
}


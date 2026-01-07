package com.example.barberiacitas.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.barberiacitas.screens.WelcomeScreen
import com.example.barberiacitas.screens.LoginScreen
import com.example.barberiacitas.screens.admin.AdminHomeScreen
import com.example.barberiacitas.screens.provider.ProviderHomeScreen
import com.example.barberiacitas.screens.ClientHomeScreen
import com.example.barberiacitas.screens.SelectProviderScreen
import com.example.barberiacitas.screens.admin.ManageServicesScreen
import com.example.barberiacitas.screens.admin.AdminBranchesScreen
import com.example.barberiacitas.screens.admin.AdminProvidersScreen



// ---------- RUTAS DE NAVEGACIÓN ----------
const val WELCOME = "welcome"
const val LOGIN = "login"
const val ADMIN_HOME = "admin_home"
const val PROVIDER_HOME = "provider_home"
const val CLIENT_HOME = "client_home"

const val MANAGE_SERVICES = "manage_services"
const val MANAGE_BRANCHES = "manage_branches"

const val MANAGE_PROVIDERS = "manage_providers"

const val PROVIDER_SELECT = "provider_select"





@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    var selectedProviderId by remember { mutableStateOf<String?>(null) }


    NavHost(
        navController = navController,
        startDestination = WELCOME
    ) {

        composable("welcome") {
            WelcomeScreen(
                onLoginClick = {
                    navController.navigate("login") {
                        popUpTo("welcome") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(LOGIN) {
            LoginScreen(
                onLoginSuccess = { role ->
                    val destination = when (role) {
                        "admin" -> ADMIN_HOME
                        "provider" -> PROVIDER_SELECT
                        "client" -> CLIENT_HOME
                        else -> return@LoginScreen
                    }

                    navController.navigate(destination) {
                        popUpTo("login") {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable(ADMIN_HOME) {
            AdminHomeScreen(
                onLogout = {
                    navController.navigate("login") {
                        popUpTo(0)
                    }
                },
                onManageServices = {
                    navController.navigate(MANAGE_SERVICES)
                },
                onManageBranches = {
                    navController.navigate(MANAGE_BRANCHES)
                },
                onManageProviders = {
                    navController.navigate(MANAGE_PROVIDERS)
                }
            )
        }



        composable(PROVIDER_HOME) {

            if (selectedProviderId != null) {
                ProviderHomeScreen(
                    providerId = selectedProviderId!!,
                    onLogout = {
                        selectedProviderId = null
                        navController.navigate(LOGIN) {
                            popUpTo(0)
                        }
                    }
                )
            }
        }


        composable(CLIENT_HOME) {
            ClientHomeScreen(
                onLogout = {
                    navController.navigate("login") {
                        popUpTo(0)
                    }
                }
            )
        }
        composable(MANAGE_SERVICES) {
            ManageServicesScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(MANAGE_BRANCHES) {
            AdminBranchesScreen()
        }
        composable(MANAGE_PROVIDERS) {
            AdminProvidersScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
        composable(PROVIDER_SELECT) {

            SelectProviderScreen(
                onProviderSelected = { providerId ->
                    selectedProviderId = providerId
                    navController.navigate(PROVIDER_HOME)
                },
                onLogout = {
                    navController.navigate(LOGIN) {
                        popUpTo(0)
                    }
                }
            )
        }
    }
}
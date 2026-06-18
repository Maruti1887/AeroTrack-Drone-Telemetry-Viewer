package com.example.dronetelemetryviewer.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.dronetelemetryviewer.ui.connection.ConnectionScreen
import com.example.dronetelemetryviewer.ui.dashboard.DashboardScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "connection"
    ) {

        composable("connection") {

            ConnectionScreen(
                onConnect = {
                    navController.navigate("dashboard")
                }
            )

        }

        composable("dashboard") {

            DashboardScreen()

        }

    }

}
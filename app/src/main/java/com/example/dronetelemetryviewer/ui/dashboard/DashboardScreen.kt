package com.example.dronetelemetryviewer.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.dronetelemetryviewer.ui.components.BatteryCard
import com.example.dronetelemetryviewer.ui.components.Footer
import com.example.dronetelemetryviewer.ui.components.StatusChip
import com.example.dronetelemetryviewer.ui.components.TelemetryCard
import com.example.dronetelemetryviewer.viewmodel.DroneViewModel

@Composable
fun DashboardScreen(
    droneViewModel: DroneViewModel = viewModel()
) {

    val telemetry by droneViewModel.telemetry.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {

        Text(
            text = "🚁 AeroTrack",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = "Real-Time Drone Telemetry Viewer",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(20.dp))

        StatusChip(
            status = telemetry.connectionStatus
        )

        Spacer(modifier = Modifier.height(16.dp))

        TelemetryCard(
            title = "📍 Latitude",
            value = "%.6f".format(telemetry.latitude)
        )

        Spacer(modifier = Modifier.height(12.dp))

        TelemetryCard(
            title = "🧭 Longitude",
            value = "%.6f".format(telemetry.longitude)
        )

        Spacer(modifier = Modifier.height(12.dp))

        TelemetryCard(
            title = "🛫 Altitude",
            value = "%.2f m".format(telemetry.altitude)
        )

        Spacer(modifier = Modifier.height(12.dp))

        BatteryCard(
            battery = telemetry.battery
        )

        Spacer(modifier = Modifier.height(12.dp))

        TelemetryCard(
            title = "🚁 Flight Mode",
            value = telemetry.flightMode
        )

        Spacer(modifier = Modifier.height(12.dp))

        TelemetryCard(
            title = "🛡 Armed Status",
            value = if (telemetry.armed) "ARMED" else "DISARMED"
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            Button(
                onClick = {
                    droneViewModel.armDrone()
                }
            ) {
                Text("ARM")
            }

            Button(
                onClick = {
                    droneViewModel.disarmDrone()
                }
            ) {
                Text("DISARM")
            }

        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {

            OutlinedButton(
                onClick = {
                    droneViewModel.takeOff()
                }
            ) {
                Text("TAKEOFF")
            }

            OutlinedButton(
                onClick = {
                    droneViewModel.returnToLaunch()
                }
            ) {
                Text("RTL")
            }

        }

        Spacer(modifier = Modifier.height(30.dp))

        Footer()
        Spacer(modifier = Modifier.height(24.dp))

    }

}
package com.example.dronetelemetryviewer.ui.connection

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons

import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.dronetelemetryviewer.ui.components.Footer
import com.example.dronetelemetryviewer.ui.components.StatusChip

import androidx.compose.material.icons.filled.Place
@Composable
fun ConnectionScreen(
    onConnect: () -> Unit
) {

    var host by remember {
        mutableStateOf("192.168.1.12")
    }

    var port by remember {
        mutableStateOf("14550")
    }

    var connecting by remember {
        mutableStateOf(false)
    }

    var hostError by remember {
        mutableStateOf<String?>(null)
    }

    var portError by remember {
        mutableStateOf<String?>(null)
    }

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(30.dp))

            Icon(
                imageVector = Icons.Default.Place,
                contentDescription = null,
                modifier = Modifier.size(70.dp),
                tint = MaterialTheme.colorScheme.primary
            )

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "AeroTrack",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Drone Telemetry Viewer",
                style = MaterialTheme.typography.bodyMedium
            )

            Spacer(modifier = Modifier.height(40.dp))

            OutlinedTextField(
                value = host,
                onValueChange = {
                    host = it
                },
                label = {
                    Text("Host Address")
                },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = hostError != null,
                supportingText = {
                    hostError?.let {
                        Text(it)
                    }
                }
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = port,
                onValueChange = {
                    port = it
                },
                label = {
                    Text("Port")
                },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                ),
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                isError = portError != null,
                supportingText = {
                    portError?.let {
                        Text(it)
                    }
                }
            )

            Spacer(modifier = Modifier.height(30.dp))

            StatusChip(
                status = "Disconnected"
            )
            Spacer(modifier = Modifier.height(30.dp))

            Button(
                onClick = {

                    hostError = null
                    portError = null

                    val ipRegex =
                        Regex("^((25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)\\.){3}(25[0-5]|2[0-4]\\d|1\\d\\d|[1-9]?\\d)$")

                    if (!ipRegex.matches(host)) {
                        hostError = "Invalid IP Address"
                        return@Button
                    }

                    val portNumber = port.toIntOrNull()

                    if (portNumber == null || portNumber !in 1..65535) {
                        portError = "Invalid Port"
                        return@Button
                    }

                    connecting = true

                    onConnect()

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp)
            ) {

                if (connecting) {

                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        strokeWidth = 2.dp
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Text("Connecting...")

                } else {

                    Text("CONNECT")

                }

            }

            Spacer(modifier = Modifier.weight(1f))

            Footer()

        }

    }

}
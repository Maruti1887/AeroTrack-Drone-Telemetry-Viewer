package com.example.dronetelemetryviewer.data.simulator

import com.example.dronetelemetryviewer.data.model.Telemetry
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.random.Random

class FakeDroneSimulator {

    fun telemetryStream(): Flow<Telemetry> = flow {

        var latitude = 12.9716
        var longitude = 77.5946
        var altitude = 0.0
        var battery = 100
        var armed = false

        val flightModes = listOf(
            "STABILIZE",
            "GUIDED",
            "AUTO",
            "RTL"
        )

        var counter = 0

        while (true) {

            counter++

            latitude += Random.nextDouble(-0.0003, 0.0003)
            longitude += Random.nextDouble(-0.0003, 0.0003)

            altitude += Random.nextDouble(0.5, 2.5)

            if (battery > 0)
                battery--

            val connected: Boolean
            val status: String

            when {

                counter in 1..15 -> {
                    connected = true
                    status = "Connected"
                }

                counter in 16..20 -> {
                    connected = false
                    status = "Disconnected"
                }

                counter in 21..25 -> {
                    connected = false
                    status = "Reconnecting..."
                }

                else -> {
                    counter = 0
                    connected = true
                    status = "Connected"
                }
            }

            emit(
                Telemetry(
                    latitude = latitude,
                    longitude = longitude,
                    altitude = altitude,
                    battery = battery,
                    flightMode = flightModes.random(),
                    armed = armed,
                    connected = connected,
                    connectionStatus = status,
                    airborne = altitude > 0
                )
            )

            delay(1000)
        }
    }

    fun arm() = true

    fun disarm() = false
}
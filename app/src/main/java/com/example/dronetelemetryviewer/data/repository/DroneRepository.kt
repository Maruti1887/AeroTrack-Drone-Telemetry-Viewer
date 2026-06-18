package com.example.dronetelemetryviewer.data.repository

import com.example.dronetelemetryviewer.data.model.Telemetry
import com.example.dronetelemetryviewer.data.simulator.FakeDroneSimulator
import kotlinx.coroutines.flow.Flow

class DroneRepository {

    private val simulator = FakeDroneSimulator()

    fun getTelemetry(): Flow<Telemetry> {
        return simulator.telemetryStream()
    }

    fun armDrone(): Boolean {
        return simulator.arm()
    }

    fun disarmDrone(): Boolean {
        return simulator.disarm()
    }
}
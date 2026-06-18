package com.example.dronetelemetryviewer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dronetelemetryviewer.data.model.Telemetry
import com.example.dronetelemetryviewer.data.repository.DroneRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class DroneViewModel : ViewModel() {

    private val repository = DroneRepository()

    private val _telemetry = MutableStateFlow(
        Telemetry(
            latitude = 0.0,
            longitude = 0.0,
            altitude = 0.0,
            battery = 100,
            flightMode = "STABILIZE",
            armed = false,
            connected = false,
            connectionStatus = "Disconnected",
            airborne = false
        )
    )

    val telemetry: StateFlow<Telemetry> = _telemetry.asStateFlow()

    init {
        startTelemetry()
    }

    private fun startTelemetry() {
        viewModelScope.launch {
            repository.getTelemetry().collect {
                _telemetry.value = it
            }
        }
    }

    fun armDrone() {
        repository.armDrone()
        _telemetry.value = _telemetry.value.copy(armed = true)
    }

    fun disarmDrone() {
        repository.disarmDrone()
        _telemetry.value = _telemetry.value.copy(armed = false)
    }

    fun takeOff() {

        _telemetry.value = _telemetry.value.copy(
            airborne = true,
            altitude = 30.0,
            flightMode = "TAKEOFF"
        )

    }
    fun returnToLaunch() {

        _telemetry.value = _telemetry.value.copy(
            airborne = false,
            altitude = 0.0,
            flightMode = "RTL",
            armed = false
        )

    }
}
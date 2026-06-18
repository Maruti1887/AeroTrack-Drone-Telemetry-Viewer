package com.example.dronetelemetryviewer.data.model

data class Telemetry(
    val latitude: Double,
    val longitude: Double,
    val altitude: Double,
    val battery: Int,
    val flightMode: String,
    val armed: Boolean,
    val connected: Boolean,
    val connectionStatus: String,
    val airborne: Boolean
)

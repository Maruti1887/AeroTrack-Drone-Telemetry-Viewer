package com.example.dronetelemetryviewer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.dronetelemetryviewer.navigation.AppNavigation
import com.example.dronetelemetryviewer.ui.theme.DroneTelemetryViewerTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            DroneTelemetryViewerTheme {

                AppNavigation()

            }

        }
    }
}
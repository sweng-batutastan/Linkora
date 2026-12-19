package com.linkora.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.linkora.app.network.DeviceDiscovery
import com.linkora.app.ui.devices.DevicesScreen
import com.linkora.app.ui.theme.LinkoraTheme

class MainActivity : ComponentActivity() {

    private lateinit var discovery: DeviceDiscovery

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        discovery = DeviceDiscovery(this)

        setContent {
            LinkoraTheme {
                val devices by discovery.devices.collectAsStateWithLifecycle()
                DevicesScreen(devices)
            }
        }
    }

    override fun onStart() {
        super.onStart()
        discovery.start()
    }

    override fun onStop() {
        discovery.stop()
        super.onStop()
    }
}

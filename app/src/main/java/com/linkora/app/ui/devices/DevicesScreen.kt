package com.linkora.app.ui.devices

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.linkora.app.network.NearbyDevice
import com.linkora.app.ui.components.EmptyCard
import com.linkora.app.ui.components.GroupedList
import com.linkora.app.ui.components.LargeTitle
import com.linkora.app.ui.components.ListRow
import com.linkora.app.ui.components.SectionHeader
import com.linkora.app.ui.theme.LinkoraColors

@Composable
fun DevicesScreen(devices: List<NearbyDevice>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState()),
    ) {
        LargeTitle("Devices")
        SectionHeader("Nearby on this Wi-Fi")
        GroupedList {
            if (devices.isEmpty()) {
                EmptyCard(
                    title = "Looking for devices",
                    message = "Open Linkora on another device on the same Wi-Fi.",
                )
            } else {
                devices.forEachIndexed { index, device ->
                    ListRow(
                        title = device.name,
                        subtitle = "${device.host}:${device.port}",
                        statusColor = LinkoraColors.Green,
                        showDivider = index != devices.lastIndex,
                    )
                }
            }
        }
        Spacer(Modifier.height(32.dp))
    }
}

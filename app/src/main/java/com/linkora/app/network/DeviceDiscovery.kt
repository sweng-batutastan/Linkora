package com.linkora.app.network

import android.content.Context
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.os.Build
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/** A Linkora device found on the local Wi-Fi network. */
data class NearbyDevice(
    val id: String,
    val name: String,
    val host: String,
    val port: Int,
)

/**
 * Announces this device and finds other Linkora devices on the same Wi-Fi network
 * using Android's built-in network service discovery (mDNS).
 */
class DeviceDiscovery(context: Context) {

    private val nsd = context.applicationContext.getSystemService(Context.NSD_SERVICE) as NsdManager

    private val _devices = MutableStateFlow<List<NearbyDevice>>(emptyList())
    val devices: StateFlow<List<NearbyDevice>> = _devices.asStateFlow()

    private var registeredName: String? = null
    private var registrationListener: NsdManager.RegistrationListener? = null
    private var discoveryListener: NsdManager.DiscoveryListener? = null

    // NSD can only resolve one service at a time on many Android versions.
    private val resolveQueue = ArrayDeque<NsdServiceInfo>()
    private var resolving = false

    fun start(port: Int = DEFAULT_PORT) {
        register(port)
        discover()
    }

    fun stop() {
        registrationListener?.let { runCatching { nsd.unregisterService(it) } }
        discoveryListener?.let { runCatching { nsd.stopServiceDiscovery(it) } }
        registrationListener = null
        discoveryListener = null
        resolveQueue.clear()
        resolving = false
        _devices.value = emptyList()
    }

    private fun register(port: Int) {
        val info = NsdServiceInfo().apply {
            serviceName = "Linkora ${Build.MODEL}"
            serviceType = SERVICE_TYPE
            setPort(port)
        }
        val listener = object : NsdManager.RegistrationListener {
            override fun onServiceRegistered(serviceInfo: NsdServiceInfo) {
                // Android may rename the service if the name is taken.
                registeredName = serviceInfo.serviceName
            }

            override fun onRegistrationFailed(serviceInfo: NsdServiceInfo, errorCode: Int) {
                Log.w(TAG, "Registration failed: $errorCode")
            }

            override fun onServiceUnregistered(serviceInfo: NsdServiceInfo) {}
            override fun onUnregistrationFailed(serviceInfo: NsdServiceInfo, errorCode: Int) {}
        }
        registrationListener = listener
        nsd.registerService(info, NsdManager.PROTOCOL_DNS_SD, listener)
    }

    private fun discover() {
        val listener = object : NsdManager.DiscoveryListener {
            override fun onDiscoveryStarted(serviceType: String) {}

            override fun onServiceFound(service: NsdServiceInfo) {
                if (service.serviceName == registeredName) return // that's us
                enqueueResolve(service)
            }

            override fun onServiceLost(service: NsdServiceInfo) {
                _devices.update { list -> list.filterNot { it.id == service.serviceName } }
            }

            override fun onDiscoveryStopped(serviceType: String) {}

            override fun onStartDiscoveryFailed(serviceType: String, errorCode: Int) {
                Log.w(TAG, "Discovery failed: $errorCode")
            }

            override fun onStopDiscoveryFailed(serviceType: String, errorCode: Int) {}
        }
        discoveryListener = listener
        nsd.discoverServices(SERVICE_TYPE, NsdManager.PROTOCOL_DNS_SD, listener)
    }

    @Synchronized
    private fun enqueueResolve(service: NsdServiceInfo) {
        resolveQueue.addLast(service)
        if (!resolving) resolveNext()
    }

    @Synchronized
    private fun resolveNext() {
        val next = resolveQueue.removeFirstOrNull()
        if (next == null) {
            resolving = false
            return
        }
        resolving = true
        @Suppress("DEPRECATION")
        nsd.resolveService(next, object : NsdManager.ResolveListener {
            override fun onResolveFailed(serviceInfo: NsdServiceInfo, errorCode: Int) {
                Log.w(TAG, "Resolve failed: $errorCode")
                resolveNext()
            }

            override fun onServiceResolved(serviceInfo: NsdServiceInfo) {
                @Suppress("DEPRECATION")
                val host = serviceInfo.host?.hostAddress
                if (host != null && serviceInfo.serviceName != registeredName) {
                    val device = NearbyDevice(
                        id = serviceInfo.serviceName,
                        name = serviceInfo.serviceName.removePrefix("Linkora ").trim(),
                        host = host,
                        port = serviceInfo.port,
                    )
                    _devices.update { list -> list.filterNot { it.id == device.id } + device }
                }
                resolveNext()
            }
        })
    }

    companion object {
        const val SERVICE_TYPE = "_linkora._tcp."
        const val DEFAULT_PORT = 48620
        private const val TAG = "DeviceDiscovery"
    }
}

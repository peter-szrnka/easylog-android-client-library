package io.github.easylog.client

import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo

/**
 * @author Peter Szrnka
 */
class EasyLogDiscoveryListener(
    private val nsdManager: NsdManager,
    private val resolveListener: NsdManager.ResolveListener,
    private val logCallback: LogCallback?
): NsdManager.DiscoveryListener {

    override fun onDiscoveryStarted(regType: String) {
        logCallback?.log("Service discovery started")
    }

    override fun onServiceFound(service: NsdServiceInfo) {
        logCallback?.log("Service found")
        nsdManager.resolveService(service, resolveListener)
    }

    override fun onServiceLost(service: NsdServiceInfo) {
        logCallback?.log("Service lost: $service")
    }

    override fun onDiscoveryStopped(serviceType: String) {
        logCallback?.log("Discovery stopped: $serviceType")
    }

    override fun onStartDiscoveryFailed(serviceType: String, errorCode: Int) {
        logCallback?.log("Discovery failed: Error code: $errorCode")
        //nsdManager.stopServiceDiscovery(this)
    }

    override fun onStopDiscoveryFailed(serviceType: String, errorCode: Int) {
        logCallback?.log("Discovery failed: Error code: $errorCode")
    }
}
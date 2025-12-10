package io.github.easylog.client

import android.content.Context
import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.os.Handler
import android.os.Looper

/**
 * @author Peter Szrnka
 */
class NsdService(context: Context, private val config: EasyLogClientConfig) {

    private val logCallback = config.logCallback

    private val nsdManager = context.getSystemService(Context.NSD_SERVICE) as NsdManager

    private val resolveListener = EasyLogResolveListener(config, stopDiscover = { stopDiscover() })
    private val discoveryListener = EasyLogDiscoveryListener(nsdManager, resolveListener, logCallback)

    fun discoverServer() {
        Handler(Looper.getMainLooper()).post {
            nsdManager.discoverServices(config.serviceType, NsdManager.PROTOCOL_DNS_SD, discoveryListener)
            EasyLogState.discoveryStarted = true
        }
    }

    fun stopDiscover() {
        QueuePoller.queryStop()
        if (EasyLogState.discoveryStarted) {
            nsdManager.stopServiceDiscovery(discoveryListener)
        }
        EasyLogState.discoveryStarted = false
    }
}

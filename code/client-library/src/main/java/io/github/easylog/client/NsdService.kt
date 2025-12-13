package io.github.easylog.client

import android.content.Context
import android.net.nsd.NsdManager
import android.os.Handler
import android.os.Looper
import android.util.Log

/**
 * @author Peter Szrnka
 */
class NsdService(context: Context, private val config: EasyLogClientConfig) {

    private val logCallback = config.logCallback

    private val nsdManager = context.getSystemService(Context.NSD_SERVICE) as NsdManager

    private val resolveListener = EasyLogResolveListener(config, stopDiscover = { })
    private val discoveryListener = EasyLogDiscoveryListener(nsdManager, resolveListener, logCallback)

    fun discoverServer() {
        if (EasyLogState.serverFound) {
            return
        }

        Log.d(LOG_TAG, "NSD server discovery started")
        Handler(Looper.getMainLooper()).post {
            nsdManager.discoverServices(config.serviceType, NsdManager.PROTOCOL_DNS_SD, discoveryListener)
            EasyLogState.discoveryStarted = true
        }
    }

    fun stopDiscover() {
        Log.d(LOG_TAG, "NSD server discovery stop requested")
        QueuePoller.queryStop()
        if (EasyLogState.discoveryStarted) {
            try {
                nsdManager.stopServiceDiscovery(discoveryListener)
            } catch (e: Throwable) {
                Log.w(LOG_TAG, "NSD discovery failed: ${e.message}")
            }
        }
        EasyLogState.discoveryStarted = false
    }
}

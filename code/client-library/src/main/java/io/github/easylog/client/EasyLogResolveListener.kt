package io.github.easylog.client

import android.net.nsd.NsdManager
import android.net.nsd.NsdServiceInfo
import android.os.Handler
import android.os.Looper

/**
 * @author Peter Szrnka
 */
class EasyLogResolveListener(
    private val easyLogClientConfig: EasyLogClientConfig,
    private val stopDiscover: () -> Unit
): NsdManager.ResolveListener {

    override fun onResolveFailed(serviceInfo: NsdServiceInfo, errorCode: Int) {
        easyLogClientConfig.logCallback?.log("Resolve failed: $errorCode")
    }

    override fun onServiceResolved(serviceInfo: NsdServiceInfo) {
        easyLogClientConfig.logCallback?.log("Resolve Succeeded. $serviceInfo")
        EasyLogState.serverHost = "${serviceInfo.host.hostAddress}:${serviceInfo.port}"
        EasyLogState.metadata = serviceInfo.attributes.entries.associate { it.key to it.value.toString(Charsets.UTF_8) }

        serviceInfo.attributes.entries.forEach {
            easyLogClientConfig.logCallback?.log("Txt record: ${it.key} = ${it.value.toString(Charsets.UTF_8)}")
        }
        easyLogClientConfig.logCallback?.log("Log server found at ${EasyLogState.serverHost} with txtRecord: ${EasyLogState.metadata}")
        EasyLogState.pollEnabled = true
        QueuePoller.queryStart(easyLogClientConfig)
        EasyLogState.serverFound = true

        Handler(Looper.getMainLooper()).postDelayed({
            stopDiscover()
        }, 500)
    }
}
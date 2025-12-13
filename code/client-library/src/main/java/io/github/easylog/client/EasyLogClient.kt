package io.github.easylog.client

import android.content.Context
import android.net.wifi.WifiManager

/**
 * @author Peter Szrnka
 */
class EasyLogClient(context: Context, private val config: EasyLogClientConfig) {

    private val nsdService: NsdService = NsdService(context, config)
    private val wifi = context.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager
    private val lock = wifi.createMulticastLock("mdnsLock")

    fun start() {
        EasyLogState.enabled = config.enabled
        LogQueue.setQueueCapacity(config.queueCapacity)

        if (config.fixAddress != null) {
            EasyLogState.serverHost = config.fixAddress
            EasyLogState.serverFound = true
        } else {
            if (config.enableLocking) {
                lock.setReferenceCounted(true)
                lock.acquire()
            }
            nsdService.discoverServer()
        }
    }

    fun resume() {
        EasyLogState.pollEnabled = true
    }

    fun pause() {
        EasyLogState.pollEnabled = false
        if (config.fixAddress != null) {
            return
        }

        if (config.enableLocking) {
            lock.release()
        }
        nsdService.stopDiscover()

    }

    fun shutdown() {
        EasyLogState.pollEnabled = false
        if (config.fixAddress != null) {
            return
        }

        if (config.enableLocking) {
            lock.release()
        }
        nsdService.stopDiscover()
    }
}

fun Context.initEasyLog(config: EasyLogClientConfig) {
    EasyLogClient(this, config).start()
}
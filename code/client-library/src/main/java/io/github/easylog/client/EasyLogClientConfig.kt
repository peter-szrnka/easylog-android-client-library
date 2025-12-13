package io.github.easylog.client

/**
 * @author Peter Szrnka
 */
data class EasyLogClientConfig(
    /**
     * Sending logs can be disabled anytime with this flag
     */
    var enabled: Boolean = true,
    val serviceType: String,
    val serviceName: String,
    /**
     * This parameter can be used in case of fix server address
     */
    var fixAddress: String? = null,
    val logCallback: LogCallback? = null,
    /**
     * With this parameter MulticastLock can be enabled or disabled for WiFi
     */
    var enableLocking: Boolean = false,

    var queueCapacity: Int = 1000
)
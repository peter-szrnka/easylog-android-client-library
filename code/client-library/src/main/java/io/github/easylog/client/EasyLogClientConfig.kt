package io.github.easylog.client

/**
 * @author Peter Szrnka
 */
data class EasyLogClientConfig(
    /**
     * Sending logs can be disabled anytime with this flag
     */
    val enabled: Boolean = true,
    val serviceType: String,
    val serviceName: String,
    /**
     * This parameter can be used in case of fix server address
     */
    val fixAddress: String? = null,
    val logCallback: LogCallback? = null,
    /**
     * With this parameter MulticastLock can be enabled or disabled for WiFi
     */
    val enableLocking: Boolean = false
)
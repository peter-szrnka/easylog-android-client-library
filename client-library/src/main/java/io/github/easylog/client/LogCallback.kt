package io.github.easylog.client

/**
 * @author Peter Szrnka
 */
interface LogCallback {

    /**
     * @param message Log message
     */
    fun log(message: String)
}
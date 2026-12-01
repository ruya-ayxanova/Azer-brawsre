package com.azer.browser

class AzerBrowserDownloadRuntimeCallbackCleanup86(
    private val callbacks: AzerBrowserDownloadRuntimeCallbackRegistry86,
    private val registration: AzerBrowserDownloadRuntimeEventRegistration86
) {

    fun remove(id: String): Boolean {
        return callbacks.remove(id) != null
    }

    fun clear() {
        callbacks.clear()
        registration.unregister()
    }
}

package com.azer.browser

class AzerBrowserDownloadRuntimeAdapterMonitor86(
    private val runtime: AzerBrowserDownloadRuntimeFacade81,
    private val callbacks: AzerBrowserDownloadRuntimeCallbackRegistry86,
    private val registration: AzerBrowserDownloadRuntimeEventRegistration86
) {

    fun status(): AzerBrowserDownloadRuntimeAdapterStatus86 {
        return AzerBrowserDownloadRuntimeAdapterStatus86(
            connected = true,
            runningCount = runtime.getRunning().size,
            callbackCount = callbacks.allCount(),
            listenerRegistered = registration.isRegistered()
        )
    }
}

package com.azer.browser

class AzerBrowserDownloadRuntimeCancelHandler92(
    private val runtime: AzerBrowserDownloadRuntimePort92
) {

    fun cancel(id: String): Boolean {
        if (id.isBlank()) return false
        if (!runtime.isRunning(id)) return false

        return runtime.cancel(id)
    }
}

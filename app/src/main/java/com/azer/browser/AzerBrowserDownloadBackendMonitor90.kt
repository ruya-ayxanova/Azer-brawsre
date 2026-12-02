package com.azer.browser

class AzerBrowserDownloadBackendMonitor90(
    private val controller: AzerBrowserDownloadBackendController90,
    private val engine: AzerBrowserDownloadEngineBackend89
) {

    fun activeCount(): Int {
        return controller.activeCount()
    }

    fun isRunning(id: String): Boolean {
        return try {
            engine.isRunning(id)
        } catch (_: Exception) {
            false
        }
    }

    fun task(id: String): AzerBrowserDownloadBackendTask90? {
        return controller.get(id)
    }

    fun tasks(): List<AzerBrowserDownloadBackendTask90> {
        return controller.all()
    }
}

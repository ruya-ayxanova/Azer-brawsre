package com.azer.browser

class AzerBrowserDownloadEngineBindingMonitor89(
    private val adapter: AzerBrowserDownloadFlowEngineAdapter89
) {

    fun isRunning(id: String): Boolean {
        return adapter.isRunning(id)
    }

    fun callbackCount(): Int {
        return adapter.callbackCount()
    }

    fun inspect(
        ids: List<String>
    ): Map<String, Boolean> {
        return ids.associateWith { id ->
            adapter.isRunning(id)
        }
    }
}

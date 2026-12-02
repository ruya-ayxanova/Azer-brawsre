package com.azer.browser

class AzerBrowserDownloadEngineBindingFacade89(
    private val adapter: AzerBrowserDownloadFlowEngineAdapter89
) {

    fun engine(): AzerBrowserDownloadFlowEngine88 {
        return adapter
    }

    fun isRunning(id: String): Boolean {
        return adapter.isRunning(id)
    }

    fun callbackCount(): Int {
        return adapter.callbackCount()
    }
}

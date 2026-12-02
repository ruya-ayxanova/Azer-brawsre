package com.azer.browser

interface AzerBrowserDownloadEngineBackend89 {

    fun start(
        request: AzerBrowserDownloadEngineBindingRequest89,
        callback: AzerBrowserDownloadEngineBindingCallback89
    ): Boolean

    fun cancel(id: String): Boolean

    fun isRunning(id: String): Boolean
}

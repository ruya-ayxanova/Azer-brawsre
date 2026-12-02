package com.azer.browser

interface AzerBrowserDownloadEngineBindingAdapter89 {

    fun start(
        request: AzerBrowserDownloadEngineBindingRequest89,
        callback: AzerBrowserDownloadEngineBindingCallback89
    ): AzerBrowserDownloadEngineBindingResult89

    fun cancel(id: String): Boolean

    fun isRunning(id: String): Boolean
}

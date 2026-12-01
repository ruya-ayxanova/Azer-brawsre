package com.azer.browser

interface AzerBrowserDownloadAdapterEngine85 {

    fun start(
        request: AzerBrowserDownloadAdapterRequest85,
        callback: AzerBrowserDownloadAdapterCallback85
    ): Boolean

    fun cancel(id: String): Boolean

    fun isRunning(id: String): Boolean
}

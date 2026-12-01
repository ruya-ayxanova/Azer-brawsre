package com.azer.browser

interface AzerBrowserDownloadFlowEngine88 {

    fun start(
        request: AzerBrowserDownloadFlowRequest88,
        callback: AzerBrowserDownloadFlowCallback88
    ): Boolean

    fun cancel(id: String): Boolean
}

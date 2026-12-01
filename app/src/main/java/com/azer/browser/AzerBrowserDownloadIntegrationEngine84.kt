package com.azer.browser

interface AzerBrowserDownloadIntegrationEngine84 {

    fun start(
        item: AzerBrowserDownloadIntegrationItem84,
        callback: (AzerBrowserDownloadIntegrationResult84) -> Unit
    ): Boolean

    fun cancel(id: String): Boolean
}

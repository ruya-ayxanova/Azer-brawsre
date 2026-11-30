
package com.azer.browser

interface AzerBrowserDownloadEngine68 {

    fun start(
        request: AzerBrowserDownloadRequest68
    ): AzerBrowserDownloadEngineResult68

    fun cancel(systemDownloadId: Long): Boolean

    fun query(systemDownloadId: Long): AzerBrowserDownloadEngineInfo68?
}

package com.azer.browser

interface AzerBrowserDownloadEngineListener77 {

    fun onStarted(taskId: String)

    fun onProgress(
        progress: AzerBrowserDownloadEngineProgress77
    )

    fun onCompleted(
        result: AzerBrowserDownloadEngineResult77
    )

    fun onFailed(
        result: AzerBrowserDownloadEngineResult77
    )
}

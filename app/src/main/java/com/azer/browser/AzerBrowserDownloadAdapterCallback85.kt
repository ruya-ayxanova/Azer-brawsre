package com.azer.browser

interface AzerBrowserDownloadAdapterCallback85 {

    fun onStarted(id: String)

    fun onProgress(
        progress: AzerBrowserDownloadAdapterProgress85
    )

    fun onCompleted(
        result: AzerBrowserDownloadAdapterResult85
    )

    fun onFailed(
        result: AzerBrowserDownloadAdapterResult85
    )

    fun onCancelled(id: String)
}

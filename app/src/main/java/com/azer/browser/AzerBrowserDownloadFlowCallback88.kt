package com.azer.browser

interface AzerBrowserDownloadFlowCallback88 {

    fun onStarted(id: String)

    fun onProgress(
        id: String,
        downloadedBytes: Long,
        totalBytes: Long
    )

    fun onCompleted(id: String)

    fun onFailed(
        id: String,
        message: String
    )

    fun onCancelled(id: String)
}

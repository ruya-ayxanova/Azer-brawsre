package com.azer.browser

interface AzerBrowserDownloadResumeListener78 {

    fun onStarted(id: String)

    fun onProgress(
        id: String,
        downloaded: Long,
        total: Long,
        percent: Int
    )

    fun onPaused(id: String, downloadedBytes: Long)

    fun onCompleted(id: String, file: String)

    fun onFailed(id: String, message: String)
}

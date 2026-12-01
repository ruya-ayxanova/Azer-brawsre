package com.azer.browser

interface AzerBrowserUnifiedDownloadEngine80 {

    fun start(
        id: String,
        request: AzerBrowserUnifiedDownloadRequest80,
        callback: Callback
    )

    fun pause(id: String)

    fun resume(id: String)

    fun cancel(id: String)

    interface Callback {

        fun onProgress(
            downloadedBytes: Long,
            totalBytes: Long,
            speedBytesPerSecond: Long
        )

        fun onCompleted()

        fun onFailed(message: String)
    }
}

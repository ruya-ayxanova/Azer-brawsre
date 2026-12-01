package com.azer.browser

import java.util.concurrent.atomic.AtomicBoolean

class AzerBrowserDownloadResumeState78(
    val id: String,
    val url: String,
    val fileName: String
) {
    val pauseRequested = AtomicBoolean(false)
    val cancelRequested = AtomicBoolean(false)

    @Volatile
    var status =
        AzerBrowserDownloadResumeStatus78.QUEUED

    @Volatile
    var downloadedBytes = 0L

    @Volatile
    var totalBytes = -1L

    @Volatile
    var etag: String? = null

    @Volatile
    var lastModified: String? = null

    fun pause() {
        pauseRequested.set(true)
    }

    fun resume() {
        pauseRequested.set(false)
    }

    fun cancel() {
        cancelRequested.set(true)
        pauseRequested.set(false)
    }

    fun isPaused() = pauseRequested.get()

    fun isCancelled() = cancelRequested.get()
}

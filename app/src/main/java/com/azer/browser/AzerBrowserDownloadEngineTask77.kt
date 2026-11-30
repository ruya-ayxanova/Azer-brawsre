package com.azer.browser

import java.util.concurrent.atomic.AtomicBoolean

class AzerBrowserDownloadEngineTask77(
    val request: AzerBrowserDownloadEngineRequest77
) {

    val cancelled = AtomicBoolean(false)

    val paused = AtomicBoolean(false)

    val finished = AtomicBoolean(false)

    @Volatile
    var downloadedBytes: Long = 0L

    @Volatile
    var totalBytes: Long = -1L

    @Volatile
    var currentSpeed: Long = 0L

    fun cancel() {
        cancelled.set(true)
    }

    fun pause() {
        paused.set(true)
    }

    fun resume() {
        paused.set(false)
    }

    fun isCancelled(): Boolean = cancelled.get()

    fun isPaused(): Boolean = paused.get()

    fun isFinished(): Boolean = finished.get()
}

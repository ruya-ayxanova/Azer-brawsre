package com.azer.browser

import android.os.Handler
import android.os.Looper
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class AzerBrowserDownloadRecordLoader73(
    private val repository: AzerBrowserDownloadRecordRepository73
) {

    private val executor: ExecutorService =
        Executors.newSingleThreadExecutor()

    private val mainHandler =
        Handler(Looper.getMainLooper())

    @Volatile
    private var closed = false

    fun load(
        callback: (Result<List<AzerBrowserDownloadRecord73>>) -> Unit
    ) {
        if (closed) return

        executor.execute {
            val result = runCatching {
                repository.loadAll()
            }

            if (!closed) {
                mainHandler.post {
                    if (!closed) callback(result)
                }
            }
        }
    }

    fun close() {
        closed = true
        executor.shutdownNow()
    }
}

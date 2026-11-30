package com.azer.browser

import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class AzerBrowserDownloadMonitorWorker74(
    private val query: AzerBrowserDownloadMonitorQuery74
) {

    private val executor: ExecutorService =
        Executors.newSingleThreadExecutor()

    @Volatile
    private var closed = false

    fun execute(
        callback: (Result<List<AzerBrowserDownloadRecord73>>) -> Unit
    ) {
        if (closed) return

        executor.execute {
            if (closed) return@execute

            val result = query.execute()

            if (!closed) {
                callback(result)
            }
        }
    }

    fun close() {
        closed = true
        executor.shutdownNow()
    }
}

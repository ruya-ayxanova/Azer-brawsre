package com.azer.browser

import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class AzerBrowserDownloadEngineDispatcher77(
    threadCount: Int = 3
) {

    private val executor: ExecutorService =
        Executors.newFixedThreadPool(threadCount.coerceAtLeast(1))

    fun execute(block: () -> Unit) {
        executor.execute(block)
    }

    fun shutdown() {
        executor.shutdownNow()
    }
}

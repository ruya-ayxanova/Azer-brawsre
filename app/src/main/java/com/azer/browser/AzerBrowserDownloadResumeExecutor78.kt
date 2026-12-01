package com.azer.browser

import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class AzerBrowserDownloadResumeExecutor78(
    threads: Int = 2
) {

    private val executor: ExecutorService =
        Executors.newFixedThreadPool(threads.coerceAtLeast(1))

    fun execute(block: () -> Unit) {
        executor.execute(block)
    }

    fun shutdown() {
        executor.shutdownNow()
    }
}

package com.azer.browser

import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class AzerBrowserDownloadRuntimeExecutor81(
    maxConcurrent: Int = 3
) {

    private val executor: ExecutorService =
        Executors.newFixedThreadPool(maxConcurrent.coerceAtLeast(1))

    fun execute(task: Runnable) {
        executor.execute(task)
    }

    fun shutdown() {
        executor.shutdown()
    }
}

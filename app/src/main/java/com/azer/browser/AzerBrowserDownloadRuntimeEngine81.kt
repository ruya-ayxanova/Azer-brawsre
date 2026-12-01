package com.azer.browser

class AzerBrowserDownloadRuntimeEngine81(
    private val config: AzerBrowserDownloadRuntimeConfig81,
    private val executor: AzerBrowserDownloadRuntimeExecutor81
) {

    private val worker =
        AzerBrowserDownloadRuntimeWorker81(config)

    fun start(
        task: AzerBrowserDownloadRuntimeTask81,
        listener: AzerBrowserDownloadRuntimeListener81,
        onResult: (AzerBrowserDownloadRuntimeResult81) -> Unit
    ) {
        executor.execute {
            val result = worker.execute(task, listener)
            onResult(result)
        }
    }
}

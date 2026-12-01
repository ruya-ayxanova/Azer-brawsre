package com.azer.browser

class AzerBrowserDownloadRuntimeFacade81(
    private val controller: AzerBrowserDownloadRuntimeController81
) {

    fun execute(
        record: AzerBrowserUnifiedDownloadRecord80,
        request: AzerBrowserUnifiedDownloadRequest80
    ): Boolean {
        return controller.start(record, request)
    }

    fun cancel(id: String): Boolean {
        return controller.cancel(id)
    }

    fun getTask(id: String): AzerBrowserDownloadRuntimeTask81? {
        return controller.getTask(id)
    }

    fun getRunning(): List<AzerBrowserDownloadRuntimeTask81> {
        return controller.runningTasks()
    }
}

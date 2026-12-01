package com.azer.browser

object AzerBrowserDownloadRuntimeCancel81 {

    fun cancel(
        task: AzerBrowserDownloadRuntimeTask81
    ): Boolean {

        if (task.state == AzerBrowserDownloadRuntimeState81.COMPLETED ||
            task.state == AzerBrowserDownloadRuntimeState81.FAILED ||
            task.state == AzerBrowserDownloadRuntimeState81.CANCELLED
        ) {
            return false
        }

        task.cancelled.set(true)

        return true
    }
}


package com.azer.browser

class AzerBrowserDownloadBackendRuntimeCancelHandler91(
    private val runtime: AzerBrowserDownloadRuntimeFacade81
) {

    fun cancel(id: String): Boolean {

        val task = runtime.getTask(id) ?: return false

        if (
            task.state == AzerBrowserDownloadRuntimeState81.COMPLETED ||
            task.state == AzerBrowserDownloadRuntimeState81.FAILED ||
            task.state == AzerBrowserDownloadRuntimeState81.CANCELLED
        ) {
            return false
        }

        return runtime.cancel(id)
    }
}

package com.azer.browser

class AzerBrowserDownloadBackendRuntimeMonitor91(
    private val runtime: AzerBrowserDownloadRuntimeFacade81
) {

    fun snapshot(
        id: String
    ): AzerBrowserDownloadBackendRuntimeSnapshot91? {

        val task = runtime.getTask(id) ?: return null

        val status = when (task.state) {
            AzerBrowserDownloadRuntimeState81.IDLE ->
                AzerBrowserDownloadBackendRuntimeStatus91.STARTING

            AzerBrowserDownloadRuntimeState81.QUEUED ->
                AzerBrowserDownloadBackendRuntimeStatus91.STARTING

            AzerBrowserDownloadRuntimeState81.RUNNING ->
                AzerBrowserDownloadBackendRuntimeStatus91.RUNNING

            AzerBrowserDownloadRuntimeState81.COMPLETED ->
                AzerBrowserDownloadBackendRuntimeStatus91.COMPLETED

            AzerBrowserDownloadRuntimeState81.FAILED ->
                AzerBrowserDownloadBackendRuntimeStatus91.FAILED

            AzerBrowserDownloadRuntimeState81.CANCELLED ->
                AzerBrowserDownloadBackendRuntimeStatus91.CANCELLED
        }

        return AzerBrowserDownloadBackendRuntimeSnapshot91(
            id = task.id,
            status = status,
            downloadedBytes = task.downloadedBytes,
            totalBytes = task.totalBytes,
            error = task.error
        )
    }

    fun activeCount(): Int {
        return runtime.getRunning().size
    }
}

package com.azer.browser

class AzerBrowserDownloadRuntimeIntegration86(
    private val adapter: AzerBrowserDownloadRuntimeAdapterFacade86
) {

    fun startDownload(
        id: String,
        url: String,
        fileName: String,
        callback: AzerBrowserDownloadAdapterCallback85,
        headers: Map<String, String> = emptyMap()
    ): Boolean {
        return adapter.start(
            id = id,
            url = url,
            fileName = fileName,
            callback = callback,
            headers = headers
        )
    }

    fun cancelDownload(id: String): Boolean {
        return adapter.cancel(id)
    }

    fun isDownloadRunning(id: String): Boolean {
        return adapter.isRunning(id)
    }

    fun getStatus(): AzerBrowserDownloadRuntimeAdapterStatus86 {
        return adapter.status()
    }

    fun release() {
        adapter.clearCallbacks()
    }
}

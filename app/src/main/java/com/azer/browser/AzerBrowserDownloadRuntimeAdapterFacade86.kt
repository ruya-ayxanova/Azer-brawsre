package com.azer.browser

class AzerBrowserDownloadRuntimeAdapterFacade86(
    private val controller: AzerBrowserDownloadRuntimeAdapterController86
) {

    fun start(
        id: String,
        url: String,
        fileName: String,
        callback: AzerBrowserDownloadAdapterCallback85,
        headers: Map<String, String> = emptyMap()
    ): Boolean {

        val request =
            AzerBrowserDownloadAdapterRequest85(
                id = id,
                url = url,
                fileName = fileName,
                headers = headers
            )

        return controller.start(request, callback)
    }

    fun cancel(id: String): Boolean {
        return controller.cancel(id)
    }

    fun isRunning(id: String): Boolean {
        return controller.isRunning(id)
    }

    fun status(): AzerBrowserDownloadRuntimeAdapterStatus86 {
        return controller.status()
    }

    fun clearCallbacks() {
        controller.clearCallbacks()
    }
}

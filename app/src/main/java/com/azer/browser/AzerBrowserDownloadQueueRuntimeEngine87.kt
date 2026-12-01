package com.azer.browser

class AzerBrowserDownloadQueueRuntimeEngine87(
    private val runtimeAdapter: AzerBrowserDownloadRuntimeAdapterFacade86
) : AzerBrowserDownloadIntegrationEngine84 {

    override fun start(
        item: AzerBrowserDownloadIntegrationItem84,
        callback: (AzerBrowserDownloadIntegrationResult84) -> Unit
    ): Boolean {

        val runtimeCallback =
            AzerBrowserDownloadQueueRuntimeCallback87(
                item,
                callback
            )

        return runtimeAdapter.start(
            id = item.id,
            url = item.url,
            fileName = item.fileName,
            callback = runtimeCallback
        )
    }

    override fun cancel(id: String): Boolean {
        return runtimeAdapter.cancel(id)
    }
}

package com.azer.browser

class AzerBrowserDownloadQueueRuntimeCancel87(
    private val engine: AzerBrowserDownloadIntegrationEngine84,
    private val queue: AzerBrowserDownloadIntegrationQueue84,
    private val store: AzerBrowserDownloadIntegrationStore84
) {

    fun cancel(id: String): Boolean {
        val item = store.get(id) ?: return false

        return when (item.status) {
            AzerBrowserDownloadIntegrationStatus84.WAITING -> {
                if (!queue.remove(id)) return false
                item.status = AzerBrowserDownloadIntegrationStatus84.CANCELLED
                true
            }

            AzerBrowserDownloadIntegrationStatus84.RUNNING -> {
                engine.cancel(id)
            }

            else -> false
        }
    }
}

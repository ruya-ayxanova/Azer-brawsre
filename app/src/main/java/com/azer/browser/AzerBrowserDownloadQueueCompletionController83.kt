package com.azer.browser

class AzerBrowserDownloadQueueCompletionController83(
    private val coordinator: AzerBrowserDownloadQueueCompletionCoordinator83,
    private val recovery: AzerBrowserDownloadQueueRecovery83
) {

    fun onCompleted(id: String) {
        coordinator.finish(id, true)
    }

    fun onFailed(id: String, message: String) {
        coordinator.finish(id, false, message)
    }

    fun onCancelled(id: String) {
        coordinator.finish(
            id,
            false,
            "İndirme iptal edildi"
        )
    }

    fun recover() {
        recovery.recover()
    }
}

package com.azer.browser

class AzerBrowserDownloadQueueRecovery83(
    private val store: AzerBrowserDownloadQueueCompletionStore83,
    private val guard: AzerBrowserDownloadQueueCompletionGuard83
) {

    fun recover() {
        store.all().forEach { record ->
            if (record.state != AzerBrowserDownloadQueueCompletionState83.ACTIVE) {
                guard.release(record.id)
            }
        }
    }

    fun reset(id: String) {
        guard.release(id)
        store.remove(id)
    }

    fun resetAll() {
        guard.clear()
        store.clear()
    }
}

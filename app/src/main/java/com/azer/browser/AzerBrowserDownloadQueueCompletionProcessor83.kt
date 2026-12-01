package com.azer.browser

class AzerBrowserDownloadQueueCompletionProcessor83(
    private val store: AzerBrowserDownloadQueueCompletionStore83,
    private val guard: AzerBrowserDownloadQueueCompletionGuard83
) {

    fun process(
        result: AzerBrowserDownloadQueueCompletionResult83
    ): AzerBrowserDownloadQueueCompletionRecord83? {

        if (!guard.mark(result.id)) return null

        val record =
            AzerBrowserDownloadQueueCompletionMapper83.map(result)

        store.put(record)

        return record
    }

    fun get(id: String) = store.get(id)

    fun all() = store.all()
}

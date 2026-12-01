package com.azer.browser

import java.util.concurrent.CopyOnWriteArrayList

class AzerBrowserDownloadQueueCompletionNotifier83 {

    private val listeners =
        CopyOnWriteArrayList<
            (AzerBrowserDownloadQueueCompletionRecord83) -> Unit
        >()

    fun subscribe(
        listener: (AzerBrowserDownloadQueueCompletionRecord83) -> Unit
    ) {
        listeners.addIfAbsent(listener)
    }

    fun unsubscribe(
        listener: (AzerBrowserDownloadQueueCompletionRecord83) -> Unit
    ) {
        listeners.remove(listener)
    }

    fun emit(record: AzerBrowserDownloadQueueCompletionRecord83) {
        listeners.forEach {
            try {
                it(record)
            } catch (_: Exception) {
            }
        }
    }

    fun listenerCount(): Int = listeners.size
}

package com.azer.browser

class AzerBrowserDownloadQueueEnqueuer82(
    private val store: AzerBrowserDownloadQueueStore82,
    private val notifier: AzerBrowserDownloadQueueNotifier82
) {

    fun enqueue(item: AzerBrowserDownloadQueueItem82): Boolean {

        if (item.id.isBlank()) return false
        if (store.contains(item.id)) return false

        store.put(item)

        notifier.notify(
            AzerBrowserDownloadQueueEvent82.Enqueued(item.id)
        )

        notifier.notify(
            AzerBrowserDownloadQueueEvent82.QueueChanged(store.size())
        )

        return true
    }

    fun remove(id: String): AzerBrowserDownloadQueueItem82? {
        val removed = store.remove(id)

        if (removed != null) {
            notifier.notify(
                AzerBrowserDownloadQueueEvent82.QueueChanged(store.size())
            )
        }

        return removed
    }
}

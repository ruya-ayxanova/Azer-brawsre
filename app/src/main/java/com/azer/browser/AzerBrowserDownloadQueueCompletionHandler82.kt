package com.azer.browser

class AzerBrowserDownloadQueueCompletionHandler82(
    private val completed: AzerBrowserDownloadQueueCompletedRegistry82,
    private val failed: AzerBrowserDownloadQueueFailedRegistry82,
    private val notifier: AzerBrowserDownloadQueueNotifier82
) {

    fun success(id: String) {
        failed.remove(id)
        completed.add(id)

        notifier.notify(
            AzerBrowserDownloadQueueEvent82.Completed(id)
        )
    }

    fun failure(id: String, message: String) {
        completed.remove(id)
        failed.add(id, message)

        notifier.notify(
            AzerBrowserDownloadQueueEvent82.Failed(id, message)
        )
    }

    fun cancelled(id: String) {
        completed.remove(id)
        failed.remove(id)

        notifier.notify(
            AzerBrowserDownloadQueueEvent82.Cancelled(id)
        )
    }
}

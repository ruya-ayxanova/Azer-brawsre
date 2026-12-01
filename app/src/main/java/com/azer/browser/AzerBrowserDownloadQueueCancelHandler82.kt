package com.azer.browser

class AzerBrowserDownloadQueueCancelHandler82(
    private val waiting: AzerBrowserDownloadQueueStore82,
    private val active: AzerBrowserDownloadQueueActiveRegistry82,
    private val runtime: AzerBrowserDownloadRuntimeFacade81,
    private val notifier: AzerBrowserDownloadQueueNotifier82
) {

    fun cancel(id: String): Boolean {

        val queued = waiting.remove(id)

        if (queued != null) {
            notifier.notify(
                AzerBrowserDownloadQueueEvent82.Cancelled(id)
            )

            notifier.notify(
                AzerBrowserDownloadQueueEvent82.QueueChanged(
                    waiting.size()
                )
            )

            return true
        }

        if (active.contains(id)) {
            return runtime.cancel(id)
        }

        return false
    }
}

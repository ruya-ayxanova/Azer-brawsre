package com.azer.browser

class AzerBrowserDownloadLiveRefreshAction72(
    private val controller:
        AzerBrowserDownloadLiveController72,
    private val refreshOperation:
        (() -> Unit)
) {

    private var running = false

    @Synchronized
    fun refresh() {
        if (running) return

        running = true
        controller.refreshStarted()

        try {
            refreshOperation.invoke()
        } catch (exception: Exception) {
            controller.refreshFinished()
            running = false
        }
    }

    @Synchronized
    fun finish() {
        running = false
        controller.refreshFinished()
    }

    @Synchronized
    fun isRunning(): Boolean {
        return running
    }
}

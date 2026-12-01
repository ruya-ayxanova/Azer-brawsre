package com.azer.browser

class AzerBrowserDownloadQueueFacade82(
    private val controller: AzerBrowserDownloadQueueController82
) {

    fun enqueue(
        request: AzerBrowserUnifiedDownloadRequest80,
        priority: Int = 0
    ): String? {
        return controller.add(request, priority)
    }

    fun cancel(id: String): Boolean {
        return controller.cancel(id)
    }

    fun pause() {
        controller.pauseQueue()
    }

    fun resume() {
        controller.resumeQueue()
    }

    fun getSnapshot(): AzerBrowserDownloadQueueSnapshot82 {
        return controller.snapshot()
    }

    fun isAutoStart(): Boolean {
        return controller.isAutoStartEnabled()
    }
}

package com.azer.browser

class AzerBrowserDownloadQueueCompletionBridge83(
    private val runner: AzerBrowserDownloadQueueRunner82,
    private val guard: AzerBrowserDownloadQueueCompletionGuard83
) {

    fun completed(id: String) {
        if (!guard.mark(id)) return

        runner.onFinished(
            id,
            success = true
        )
    }

    fun failed(id: String, message: String) {
        if (!guard.mark(id)) return

        runner.onFinished(
            id,
            success = false,
            error = message
        )
    }

    fun cancelled(id: String) {
        if (!guard.mark(id)) return

        runner.onFinished(
            id,
            success = false,
            error = "İndirme iptal edildi"
        )
    }
}

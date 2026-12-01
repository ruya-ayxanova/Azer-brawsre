package com.azer.browser

object AzerBrowserDownloadQueueCompletionMapper83 {

    fun map(
        result: AzerBrowserDownloadQueueCompletionResult83
    ): AzerBrowserDownloadQueueCompletionRecord83 {

        val state = when {
            result.cancelled ->
                AzerBrowserDownloadQueueCompletionState83.CANCELLED

            result.success ->
                AzerBrowserDownloadQueueCompletionState83.SUCCESS

            else ->
                AzerBrowserDownloadQueueCompletionState83.FAILED
        }

        return AzerBrowserDownloadQueueCompletionRecord83(
            id = result.id,
            state = state,
            message = result.message
        )
    }
}

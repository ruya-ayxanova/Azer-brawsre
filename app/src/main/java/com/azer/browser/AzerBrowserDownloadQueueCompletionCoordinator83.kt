package com.azer.browser

class AzerBrowserDownloadQueueCompletionCoordinator83(
    private val processor: AzerBrowserDownloadQueueCompletionProcessor83,
    private val slotRelease: AzerBrowserDownloadQueueSlotRelease83,
    private val autoContinue: AzerBrowserDownloadQueueAutoContinue83,
    private val notifier: AzerBrowserDownloadQueueCompletionNotifier83
) {

    fun finish(
        id: String,
        success: Boolean,
        error: String? = null
    ) {

        val result =
            AzerBrowserDownloadQueueCompletionResult83(
                id = id,
                success = success,
                message = error
            )

        val record = processor.process(result) ?: return

        notifier.emit(record)

        slotRelease.release(
            AzerBrowserDownloadQueueCompletionResult83(
                id = id,
                success = success,
                message = error
            )
        )

        autoContinue.onSlotReleased()
    }
}

package com.azer.browser

class AzerBrowserDownloadQueueSlotRelease83(
    private val slots: AzerBrowserDownloadQueueSlotManager83,
    private val completion: AzerBrowserDownloadQueueCompletionProcessor83,
    private val notifier: AzerBrowserDownloadQueueCompletionNotifier83
) {

    fun release(
        result: AzerBrowserDownloadQueueCompletionResult83
    ): Boolean {

        val record = completion.process(result) ?: return false

        slots.release(result.id)

        val released = record.copy(
            state = AzerBrowserDownloadQueueCompletionState83.RELEASED
        )

        notifier.emit(released)

        return true
    }

    fun activeSlots(): Int = slots.activeCount()

    fun availableSlots(): Int = slots.availableCount()
}

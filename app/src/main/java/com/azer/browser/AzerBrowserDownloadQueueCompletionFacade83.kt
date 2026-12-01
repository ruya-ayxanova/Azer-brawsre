package com.azer.browser

class AzerBrowserDownloadQueueCompletionFacade83(
    private val controller: AzerBrowserDownloadQueueCompletionController83,
    private val slots: AzerBrowserDownloadQueueSlotManager83,
    private val autoContinue: AzerBrowserDownloadQueueAutoContinue83
) {

    fun completed(id: String) {
        controller.onCompleted(id)
    }

    fun failed(id: String, message: String) {
        controller.onFailed(id, message)
    }

    fun cancelled(id: String) {
        controller.onCancelled(id)
    }

    fun recover() {
        controller.recover()
    }

    fun activeSlots(): Int {
        return slots.activeCount()
    }

    fun availableSlots(): Int {
        return slots.availableCount()
    }

    fun autoContinueEnabled(): Boolean {
        return autoContinue.isEnabled()
    }
}

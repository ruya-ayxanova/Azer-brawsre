package com.azer.browser

class AzerBrowserDownloadQueueAutoContinue83(
    private val runner: AzerBrowserDownloadQueueRunner82
) {

    @Volatile
    private var enabled = true

    fun onSlotReleased() {
        if (enabled) {
            runner.resumeScheduling()
        }
    }

    fun enable() {
        enabled = true
    }

    fun disable() {
        enabled = false
        runner.stopScheduling()
    }

    fun isEnabled(): Boolean = enabled
}

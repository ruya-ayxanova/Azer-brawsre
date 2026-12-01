package com.azer.browser

class AzerBrowserUnifiedDownloadDispatcher80(
    private val config: AzerBrowserUnifiedDownloadConfig80
) {
    private var runningCount = 0

    @Synchronized
    fun canStart(): Boolean {
        return runningCount < config.maxConcurrentDownloads
    }

    @Synchronized
    fun startSlot(): Boolean {
        if (!canStart()) return false
        runningCount++
        return true
    }

    @Synchronized
    fun releaseSlot() {
        runningCount = (runningCount - 1).coerceAtLeast(0)
    }

    @Synchronized
    fun currentRunning(): Int = runningCount

    fun maximum(): Int = config.maxConcurrentDownloads
}

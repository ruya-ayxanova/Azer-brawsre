package com.azer.browser

class AzerBrowserDownloadEngineSpeed77 {

    private var lastBytes = 0L
    private var lastTime = System.nanoTime()

    @Synchronized
    fun calculate(currentBytes: Long): Long {

        val now = System.nanoTime()
        val elapsed = now - lastTime

        if (elapsed <= 0L) return 0L

        val difference = currentBytes - lastBytes

        val speed = if (difference >= 0L) {
            (difference * 1_000_000_000L) / elapsed
        } else {
            0L
        }

        lastBytes = currentBytes
        lastTime = now

        return speed
    }

    fun reset() {
        lastBytes = 0L
        lastTime = System.nanoTime()
    }
}

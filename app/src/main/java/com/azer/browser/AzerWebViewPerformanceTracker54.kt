package com.azer.browser

class AzerWebViewPerformanceTracker54 {

    private var startTime = 0L
    private var finishTime = 0L
    private var lastProgress = 0

    fun start() {
        startTime = System.currentTimeMillis()
        finishTime = 0L
        lastProgress = 0
    }

    fun updateProgress(value: Int) {
        lastProgress = value.coerceIn(0, 100)
    }

    fun finish() {
        finishTime = System.currentTimeMillis()
        lastProgress = 100
    }

    fun elapsedTime(): Long {
        if (startTime == 0L) return 0L

        val end = if (finishTime == 0L) {
            System.currentTimeMillis()
        } else finishTime

        return end - startTime
    }

    fun progress(): Int = lastProgress

    fun reset() {
        startTime = 0L
        finishTime = 0L
        lastProgress = 0
    }
}

package com.azer.browser

class AzerWebViewLoadingEvents53 {

    private var startedAt = 0L
    private var finishedAt = 0L

    fun start() {
        startedAt = System.currentTimeMillis()
        finishedAt = 0L
    }

    fun finish() {
        finishedAt = System.currentTimeMillis()
    }

    fun isFinished(): Boolean {
        return finishedAt > 0
    }

    fun duration(): Long {
        if (startedAt == 0L) return 0L

        val end = if (finishedAt == 0L) {
            System.currentTimeMillis()
        } else finishedAt

        return end - startedAt
    }

    fun reset() {
        startedAt = 0L
        finishedAt = 0L
    }
}

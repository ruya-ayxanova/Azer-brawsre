package com.azer.browser

class AzerBrowserDownloadRuntimeEventMapper86 {

    fun progressPercent(downloaded: Long, total: Long): Int {
        if (total <= 0L) return 0

        return ((downloaded.coerceAtLeast(0L) * 100L) / total)
            .toInt()
            .coerceIn(0, 100)
    }

    fun isCancelled(status: String): Boolean {
        return status.equals("CANCELLED", true)
    }

    fun isFailed(status: String): Boolean {
        return status.equals("FAILED", true)
    }
}

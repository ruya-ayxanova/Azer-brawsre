
package com.azer.browser

object AzerBrowserDownloadProgressCalculator67 {

    fun calculate(
        id: String,
        downloaded: Long,
        total: Long,
        speed: Long
    ): AzerBrowserDownloadProgress67 {

        val percentage = if (total > 0) {
            ((downloaded * 100) / total)
                .coerceIn(0L, 100L).toInt()
        } else {
            0
        }

        val remaining = if (total > downloaded && speed > 0) {
            (total - downloaded) / speed
        } else {
            null
        }

        return AzerBrowserDownloadProgress67(
            downloadId = id,
            downloadedBytes = downloaded,
            totalBytes = total,
            percentage = percentage,
            bytesPerSecond = speed,
            remainingSeconds = remaining
        )
    }
}

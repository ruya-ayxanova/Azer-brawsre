package com.azer.browser

data class AzerBrowserUnifiedDownloadProgress80(
    val id: String,
    val downloadedBytes: Long,
    val totalBytes: Long,
    val percent: Int,
    val speedBytesPerSecond: Long = 0
) {
    companion object {
        fun calculate(
            id: String,
            downloaded: Long,
            total: Long,
            speed: Long = 0
        ): AzerBrowserUnifiedDownloadProgress80 {

            val percent = if (total > 0) {
                ((downloaded * 100) / total)
                    .coerceIn(0, 100).toInt()
            } else {
                -1
            }

            return AzerBrowserUnifiedDownloadProgress80(
                id = id,
                downloadedBytes = downloaded.coerceAtLeast(0),
                totalBytes = total,
                percent = percent,
                speedBytesPerSecond = speed.coerceAtLeast(0)
            )
        }
    }
}

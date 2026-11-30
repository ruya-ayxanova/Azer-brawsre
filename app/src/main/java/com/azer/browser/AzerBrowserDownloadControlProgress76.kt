package com.azer.browser

data class AzerBrowserDownloadControlProgress76(
    val taskId: String,
    val downloadedBytes: Long,
    val totalBytes: Long,
    val percent: Int,
    val status: AzerBrowserDownloadControlStatus76
) {
    companion object {
        fun from(
            task: AzerBrowserDownloadControlTask76
        ): AzerBrowserDownloadControlProgress76 {

            val percent = if (task.totalBytes > 0) {
                ((task.downloadedBytes * 100) / task.totalBytes)
                    .toInt()
                    .coerceIn(0, 100)
            } else {
                0
            }

            return AzerBrowserDownloadControlProgress76(
                taskId = task.id,
                downloadedBytes = task.downloadedBytes,
                totalBytes = task.totalBytes,
                percent = percent,
                status = task.status
            )
        }
    }
}

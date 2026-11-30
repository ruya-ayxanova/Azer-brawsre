package com.azer.browser

data class AzerBrowserDownloadHistoryItem69(
    val id: Long,
    val title: String,
    val fileName: String,
    val uri: String?,
    val mimeType: String,
    val status: Int,
    val totalBytes: Long,
    val downloadedBytes: Long,
    val createdAt: Long,
    val reason: Int
) {
    val isCompleted: Boolean
        get() = status == 8

    val isFailed: Boolean
        get() = status == 16

    val isRunning: Boolean
        get() = status == 2

    val isPaused: Boolean
        get() = status == 4

    val progress: Int
        get() = if (totalBytes > 0)
            ((downloadedBytes * 100) / totalBytes).toInt()
                .coerceIn(0, 100)
        else 0
}

package com.azer.browser

import java.util.Locale

object AzerBrowserDownloadRecordFormatter73 {

    fun formatBytes(bytes: Long): String {
        if (bytes < 0L) return "Bilinmiyor"
        if (bytes < 1024L) return "$bytes B"

        val units = arrayOf("KB", "MB", "GB", "TB")
        var value = bytes.toDouble()
        var index = -1

        do {
            value /= 1024.0
            index++
        } while (value >= 1024.0 && index < units.lastIndex)

        return String.format(
            Locale.getDefault(),
            "%.1f %s",
            value,
            units[index]
        )
    }

    fun formatProgress(progress: Int): String {
        return "${progress.coerceIn(0, 100)}%"
    }

    fun formatSize(
        downloaded: Long,
        total: Long
    ): String {
        return if (total > 0L) {
            "${formatBytes(downloaded)} / ${formatBytes(total)}"
        } else {
            formatBytes(downloaded)
        }
    }
}

package com.azer.browser

import java.util.Locale

object AzerBrowserDownloadUiFormatter96 {

    fun formatBytes(bytes: Long): String {
        if (bytes < 0) return "Unknown"

        val units = arrayOf("B", "KB", "MB", "GB", "TB")
        var value = bytes.toDouble()
        var index = 0

        while (value >= 1024 && index < units.lastIndex) {
            value /= 1024
            index++
        }

        return String.format(
            Locale.US,
            "%.1f %s",
            value,
            units[index]
        )
    }

    fun formatProgress(item: AzerBrowserDownloadUiItem96): String {
        val downloaded = formatBytes(item.downloadedBytes)

        return if (item.totalBytes > 0) {
            "$downloaded / ${formatBytes(item.totalBytes)}"
        } else {
            downloaded
        }
    }
}

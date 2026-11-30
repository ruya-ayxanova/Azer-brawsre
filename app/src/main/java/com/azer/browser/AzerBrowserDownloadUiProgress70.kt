package com.azer.browser

class AzerBrowserDownloadUiProgress70 {

    fun percent(
        downloaded: Long,
        total: Long
    ): Int {
        if (total <= 0) return 0

        return ((downloaded.toDouble() / total) * 100)
            .toInt()
            .coerceIn(0, 100)
    }

    fun isIndeterminate(total: Long): Boolean {
        return total <= 0
    }

    fun text(
        downloaded: Long,
        total: Long
    ): String {
        return if (total > 0) {
            "${percent(downloaded, total)}%"
        } else {
            "İndiriliyor"
        }
    }
}

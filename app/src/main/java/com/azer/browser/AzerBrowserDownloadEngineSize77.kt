package com.azer.browser

object AzerBrowserDownloadEngineSize77 {

    fun format(bytes: Long): String {
        if (bytes < 0) return "Bilinmiyor"

        val kb = 1024.0
        val mb = kb * 1024
        val gb = mb * 1024

        return when {
            bytes >= gb -> "%.2f GB".format(bytes / gb)
            bytes >= mb -> "%.2f MB".format(bytes / mb)
            bytes >= kb -> "%.2f KB".format(bytes / kb)
            else -> "$bytes B"
        }
    }

    fun percent(
        downloaded: Long,
        total: Long
    ): Int {
        if (total <= 0) return 0

        return ((downloaded * 100) / total)
            .toInt()
            .coerceIn(0, 100)
    }
}

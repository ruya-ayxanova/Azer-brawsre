package com.azer.browser

object AzerBrowserDownloadRuntimeProgress81 {

    fun percent(
        downloaded: Long,
        total: Long
    ): Int {

        if (total <= 0) return -1

        return ((downloaded * 100L) / total)
            .coerceIn(0L, 100L)
            .toInt()
    }

    fun readable(bytes: Long): String {

        if (bytes < 0) return "Bilinmiyor"

        val kb = bytes / 1024.0

        if (kb < 1024) {
            return "%.1f KB".format(kb)
        }

        val mb = kb / 1024.0

        if (mb < 1024) {
            return "%.2f MB".format(mb)
        }

        return "%.2f GB".format(mb / 1024.0)
    }
}

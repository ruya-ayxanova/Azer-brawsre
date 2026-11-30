package com.azer.browser

import java.util.Locale

class AzerBrowserDownloadSizeFormatter69 {

    fun format(bytes: Long): String {
        if (bytes < 0) return "Bilinmiyor"
        if (bytes < 1024) return "$bytes B"

        val units = arrayOf("KB", "MB", "GB", "TB")
        var value = bytes.toDouble()
        var index = -1

        do {
            value /= 1024.0
            index++
        } while (value >= 1024 && index < units.lastIndex)

        return String.format(
            Locale.getDefault(),
            "%.2f %s",
            value,
            units[index]
        )
    }

    fun progress(
        downloaded: Long,
        total: Long
    ): String {
        if (total <= 0) {
            return format(downloaded)
        }

        return "${format(downloaded)} / ${format(total)}"
    }
}

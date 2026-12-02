
package com.azer.browser

import java.util.Locale

object AzerBrowserDownloadHistoryByteFormatter98 {

    fun format(bytes: Long): String {
        if (bytes < 0L) return "Bilinmiyor"
        if (bytes < 1024L) return "$bytes B"

        val units = arrayOf("KB", "MB", "GB", "TB")
        var value = bytes.toDouble()
        var index = -1

        while (value >= 1024.0 && index < units.lastIndex) {
            value /= 1024.0
            index++
        }

        return String.format(
            Locale.getDefault(),
            "%.1f %s",
            value,
            units[index]
        )
    }
}

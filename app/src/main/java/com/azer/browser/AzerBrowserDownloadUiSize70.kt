package com.azer.browser

class AzerBrowserDownloadUiSize70 {

    fun format(bytes: Long): String {
        if (bytes < 0) return "Bilinmiyor"
        if (bytes < 1024) return "$bytes B"

        val units = arrayOf("KB", "MB", "GB", "TB")
        var size = bytes.toDouble() / 1024
        var index = 0

        while (size >= 1024 && index < units.lastIndex) {
            size /= 1024
            index++
        }

        return "%.2f %s".format(size, units[index])
    }

    fun display(
        downloaded: Long,
        total: Long
    ): String {
        return if (total > 0) {
            "${format(downloaded)} / ${format(total)}"
        } else {
            format(downloaded)
        }
    }
}

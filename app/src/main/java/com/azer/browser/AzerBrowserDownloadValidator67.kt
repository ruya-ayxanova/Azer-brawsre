
package com.azer.browser

object AzerBrowserDownloadValidator67 {

    fun isValid(item: AzerBrowserDownloadItem67): Boolean {
        if (item.id.isBlank()) return false
        if (item.url.isBlank()) return false
        if (item.fileName.isBlank()) return false
        if (item.downloadedBytes < 0) return false
        if (item.totalBytes < -1) return false

        if (item.totalBytes >= 0 &&
            item.downloadedBytes > item.totalBytes) {
            return false
        }

        return true
    }

    fun isValidProgress(
        progress: AzerBrowserDownloadProgress67
    ): Boolean {
        if (progress.downloadId.isBlank()) return false
        if (progress.downloadedBytes < 0) return false
        if (progress.totalBytes < -1) return false
        if (progress.percentage !in 0..100) return false
        if (progress.bytesPerSecond < 0) return false

        return true
    }
}

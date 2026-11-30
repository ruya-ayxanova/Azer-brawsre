package com.azer.browser

import android.app.DownloadManager

class AzerBrowserDownloadSystemCancel76(
    private val downloadManager: DownloadManager
) {

    fun cancel(downloadId: Long): Boolean {
        return try {
            downloadManager.remove(downloadId) > 0
        } catch (_: Exception) {
            false
        }
    }
}

package com.azer.browser

object AzerBrowserDownloadNotificationId75 {

    fun fromDownloadId(downloadId: Long): Int {
        val value = (downloadId xor (downloadId ushr 32)).toInt()
        return if (value == 0) 75001 else value
    }
}

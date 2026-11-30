
package com.azer.browser

object AzerBrowserDownloadPolicy67 {

    fun canPause(item: AzerBrowserDownloadItem67): Boolean {
        return item.status == AzerBrowserDownloadStatus67.DOWNLOADING
    }

    fun canResume(item: AzerBrowserDownloadItem67): Boolean {
        return item.status == AzerBrowserDownloadStatus67.PAUSED ||
                item.status == AzerBrowserDownloadStatus67.FAILED
    }

    fun canCancel(item: AzerBrowserDownloadItem67): Boolean {
        return item.status == AzerBrowserDownloadStatus67.QUEUED ||
                item.status == AzerBrowserDownloadStatus67.DOWNLOADING ||
                item.status == AzerBrowserDownloadStatus67.PAUSED
    }

    fun canDelete(item: AzerBrowserDownloadItem67): Boolean {
        return item.status == AzerBrowserDownloadStatus67.COMPLETED ||
                item.status == AzerBrowserDownloadStatus67.FAILED ||
                item.status == AzerBrowserDownloadStatus67.CANCELLED ||
                item.status == AzerBrowserDownloadStatus67.PAUSED
    }
}


package com.azer.browser

import android.app.DownloadManager

object AzerBrowserDownloadStatusMapper68 {

    fun map(status: Int): AzerBrowserDownloadStatus67 {
        return when (status) {
            DownloadManager.STATUS_PENDING ->
                AzerBrowserDownloadStatus67.QUEUED

            DownloadManager.STATUS_RUNNING ->
                AzerBrowserDownloadStatus67.DOWNLOADING

            DownloadManager.STATUS_PAUSED ->
                AzerBrowserDownloadStatus67.PAUSED

            DownloadManager.STATUS_SUCCESSFUL ->
                AzerBrowserDownloadStatus67.COMPLETED

            DownloadManager.STATUS_FAILED ->
                AzerBrowserDownloadStatus67.FAILED

            else ->
                AzerBrowserDownloadStatus67.FAILED
        }
    }
}

package com.azer.browser

import android.app.DownloadManager

class AzerBrowserDownloadUiStatusMapper70 {

    fun map(status: Int): AzerBrowserDownloadUiStatus70 {
        return when (status) {
            DownloadManager.STATUS_PENDING ->
                AzerBrowserDownloadUiStatus70.WAITING

            DownloadManager.STATUS_RUNNING ->
                AzerBrowserDownloadUiStatus70.DOWNLOADING

            DownloadManager.STATUS_PAUSED ->
                AzerBrowserDownloadUiStatus70.PAUSED

            DownloadManager.STATUS_SUCCESSFUL ->
                AzerBrowserDownloadUiStatus70.COMPLETED

            DownloadManager.STATUS_FAILED ->
                AzerBrowserDownloadUiStatus70.FAILED

            else ->
                AzerBrowserDownloadUiStatus70.UNKNOWN
        }
    }

    fun text(status: AzerBrowserDownloadUiStatus70): String {
        return when (status) {
            AzerBrowserDownloadUiStatus70.WAITING -> "Bekliyor"
            AzerBrowserDownloadUiStatus70.DOWNLOADING -> "İndiriliyor"
            AzerBrowserDownloadUiStatus70.PAUSED -> "Duraklatıldı"
            AzerBrowserDownloadUiStatus70.COMPLETED -> "Tamamlandı"
            AzerBrowserDownloadUiStatus70.FAILED -> "Başarısız"
            AzerBrowserDownloadUiStatus70.UNKNOWN -> "Bilinmiyor"
        }
    }
}

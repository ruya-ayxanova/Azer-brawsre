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

    fun text(
        status: AzerBrowserDownloadUiStatus70
    ): String {
        return when (status) {
            AzerBrowserDownloadUiStatus.WAITING ->
                "Bekliyor"

            AzerBrowserDownloadUiStatus.DOWNLOADING ->
                "İndiriliyor"

            AzerBrowserDownloadUiStatus.PAUSED ->
                "Duraklatıldı"

            AzerBrowserDownloadUiStatus.COMPLETED ->
                "Tamamlandı"

            AzerBrowserDownloadUiStatus.FAILED ->
                "Başarısız"

            AzerBrowserDownloadUiStatus.UNKNOWN ->
                "Bilinmiyor"
        }
    }
}

package com.azer.browser

import android.app.DownloadManager

class AzerBrowserDownloadStatusText69 {

    fun get(status: Int, reason: Int): String {
        return when (status) {
            DownloadManager.STATUS_PENDING ->
                "Bekliyor"

            DownloadManager.STATUS_RUNNING ->
                "İndiriliyor"

            DownloadManager.STATUS_PAUSED ->
                when (reason) {
                    DownloadManager.PAUSED_WAITING_FOR_NETWORK ->
                        "İnternet bekleniyor"

                    DownloadManager.PAUSED_WAITING_TO_RETRY ->
                        "Yeniden deneniyor"

                    DownloadManager.PAUSED_QUEUED_FOR_WIFI ->
                        "Wi-Fi bekleniyor"

                    else -> "Duraklatıldı"
                }

            DownloadManager.STATUS_SUCCESSFUL ->
                "Tamamlandı"

            DownloadManager.STATUS_FAILED ->
                "Başarısız"

            else -> "Bilinmeyen durum"
        }
    }
}

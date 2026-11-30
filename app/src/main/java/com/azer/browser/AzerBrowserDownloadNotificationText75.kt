package com.azer.browser

object AzerBrowserDownloadNotificationText75 {

    fun title(
        type: AzerBrowserDownloadNotificationType75
    ): String {
        return when (type) {
            AzerBrowserDownloadNotificationType75.COMPLETED ->
                "İndirme tamamlandı"

            AzerBrowserDownloadNotificationType75.FAILED ->
                "İndirme başarısız"
        }
    }

    fun message(
        fileName: String,
        type: AzerBrowserDownloadNotificationType75
    ): String {
        return when (type) {
            AzerBrowserDownloadNotificationType75.COMPLETED ->
                "$fileName başarıyla indirildi."

            AzerBrowserDownloadNotificationType75.FAILED ->
                "$fileName indirilemedi."
        }
    }
}

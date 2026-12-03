
package com.azer.browser

object AzerBrowserDownloadHistoryConnectionDiagnostics100 {

    fun describe(
        state: AzerBrowserDownloadHistoryConnectionState100
    ): String {
        return when {
            state.connected ->
                "Bağlantı hazır. ${state.lastLoadedCount} kayıt bulundu."

            state.error != null ->
                "Bağlantı hatası: ${state.error}"

            else ->
                "Henüz veritabanı bağlantısı kontrol edilmedi."
        }
    }
}

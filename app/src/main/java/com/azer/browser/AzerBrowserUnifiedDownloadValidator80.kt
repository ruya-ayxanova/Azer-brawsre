package com.azer.browser

import java.net.URI

object AzerBrowserUnifiedDownloadValidator80 {

    fun validate(request: AzerBrowserUnifiedDownloadRequest80): String? {

        if (request.url.isBlank()) return "URL boş olamaz"

        if (request.fileName.isBlank()) return "Dosya adı boş olamaz"

        if (request.destinationPath.isBlank()) {
            return "Dosya kayıt yolu boş olamaz"
        }

        return try {
            val uri = URI(request.url)

            if (uri.scheme != "http" && uri.scheme != "https") {
                return "Yalnızca HTTP ve HTTPS desteklenir"
            }

            if (uri.host.isNullOrBlank()) {
                return "Geçersiz internet adresi"
            }

            null
        } catch (e: Exception) {
            "Geçersiz URL"
        }
    }
}

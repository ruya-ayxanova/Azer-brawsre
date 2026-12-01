package com.azer.browser

class AzerBrowserDownloadAdapterValidator85(
    private val config: AzerBrowserDownloadAdapterConfig85
) {

    fun validate(
        request: AzerBrowserDownloadAdapterRequest85
    ): String? {

        if (request.id.isBlank()) {
            return "İndirme kimliği boş"
        }

        if (request.url.isBlank()) {
            return "URL boş"
        }

        val isHttp = request.url.startsWith(
            "http://",
            ignoreCase = true
        )

        val isHttps = request.url.startsWith(
            "https://",
            ignoreCase = true
        )

        if (isHttp && !config.allowHttp) {
            return "HTTP bağlantıları devre dışı"
        }

        if (isHttps && !config.allowHttps) {
            return "HTTPS bağlantıları devre dışı"
        }

        if (!isHttp && !isHttps) {
            return "Desteklenmeyen bağlantı protokolü"
        }

        if (request.fileName.isBlank()) {
            return "Dosya adı boş"
        }

        if (request.fileName.contains("/") ||
            request.fileName.contains("\\")
        ) {
            return "Dosya adı geçersiz"
        }

        return null
    }
}

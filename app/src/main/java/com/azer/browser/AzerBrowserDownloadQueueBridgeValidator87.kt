package com.azer.browser

class AzerBrowserDownloadQueueBridgeValidator87 {

    fun validate(
        id: String,
        url: String,
        fileName: String
    ): String? {

        if (id.isBlank()) return "İndirme kimliği boş"

        if (url.isBlank()) return "URL boş"

        if (!url.startsWith("http://", true) &&
            !url.startsWith("https://", true)
        ) {
            return "HTTP veya HTTPS adresi gerekli"
        }

        if (fileName.isBlank()) return "Dosya adı boş"

        if (fileName.contains("/") || fileName.contains("\\")) {
            return "Dosya adı geçersiz"
        }

        return null
    }
}

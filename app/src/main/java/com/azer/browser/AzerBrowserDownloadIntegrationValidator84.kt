package com.azer.browser

class AzerBrowserDownloadIntegrationValidator84 {

    fun validate(url: String, fileName: String): String? {
        val normalized = url.trim()

        if (normalized.isEmpty()) {
            return "URL boş olamaz"
        }

        if (!normalized.startsWith("http://", true) &&
            !normalized.startsWith("https://", true)
        ) {
            return "Yalnız HTTP ve HTTPS adresleri desteklenir"
        }

        if (fileName.isBlank()) {
            return "Dosya adı boş olamaz"
        }

        if (fileName.contains("/") || fileName.contains("\\") ||
            fileName == "." || fileName == ".."
        ) {
            return "Dosya adı geçersiz"
        }

        return null
    }
}

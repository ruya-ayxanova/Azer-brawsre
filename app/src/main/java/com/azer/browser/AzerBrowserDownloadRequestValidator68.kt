
package com.azer.browser

object AzerBrowserDownloadRequestValidator68 {

    fun validate(
        request: AzerBrowserDownloadRequest68
    ): String? {

        if (!AzerBrowserDownloadUrlValidator68.isValid(request.url)) {
            return "Geçersiz indirme adresi."
        }

        if (request.fileName.isBlank()) {
            return "Dosya adı boş olamaz."
        }

        if (request.fileName.length > 250) {
            return "Dosya adı çok uzun."
        }

        if (request.description.length > 500) {
            return "Açıklama çok uzun."
        }

        return null
    }
}

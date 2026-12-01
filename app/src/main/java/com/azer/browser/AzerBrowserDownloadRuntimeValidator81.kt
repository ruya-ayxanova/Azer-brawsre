package com.azer.browser

object AzerBrowserDownloadRuntimeValidator81 {

    fun validate(
        request: AzerBrowserUnifiedDownloadRequest80
    ): String? {

        val basic =
            AzerBrowserUnifiedDownloadValidator80.validate(request)

        if (basic != null) return basic

        if (request.fileName.contains("/") ||
            request.fileName.contains("\\")
        ) {
            return "Dosya adı geçersiz"
        }

        return null
    }
}

package com.azer.browser

import java.net.URI

object AzerBrowserDownloadEngineUrlValidator77 {

    fun isValid(url: String): Boolean {
        return try {
            val uri = URI(url)
            uri.scheme in listOf("http", "https") &&
                    !uri.host.isNullOrBlank()
        } catch (_: Exception) {
            false
        }
    }

    fun validate(url: String): String? {
        return if (isValid(url)) null else "Geçersiz HTTP/HTTPS adresi."
    }
}

package com.azer.browser

import java.net.URLDecoder
import java.nio.charset.StandardCharsets

object AzerBrowserDownloadEngineFileName77 {

    fun sanitize(name: String): String {
        val cleaned = name
            .replace(Regex("[\\\\/:*?\"<>|]"), "_")
            .replace(Regex("\\s+"), " ")
            .trim()
            .trim('.')

        return cleaned.ifBlank { "download_file" }
    }

    fun fromUrl(url: String): String {
        return try {
            val path = java.net.URI(url).path
            val rawName = path.substringAfterLast('/')

            val decoded = URLDecoder.decode(
                rawName,
                StandardCharsets.UTF_8.name()
            )

            sanitize(decoded).ifBlank { "download_file" }
        } catch (_: Exception) {
            "download_file"
        }
    }
}

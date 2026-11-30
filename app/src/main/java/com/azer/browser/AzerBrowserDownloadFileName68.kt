
package com.azer.browser

object AzerBrowserDownloadFileName68 {

    fun sanitize(name: String): String {
        val cleaned = name
            .trim()
            .replace(Regex("[\\\\/:*?\"<>|]"), "_")
            .replace(Regex("\\s+"), " ")

        return cleaned
            .take(180)
            .ifBlank { "download_file" }
    }
}

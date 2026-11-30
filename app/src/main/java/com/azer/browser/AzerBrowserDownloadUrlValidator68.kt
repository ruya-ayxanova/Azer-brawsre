
package com.azer.browser

import android.net.Uri

object AzerBrowserDownloadUrlValidator68 {

    fun isValid(url: String): Boolean {
        return try {
            val uri = Uri.parse(url.trim())

            uri.scheme in listOf("http", "https") &&
                    !uri.host.isNullOrBlank()
        } catch (_: Exception) {
            false
        }
    }
}

package com.azer.browser

import java.net.URI

object AzerBrowserDownloadRuntimeValidator92 {

    fun isValid(
        request: AzerBrowserDownloadEngineBindingRequest89
    ): Boolean {
        if (request.id.isBlank()) return false
        if (request.destinationPath.isBlank()) return false

        return try {
            val uri = URI(request.url)
            val scheme = uri.scheme?.lowercase()

            (scheme == "http" || scheme == "https") &&
                !uri.host.isNullOrBlank()
        } catch (_: Exception) {
            false
        }
    }
}

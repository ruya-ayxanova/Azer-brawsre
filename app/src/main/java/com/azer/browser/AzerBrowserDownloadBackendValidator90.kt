package com.azer.browser

import java.net.URI

class AzerBrowserDownloadBackendValidator90(
    private val config: AzerBrowserDownloadBackendConfig90
) {

    fun validate(
        request: AzerBrowserDownloadEngineBindingRequest89
    ): Boolean {
        if (request.id.isBlank()) return false
        if (request.destinationPath.isBlank()) return false

        return try {
            when (URI(request.url).scheme?.lowercase()) {
                "http" -> config.allowHttp
                "https" -> config.allowHttps
                else -> false
            }
        } catch (_: Exception) {
            false
        }
    }
}

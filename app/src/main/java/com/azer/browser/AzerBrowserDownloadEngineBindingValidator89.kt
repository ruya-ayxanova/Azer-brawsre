package com.azer.browser

import java.net.URI

class AzerBrowserDownloadEngineBindingValidator89(
    private val config: AzerBrowserDownloadEngineBindingConfig89
) {

    fun validate(
        request: AzerBrowserDownloadFlowRequest88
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

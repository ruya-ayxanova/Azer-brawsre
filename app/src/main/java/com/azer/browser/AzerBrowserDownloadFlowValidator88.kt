package com.azer.browser

import java.net.URI

class AzerBrowserDownloadFlowValidator88 {

    fun validate(
        request: AzerBrowserDownloadFlowRequest88
    ): Boolean {
        if (request.id.isBlank()) return false
        if (request.destinationPath.isBlank()) return false

        return try {
            val uri = URI(request.url)
            uri.scheme == "http" || uri.scheme == "https"
        } catch (_: Exception) {
            false
        }
    }
}

package com.azer.browser

import java.net.URI

class AzerBrowserDownloadRequestValidator93 {

    fun validate(
        request: AzerBrowserDownloadEngineBindingRequest89
    ): AzerBrowserDownloadValidationResult93 {

        if (request.id.isBlank()) {
            return AzerBrowserDownloadValidationResult93(
                false,
                "Download ID is empty"
            )
        }

        if (request.destinationPath.isBlank()) {
            return AzerBrowserDownloadValidationResult93(
                false,
                "Destination path is empty"
            )
        }

        return try {
            val uri = URI(request.url)
            val scheme = uri.scheme?.lowercase()

            if ((scheme == "http" || scheme == "https") &&
                !uri.host.isNullOrBlank()
            ) {
                AzerBrowserDownloadValidationResult93(true)
            } else {
                AzerBrowserDownloadValidationResult93(
                    false,
                    "Only valid HTTP and HTTPS URLs are supported"
                )
            }
        } catch (exception: Exception) {
            AzerBrowserDownloadValidationResult93(
                false,
                exception.message ?: "Invalid download URL"
            )
        }
    }
}

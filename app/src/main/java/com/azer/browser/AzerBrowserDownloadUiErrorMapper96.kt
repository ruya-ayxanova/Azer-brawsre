package com.azer.browser

object AzerBrowserDownloadUiErrorMapper96 {

    fun message(error: String?): String? {
        if (error.isNullOrBlank()) return null

        return when {
            error.contains("timeout", true) ->
                "Download timed out"

            error.contains("permission", true) ->
                "Storage permission is required"

            error.contains("network", true) ->
                "Check your internet connection"

            else -> error
        }
    }
}

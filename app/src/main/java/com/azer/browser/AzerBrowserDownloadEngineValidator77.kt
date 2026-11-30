package com.azer.browser

object AzerBrowserDownloadEngineValidator77 {

    fun validateResponse(
        responseCode: Int
    ): AzerBrowserDownloadEngineError77? {

        return when {
            responseCode in 200..299 -> null

            responseCode in 300..399 ->
                AzerBrowserDownloadEngineError77.HTTP_ERROR

            responseCode >= 400 ->
                AzerBrowserDownloadEngineError77.HTTP_ERROR

            else ->
                AzerBrowserDownloadEngineError77.CONNECTION_FAILED
        }
    }
}

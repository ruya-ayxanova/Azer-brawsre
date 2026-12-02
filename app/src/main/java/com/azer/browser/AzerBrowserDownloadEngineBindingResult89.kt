package com.azer.browser

sealed class AzerBrowserDownloadEngineBindingResult89 {

    data class Accepted(val id: String) :
        AzerBrowserDownloadEngineBindingResult89()

    data class Rejected(
        val id: String,
        val reason: String
    ) : AzerBrowserDownloadEngineBindingResult89()
}

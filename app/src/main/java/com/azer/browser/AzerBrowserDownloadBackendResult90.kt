package com.azer.browser

sealed class AzerBrowserDownloadBackendResult90 {

    data class Accepted(val id: String) :
        AzerBrowserDownloadBackendResult90()

    data class Rejected(
        val id: String,
        val reason: String
    ) : AzerBrowserDownloadBackendResult90()
}

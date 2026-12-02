package com.azer.browser

sealed class AzerBrowserDownloadBackendEvent90 {

    data class Started(val id: String) :
        AzerBrowserDownloadBackendEvent90()

    data class Progress(
        val id: String,
        val downloadedBytes: Long,
        val totalBytes: Long
    ) : AzerBrowserDownloadBackendEvent90()

    data class Completed(val id: String) :
        AzerBrowserDownloadBackendEvent90()

    data class Failed(
        val id: String,
        val message: String
    ) : AzerBrowserDownloadBackendEvent90()

    data class Cancelled(val id: String) :
        AzerBrowserDownloadBackendEvent90()
}

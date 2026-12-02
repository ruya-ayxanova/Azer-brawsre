package com.azer.browser

sealed class AzerBrowserDownloadEngineBackendEvent89 {

    data class Started(val id: String) :
        AzerBrowserDownloadEngineBackendEvent89()

    data class Progress(
        val id: String,
        val downloadedBytes: Long,
        val totalBytes: Long
    ) : AzerBrowserDownloadEngineBackendEvent89()

    data class Completed(val id: String) :
        AzerBrowserDownloadEngineBackendEvent89()

    data class Failed(
        val id: String,
        val message: String
    ) : AzerBrowserDownloadEngineBackendEvent89()

    data class Cancelled(val id: String) :
        AzerBrowserDownloadEngineBackendEvent89()
}

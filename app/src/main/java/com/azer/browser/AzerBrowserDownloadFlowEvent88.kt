package com.azer.browser

sealed class AzerBrowserDownloadFlowEvent88 {

    data class Added(val id: String) :
        AzerBrowserDownloadFlowEvent88()

    data class Started(val id: String) :
        AzerBrowserDownloadFlowEvent88()

    data class Progress(
        val id: String,
        val downloadedBytes: Long,
        val totalBytes: Long
    ) : AzerBrowserDownloadFlowEvent88()

    data class Completed(val id: String) :
        AzerBrowserDownloadFlowEvent88()

    data class Failed(
        val id: String,
        val message: String
    ) : AzerBrowserDownloadFlowEvent88()

    data class Cancelled(val id: String) :
        AzerBrowserDownloadFlowEvent88()
}

package com.azer.browser

sealed class AzerBrowserDownloadQueueBridgeEvent87 {

    data class Added(val id: String) :
        AzerBrowserDownloadQueueBridgeEvent87()

    data class Started(val id: String) :
        AzerBrowserDownloadQueueBridgeEvent87()

    data class Progress(
        val id: String,
        val downloaded: Long,
        val total: Long
    ) : AzerBrowserDownloadQueueBridgeEvent87()

    data class Completed(val id: String) :
        AzerBrowserDownloadQueueBridgeEvent87()

    data class Failed(
        val id: String,
        val message: String
    ) : AzerBrowserDownloadQueueBridgeEvent87()

    data class Cancelled(val id: String) :
        AzerBrowserDownloadQueueBridgeEvent87()
}

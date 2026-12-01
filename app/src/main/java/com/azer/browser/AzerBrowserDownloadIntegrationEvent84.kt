package com.azer.browser

sealed class AzerBrowserDownloadIntegrationEvent84 {

    data class Added(
        val item: AzerBrowserDownloadIntegrationItem84
    ) : AzerBrowserDownloadIntegrationEvent84()

    data class Started(
        val id: String
    ) : AzerBrowserDownloadIntegrationEvent84()

    data class Progress(
        val id: String,
        val downloaded: Long,
        val total: Long
    ) : AzerBrowserDownloadIntegrationEvent84()

    data class Completed(
        val id: String
    ) : AzerBrowserDownloadIntegrationEvent84()

    data class Failed(
        val id: String,
        val message: String
    ) : AzerBrowserDownloadIntegrationEvent84()

    data class Cancelled(
        val id: String
    ) : AzerBrowserDownloadIntegrationEvent84()

    data class QueueChanged(
        val snapshot: AzerBrowserDownloadIntegrationSnapshot84
    ) : AzerBrowserDownloadIntegrationEvent84()
}

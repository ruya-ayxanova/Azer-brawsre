
package com.azer.browser

sealed class AzerBrowserDownloadEvent67 {

    data class Added(
        val item: AzerBrowserDownloadItem67
    ) : AzerBrowserDownloadEvent67()

    data class ProgressChanged(
        val progress: AzerBrowserDownloadProgress67
    ) : AzerBrowserDownloadEvent67()

    data class StatusChanged(
        val id: String,
        val status: AzerBrowserDownloadStatus67
    ) : AzerBrowserDownloadEvent67()

    data class Removed(
        val id: String
    ) : AzerBrowserDownloadEvent67()

    data class Failed(
        val id: String,
        val message: String
    ) : AzerBrowserDownloadEvent67()
}

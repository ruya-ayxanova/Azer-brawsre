package com.azer.browser

sealed class AzerBrowserDownloadRuntimeEvent81 {
    data class Started(val id: String) : AzerBrowserDownloadRuntimeEvent81()
    data class Progress(
        val id: String,
        val downloaded: Long,
        val total: Long
    ) : AzerBrowserDownloadRuntimeEvent81()

    data class Completed(val id: String, val path: String) :
        AzerBrowserDownloadRuntimeEvent81()

    data class Failed(val id: String, val message: String) :
        AzerBrowserDownloadRuntimeEvent81()

    data class Cancelled(val id: String) :
        AzerBrowserDownloadRuntimeEvent81()
}

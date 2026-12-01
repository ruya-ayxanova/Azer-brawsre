package com.azer.browser

sealed class AzerBrowserDownloadAdapterEvent85 {

    data class Started(val id: String) :
        AzerBrowserDownloadAdapterEvent85()

    data class Progress(
        val id: String,
        val downloaded: Long,
        val total: Long,
        val percent: Int
    ) : AzerBrowserDownloadAdapterEvent85()

    data class Completed(
        val result: AzerBrowserDownloadAdapterResult85
    ) : AzerBrowserDownloadAdapterEvent85()

    data class Failed(
        val result: AzerBrowserDownloadAdapterResult85
    ) : AzerBrowserDownloadAdapterEvent85()

    data class Cancelled(val id: String) :
        AzerBrowserDownloadAdapterEvent85()
}

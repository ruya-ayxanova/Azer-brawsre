package com.azer.browser

object AzerBrowserDownloadUiProgressMapper96 {

    fun map(
        item: AzerBrowserDownloadUiItem96
    ): AzerBrowserDownloadUiProgress96 {

        return AzerBrowserDownloadUiProgress96(
            downloadedBytes = item.downloadedBytes,
            totalBytes = item.totalBytes,
            percentage = item.progress
        )
    }
}

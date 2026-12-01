package com.azer.browser

data class AzerBrowserDownloadFlowConfig88(
    val maxConcurrentDownloads: Int = 2,
    val autoContinue: Boolean = true
) {
    init {
        require(maxConcurrentDownloads > 0)
    }
}

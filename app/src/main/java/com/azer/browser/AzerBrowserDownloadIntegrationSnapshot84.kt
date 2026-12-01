package com.azer.browser

data class AzerBrowserDownloadIntegrationSnapshot84(
    val waiting: List<AzerBrowserDownloadIntegrationItem84>,
    val running: List<AzerBrowserDownloadIntegrationItem84>,
    val completed: List<AzerBrowserDownloadIntegrationItem84>,
    val failed: List<AzerBrowserDownloadIntegrationItem84>,
    val cancelled: List<AzerBrowserDownloadIntegrationItem84>
) {
    val totalCount: Int
        get() = waiting.size + running.size +
            completed.size + failed.size + cancelled.size

    val activeCount: Int
        get() = running.size
}


package com.azer.browser

object AzerBrowserDownloadHistoryScreenSessionFactory99 {

    fun create(
        source: AzerBrowserDownloadHistoryDataSource99,
        stateStore: AzerBrowserDownloadHistoryStateStore99,
        onStateChanged: (AzerBrowserDownloadHistoryScreenState98) -> Unit
    ): AzerBrowserDownloadHistoryScreenSession99 {
        val coordinator =
            AzerBrowserDownloadHistoryCoordinatorFactory99.create(
                source = source,
                stateStore = stateStore,
                onStateChanged = onStateChanged
            )

        return AzerBrowserDownloadHistoryScreenSession99(coordinator)
    }
}

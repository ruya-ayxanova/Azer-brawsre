
package com.azer.browser

object AzerBrowserDownloadHistoryCoordinatorFactory99 {

    fun create(
        source: AzerBrowserDownloadHistoryDataSource99,
        stateStore: AzerBrowserDownloadHistoryStateStore99,
        onStateChanged: (AzerBrowserDownloadHistoryScreenState98) -> Unit
    ): AzerBrowserDownloadHistoryScreenCoordinator99 {

        return AzerBrowserDownloadHistoryScreenCoordinator99(
            loader = AzerBrowserDownloadHistoryLoader99(source),
            deletion = AzerBrowserDownloadHistoryDeletionService99(source),
            stateStore = stateStore,
            queryController = AzerBrowserDownloadHistoryQueryController99(),
            selection = AzerBrowserDownloadSelectionManager97(),
            onStateChanged = onStateChanged
        )
    }
}

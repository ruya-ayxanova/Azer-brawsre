package com.azer.browser

sealed class AzerBrowserDownloadLiveEvent72 {

    data class SearchChanged(
        val query: String
    ) : AzerBrowserDownloadLiveEvent72()

    data class FilterChanged(
        val filter: String
    ) : AzerBrowserDownloadLiveEvent72()

    object RefreshStarted : AzerBrowserDownloadLiveEvent72()

    object RefreshFinished : AzerBrowserDownloadLiveEvent72()

    object ItemsChanged : AzerBrowserDownloadLiveEvent72()

    object DeleteCompleted : AzerBrowserDownloadLiveEvent72()

    object ClearSearch : AzerBrowserDownloadLiveEvent72()
}

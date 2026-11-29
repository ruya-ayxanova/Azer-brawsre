package com.azer.browser

sealed class AzerBrowserNavigationEvent58 {

    data class PageStarted(
        val tabId: String,
        val url: String
    ) : AzerBrowserNavigationEvent58()

    data class PageFinished(
        val tabId: String,
        val url: String
    ) : AzerBrowserNavigationEvent58()

    data class ProgressChanged(
        val tabId: String,
        val progress: Int
    ) : AzerBrowserNavigationEvent58()

    data class NavigationFailed(
        val tabId: String,
        val url: String,
        val error: String
    ) : AzerBrowserNavigationEvent58()

    data class UrlChanged(
        val tabId: String,
        val url: String
    ) : AzerBrowserNavigationEvent58()
}

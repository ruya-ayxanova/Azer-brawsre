package com.azer.browser

sealed class AzerBrowserTabNavigationEvent62 {

    data class UrlChanged(
        val tabId: String,
        val url: String
    ) : AzerBrowserTabNavigationEvent62()

    data class ProgressChanged(
        val tabId: String,
        val progress: Int
    ) : AzerBrowserTabNavigationEvent62()

    data class LoadingStarted(
        val tabId: String
    ) : AzerBrowserTabNavigationEvent62()

    data class LoadingFinished(
        val tabId: String,
        val url: String
    ) : AzerBrowserTabNavigationEvent62()

    data class NavigationFailed(
        val tabId: String,
        val message: String
    ) : AzerBrowserTabNavigationEvent62()

    data class HistoryChanged(
        val tabId: String,
        val canGoBack: Boolean,
        val canGoForward: Boolean
    ) : AzerBrowserTabNavigationEvent62()
}

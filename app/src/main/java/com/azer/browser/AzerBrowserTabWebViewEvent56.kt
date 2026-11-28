package com.azer.browser

sealed class AzerBrowserTabWebViewEvent56 {

    data class Created(
        val tabId: String
    ) : AzerBrowserTabWebViewEvent56()

    data class Attached(
        val tabId: String
    ) : AzerBrowserTabWebViewEvent56()

    data class Activated(
        val tabId: String
    ) : AzerBrowserTabWebViewEvent56()

    data class Detached(
        val tabId: String
    ) : AzerBrowserTabWebViewEvent56()

    data class Destroyed(
        val tabId: String
    ) : AzerBrowserTabWebViewEvent56()
}

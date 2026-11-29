package com.azer.browser

sealed class AzerBrowserTabWebViewBindingEvent61 {

    data class Attached(
        val tabId: String
    ) : AzerBrowserTabWebViewBindingEvent61()

    data class Detached(
        val tabId: String
    ) : AzerBrowserTabWebViewBindingEvent61()

    data class Activated(
        val tabId: String
    ) : AzerBrowserTabWebViewBindingEvent61()

    data class Failed(
        val tabId: String,
        val reason: String
    ) : AzerBrowserTabWebViewBindingEvent61()
}

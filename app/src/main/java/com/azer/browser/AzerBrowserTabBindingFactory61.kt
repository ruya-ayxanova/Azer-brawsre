package com.azer.browser

class AzerBrowserTabBindingFactory61 {

    fun create(
        tabId: String,
        webViewId: String,
        active: Boolean = false
    ): AzerBrowserTabBinding61 {
        return AzerBrowserTabBinding61(
            tabId = tabId,
            webViewId = webViewId,
            active = active
        )
    }
}

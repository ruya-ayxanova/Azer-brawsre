package com.azer.browser

class AzerBrowserPageClientFactory63(
    private val observer: AzerBrowserPageObserver63
) {
    fun createWebViewClient(
        tabId: String
    ): AzerBrowserPageWebViewClient63 {
        return AzerBrowserPageWebViewClient63(
            tabId = tabId,
            observer = observer
        )
    }

    fun createWebChromeClient(
        tabId: String
    ): AzerBrowserPageWebChromeClient63 {
        return AzerBrowserPageWebChromeClient63(
            tabId = tabId,
            observer = observer
        )
    }
}

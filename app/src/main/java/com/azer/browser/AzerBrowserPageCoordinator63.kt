package com.azer.browser

import android.webkit.WebView

class AzerBrowserPageCoordinator63(
    private val installer: AzerBrowserPageClientInstaller63,
    private val store: AzerBrowserPageStateStore63
) {
    fun connect(tabId: String, webView: WebView) {
        installer.install(tabId, webView)

        if (store.get(tabId) == null) {
            store.put(
                AzerBrowserPageState63(
                    tabId = tabId,
                    url = webView.url ?: "",
                    title = webView.title ?: ""
                )
            )
        }
    }

    fun disconnect(tabId: String) {
        store.remove(tabId)
    }

    fun state(tabId: String): AzerBrowserPageState63? {
        return store.get(tabId)
    }
}

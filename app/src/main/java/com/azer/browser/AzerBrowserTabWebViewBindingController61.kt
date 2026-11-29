package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabWebViewBindingController61(
    private val store: AzerBrowserTabWebViewBindingStore61
) {

    fun attach(tabId: String, webView: WebView): Boolean {
        return store.put(tabId, webView)
    }

    fun get(tabId: String): WebView? {
        return store.get(tabId)
    }

    fun detach(tabId: String): WebView? {
        return store.remove(tabId)?.webView
    }

    fun isAttached(tabId: String): Boolean {
        return store.get(tabId) != null
    }
}

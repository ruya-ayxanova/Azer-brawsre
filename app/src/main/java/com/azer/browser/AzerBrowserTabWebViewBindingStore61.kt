package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabWebViewBindingStore61 {

    private val items =
        LinkedHashMap<String, AzerBrowserTabWebViewBinding61>()

    fun put(tabId: String, webView: WebView): Boolean {
        if (tabId.isBlank()) return false
        if (items.containsKey(tabId)) return false

        items[tabId] =
            AzerBrowserTabWebViewBinding61(tabId, webView)

        return true
    }

    fun get(tabId: String): WebView? {
        return items[tabId]?.webView
    }

    fun getBinding(tabId: String):
            AzerBrowserTabWebViewBinding61? {
        return items[tabId]
    }

    fun remove(tabId: String):
            AzerBrowserTabWebViewBinding61? {
        return items.remove(tabId)
    }

    fun all(): List<AzerBrowserTabWebViewBinding61> {
        return items.values.toList()
    }

    fun clear() {
        items.clear()
    }

    fun count(): Int = items.size
}

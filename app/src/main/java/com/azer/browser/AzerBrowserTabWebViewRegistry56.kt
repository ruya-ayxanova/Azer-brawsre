package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabWebViewRegistry56 {

    private val entries = mutableMapOf<String, AzerBrowserTabWebViewEntry56>()

    fun register(tabId: String, webView: WebView): Boolean {
        if (tabId.isBlank() || entries.containsKey(tabId)) return false

        entries[tabId] = AzerBrowserTabWebViewEntry56(
            tabId = tabId,
            webView = webView
        )
        return true
    }

    fun get(tabId: String): WebView? {
        return entries[tabId]?.webView
    }

    fun getEntry(tabId: String): AzerBrowserTabWebViewEntry56? {
        return entries[tabId]
    }

    fun contains(tabId: String): Boolean {
        return entries.containsKey(tabId)
    }

    fun remove(tabId: String): AzerBrowserTabWebViewEntry56? {
        return entries.remove(tabId)
    }

    fun all(): List<AzerBrowserTabWebViewEntry56> {
        return entries.values.toList()
    }

    fun size(): Int = entries.size

    fun clear() {
        entries.clear()
    }
}

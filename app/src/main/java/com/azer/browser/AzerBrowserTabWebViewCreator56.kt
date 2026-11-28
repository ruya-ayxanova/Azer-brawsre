package com.azer.browser

import android.content.Context
import android.webkit.WebView

class AzerBrowserTabWebViewCreator56(
    context: Context
) {
    private val factory = AzerBrowserTabWebViewFactory56(context)

    fun createForTab(tabId: String): WebView? {
        if (tabId.isBlank()) return null
        return factory.create()
    }
}

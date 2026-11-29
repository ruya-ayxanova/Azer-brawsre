package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabNavigationCommandHandler62(
    private val binding:
        AzerBrowserTabWebViewBindingController61,
    private val urlPolicy:
        AzerBrowserTabNavigationUrlPolicy62
) {

    fun load(tabId: String, input: String): Boolean {
        val webView = binding.get(tabId) ?: return false

        val url = urlPolicy.normalize(input)

        if (url.isBlank() || !urlPolicy.isAllowed(url)) {
            return false
        }

        webView.loadUrl(url)
        return true
    }

    fun back(tabId: String): Boolean {
        val webView = binding.get(tabId) ?: return false

        if (!webView.canGoBack()) return false

        webView.goBack()
        return true
    }

    fun forward(tabId: String): Boolean {
        val webView = binding.get(tabId) ?: return false

        if (!webView.canGoForward()) return false

        webView.goForward()
        return true
    }

    fun reload(tabId: String): Boolean {
        val webView = binding.get(tabId) ?: return false

        webView.reload()
        return true
    }

    fun stop(tabId: String): Boolean {
        val webView = binding.get(tabId) ?: return false

        webView.stopLoading()
        return true
    }

    fun getWebView(tabId: String): WebView? {
        return binding.get(tabId)
    }
}

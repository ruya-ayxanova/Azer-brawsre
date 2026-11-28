package com.azer.browser

import android.content.Context
import android.webkit.WebView

class AzerWebViewEngineManager52(context: Context) {

    private val webView = AzerWebViewFactory52.create(context)

    private val adapter =
        AzerWebViewEngineAdapter52(webView)

    private val controller =
        AzerWebViewEngineController52(webView)

    fun getWebView(): WebView = webView

    fun getAdapter(): AzerWebViewEngineAdapter52 = adapter

    fun getController(): AzerWebViewEngineController52 =
        controller

    fun open(url: String) {
        controller.open(url)
    }

    fun reload() {
        controller.refresh()
    }

    fun stop() {
        controller.stop()
    }

    fun back(): Boolean = controller.back()

    fun forward(): Boolean = controller.forward()

    fun destroy() {
        webView.stopLoading()
        webView.loadUrl("about:blank")
        webView.clearHistory()
        webView.removeAllViews()
        webView.destroy()
    }
}

package com.azer.browser

import android.webkit.WebView

class AzerBrowserTabWebViewBindingCoordinator61(
    private val controller:
        AzerBrowserTabWebViewBindingController61,
    private val visibility:
        AzerBrowserTabWebViewVisibility61,
    private val switcher:
        AzerBrowserTabWebViewSwitcher61,
    private val cleanup:
        AzerBrowserTabWebViewCleanup61,
    private val events:
        AzerBrowserTabWebViewBindingEventManager61
) {

    fun attach(tabId: String, webView: WebView): Boolean {
        val result = controller.attach(tabId, webView)

        if (result) {
            events.emit(
                AzerBrowserTabWebViewBindingEvent61.Attached(tabId)
            )
        } else {
            events.emit(
                AzerBrowserTabWebViewBindingEvent61.Failed(
                    tabId,
                    "WebView bağlanamadı veya sekme zaten kayıtlı."
                )
            )
        }

        return result
    }

    fun activate(tabId: String): Boolean {
        val result = switcher.switchTo(tabId)

        if (result) {
            events.emit(
                AzerBrowserTabWebViewBindingEvent61.Activated(tabId)
            )
        }

        return result
    }

    fun hideAll() {
        visibility.hideAll()
    }

    fun closeTab(tabId: String): Boolean {
        val result = cleanup.cleanup(tabId)

        if (result) {
            events.emit(
                AzerBrowserTabWebViewBindingEvent61.Detached(tabId)
            )
        }

        return result
    }

    fun getWebView(tabId: String): WebView? {
        return controller.get(tabId)
    }
}

package com.azer.browser

import android.content.Context
import android.webkit.WebView

class AzerBrowserTabWebViewCoordinator56(
    context: Context,
    private val config: AzerBrowserTabWebViewConfig56 =
        AzerBrowserTabWebViewConfig56()
) {
    val registry = AzerBrowserTabWebViewRegistry56()

    private val creator = AzerBrowserTabWebViewCreator56(context)
    private val lifecycle = AzerBrowserTabWebViewLifecycle56()
    private val activeController =
        AzerBrowserTabWebViewActiveController56(registry)

    private val validator =
        AzerBrowserTabWebViewValidator56(registry, config)

    val eventBus = AzerBrowserTabWebViewEventBus56()

    fun create(tabId: String): WebView? {
        if (!validator.canCreate(tabId)) return null

        val webView = creator.createForTab(tabId) ?: return null

        if (!registry.register(tabId, webView)) {
            lifecycle.destroy(webView)
            return null
        }

        eventBus.publish(
            AzerBrowserTabWebViewEvent56.Created(tabId)
        )

        eventBus.publish(
            AzerBrowserTabWebViewEvent56.Attached(tabId)
        )

        return webView
    }

    fun activate(tabId: String): Boolean {
        if (!validator.canActivate(tabId)) return false

        val changed = activeController.setActive(tabId)
        if (!changed) return false

        registry.all().forEach { entry ->
            if (entry.isActive) {
                lifecycle.resume(entry.webView)
            } else if (config.pauseInactiveTabs) {
                lifecycle.pause(entry.webView)
            }
        }

        eventBus.publish(
            AzerBrowserTabWebViewEvent56.Activated(tabId)
        )

        return true
    }

    fun getWebView(tabId: String): WebView? {
        return registry.get(tabId)
    }

    fun getActiveTabId(): String? {
        return activeController.getActiveTabId()
    }

    fun close(tabId: String): Boolean {
        if (!validator.canRemove(tabId)) return false

        val entry = registry.remove(tabId) ?: return false

        lifecycle.destroy(entry.webView)

        eventBus.publish(
            AzerBrowserTabWebViewEvent56.Detached(tabId)
        )

        eventBus.publish(
            AzerBrowserTabWebViewEvent56.Destroyed(tabId)
        )

        return true
    }

    fun count(): Int {
        return registry.size()
    }

    fun destroyAll() {
        registry.all().forEach { entry ->
            lifecycle.destroy(entry.webView)
        }

        registry.clear()
        eventBus.clear()
    }
}

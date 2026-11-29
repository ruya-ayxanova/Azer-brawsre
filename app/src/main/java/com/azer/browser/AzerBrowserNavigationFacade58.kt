package com.azer.browser

class AzerBrowserNavigationFacade58(
    registry: AzerBrowserTabWebViewRegistry56
) {

    private val manager =
        AzerBrowserNavigationManager58(registry)

    fun navigate(tabId: String, url: String): AzerBrowserNavigationResult58 {
        return manager.open(tabId, url)
    }

    fun back(tabId: String): Boolean {
        return manager.back(tabId)
    }

    fun forward(tabId: String): Boolean {
        return manager.forward(tabId)
    }

    fun reload(tabId: String): Boolean {
        return manager.refresh(tabId)
    }

    fun stop(tabId: String): Boolean {
        return manager.stopLoading(tabId)
    }

    fun getCurrentUrl(tabId: String): String? {
        return manager.getUrl(tabId)
    }

    fun destroy() {
        manager.destroy()
    }
}

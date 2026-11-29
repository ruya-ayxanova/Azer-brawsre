package com.azer.browser

class AzerBrowserNavigationManager58(
    private val registry: AzerBrowserTabWebViewRegistry56
) {

    private val controller =
        AzerBrowserNavigationController58(registry)

    fun open(tabId: String, url: String): AzerBrowserNavigationResult58 {
        return controller.navigate(tabId, url)
    }

    fun back(tabId: String): Boolean {
        return controller.goBack(tabId)
    }

    fun forward(tabId: String): Boolean {
        return controller.goForward(tabId)
    }

    fun refresh(tabId: String): Boolean {
        return controller.reload(tabId)
    }

    fun stopLoading(tabId: String): Boolean {
        return controller.stop(tabId)
    }

    fun getUrl(tabId: String): String? {
        return controller.currentUrl(tabId)
    }

    fun destroy() {
        controller.destroy()
    }
}

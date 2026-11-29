package com.azer.browser

class AzerBrowserNavigationStateProvider58(
    private val registry: AzerBrowserTabWebViewRegistry56,
    private val progress: AzerBrowserNavigationProgress58,
    private val loading: AzerBrowserNavigationLoading58
) {

    fun getState(tabId: String): AzerBrowserNavigationState58? {
        val webView = registry.get(tabId) ?: return null

        return AzerBrowserNavigationState58(
            tabId = tabId,
            currentUrl = webView.url.orEmpty(),
            canGoBack = webView.canGoBack(),
            canGoForward = webView.canGoForward(),
            isLoading = loading.isLoading(tabId),
            progress = progress.get(tabId)
        )
    }
}

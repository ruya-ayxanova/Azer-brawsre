package com.azer.browser

class AzerBrowserTabLifecycleMemoryController60(
    private val registry: AzerBrowserTabWebViewRegistry56,
    private val policy: AzerBrowserTabLifecycleMemoryPolicy60
) {

    fun processBackgroundTabs(
        activeId: String?
    ) {
        registry.all().forEach { entry ->
            if (entry.tabId != activeId) {
                if (policy.stopBackgroundLoading) {
                    entry.webView.stopLoading()
                }

                if (policy.pauseBackgroundTabs) {
                    entry.webView.onPause()
                }
            }
        }
    }

    fun getMaximumTabs(): Int = policy.maximumTabs
}

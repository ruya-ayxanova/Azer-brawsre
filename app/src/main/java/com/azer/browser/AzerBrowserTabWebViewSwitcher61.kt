package com.azer.browser

class AzerBrowserTabWebViewSwitcher61(
    private val visibility: AzerBrowserTabWebViewVisibility61
) {

    fun switchTo(tabId: String): Boolean {
        visibility.hideAll()
        return visibility.show(tabId)
    }

    fun hideCurrent() {
        visibility.hideAll()
    }
}

package com.azer.browser

class AzerBrowserTabBindingValidator61 {

    fun isValid(tabId: String, webViewId: String): Boolean {
        return tabId.isNotBlank() &&
                webViewId.isNotBlank() &&
                tabId != webViewId
    }

    fun isUniqueWebView(
        bindings: Map<String, AzerBrowserTabBinding61>,
        webViewId: String
    ): Boolean {
        return bindings.values.none {
            it.webViewId == webViewId
        }
    }
}

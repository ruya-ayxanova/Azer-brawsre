package com.azer.browser

class AzerBrowserTabContentValidator57 {

    fun isValidTabId(tabId: String): Boolean {
        return tabId.isNotBlank()
    }

    fun isValidUrl(url: String): Boolean {
        return url.isNotBlank()
    }

    fun canUpdate(tabId: String): Boolean {
        return isValidTabId(tabId)
    }
}

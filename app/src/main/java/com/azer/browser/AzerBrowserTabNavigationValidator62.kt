package com.azer.browser

class AzerBrowserTabNavigationValidator62 {

    fun validTabId(tabId: String): Boolean {
        return tabId.isNotBlank()
    }

    fun validUrl(url: String): Boolean {
        return url.startsWith("https://") ||
                url.startsWith("http://")
    }

    fun validProgress(progress: Int): Boolean {
        return progress in 0..100
    }
}

package com.azer.browser

class AzerBrowserPageLifecycleValidator64 {

    fun validTabId(tabId: String): Boolean {
        return tabId.isNotBlank()
    }

    fun validProgress(progress: Int): Boolean {
        return progress in 0..100
    }

    fun validUrl(url: String): Boolean {
        return url.startsWith("https://") ||
                url.startsWith("http://")
    }
}

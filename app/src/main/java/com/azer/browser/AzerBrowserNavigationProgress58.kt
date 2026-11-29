package com.azer.browser

class AzerBrowserNavigationProgress58 {

    private val progressMap = mutableMapOf<String, Int>()

    fun update(tabId: String, progress: Int) {
        progressMap[tabId] = progress.coerceIn(0, 100)
    }

    fun get(tabId: String): Int {
        return progressMap[tabId] ?: 0
    }

    fun reset(tabId: String) {
        progressMap[tabId] = 0
    }

    fun remove(tabId: String) {
        progressMap.remove(tabId)
    }

    fun clear() {
        progressMap.clear()
    }
}


package com.azer.browser

object AzerBrowserSessionValidator65 {

    fun isValidTab(tab: AzerBrowserSessionTab65): Boolean {
        return tab.tabId.isNotBlank() &&
                tab.url.isNotBlank() &&
                tab.url.length <= 10000 &&
                tab.title.length <= 2000
    }

    fun isValidSession(
        session: AzerBrowserSessionSnapshot65
    ): Boolean {
        if (session.tabs.isEmpty()) return true

        if (session.tabs.size > 100) return false

        if (session.tabs.any { !isValidTab(it) }) return false

        val ids = session.tabs.map { it.tabId }

        if (ids.distinct().size != ids.size) return false

        val active = session.activeTabId

        return active == null || ids.contains(active)
    }
}

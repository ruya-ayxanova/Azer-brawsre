
package com.azer.browser

object AzerBrowserSessionCleaner65 {

    fun clean(
        session: AzerBrowserSessionSnapshot65
    ): AzerBrowserSessionSnapshot65 {

        val validTabs = session.tabs
            .filter { AzerBrowserSessionValidator65.isValidTab(it) }
            .distinctBy { it.tabId }
            .take(100)

        val activeId = session.activeTabId
            ?.takeIf { id -> validTabs.any { it.tabId == id } }
            ?: validTabs.firstOrNull()?.tabId

        return session.copy(
            tabs = validTabs,
            activeTabId = activeId
        )
    }
}

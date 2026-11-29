
package com.azer.browser

object AzerBrowserSessionRestorePlanner65 {

    fun createPlan(
        session: AzerBrowserSessionSnapshot65?
    ): AzerBrowserSessionRestorePlan65 {

        if (session == null || session.tabs.isEmpty()) {
            return AzerBrowserSessionRestorePlan65(
                tabs = emptyList(),
                activeTabId = null,
                shouldCreateEmptyTab = true
            )
        }

        val cleaned = AzerBrowserSessionCleaner65.clean(session)

        return AzerBrowserSessionRestorePlan65(
            tabs = cleaned.tabs,
            activeTabId = cleaned.activeTabId,
            shouldCreateEmptyTab = cleaned.tabs.isEmpty()
        )
    }
}

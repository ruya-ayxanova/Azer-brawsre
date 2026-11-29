
package com.azer.browser

object AzerBrowserSessionCapture65 {

    fun capture(
        tabs: List<AzerBrowserSessionTab65>,
        activeTabId: String?
    ): AzerBrowserSessionSnapshot65 {

        return AzerBrowserSessionSnapshot65(
            tabs = tabs.take(100),
            activeTabId = activeTabId,
            savedAt = System.currentTimeMillis()
        )
    }
}

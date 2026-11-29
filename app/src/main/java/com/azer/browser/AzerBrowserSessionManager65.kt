
package com.azer.browser

class AzerBrowserSessionManager65(
    private val controller: AzerBrowserSessionController65
) {

    fun saveCurrentSession(
        tabs: List<AzerBrowserSessionTab65>,
        activeTabId: String?
    ): Boolean {
        return controller.save(tabs, activeTabId)
    }

    fun getRestorePlan(): AzerBrowserSessionRestorePlan65 {
        return controller.restore()
    }

    fun clearSavedSession() {
        controller.clear()
    }
}

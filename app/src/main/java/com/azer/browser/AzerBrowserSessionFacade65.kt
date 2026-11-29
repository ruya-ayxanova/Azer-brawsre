
package com.azer.browser

import android.content.Context

class AzerBrowserSessionFacade65(context: Context) {

    private val eventBus = AzerBrowserSessionEventBus65()

    private val store =
        AzerBrowserPersistentSessionStore65(context)

    private val repository =
        AzerBrowserSessionRepository65(store)

    private val controller =
        AzerBrowserSessionController65(repository, eventBus)

    private val manager =
        AzerBrowserSessionManager65(controller)

    fun save(
        tabs: List<AzerBrowserSessionTab65>,
        activeTabId: String?
    ): Boolean {
        return manager.saveCurrentSession(tabs, activeTabId)
    }

    fun restore(): AzerBrowserSessionRestorePlan65 {
        return manager.getRestorePlan()
    }

    fun clear() {
        manager.clearSavedSession()
    }

    fun subscribe(
        listener: (AzerBrowserSessionEvent65) -> Unit
    ) {
        eventBus.subscribe(listener)
    }

    fun unsubscribe(
        listener: (AzerBrowserSessionEvent65) -> Unit
    ) {
        eventBus.unsubscribe(listener)
    }
}

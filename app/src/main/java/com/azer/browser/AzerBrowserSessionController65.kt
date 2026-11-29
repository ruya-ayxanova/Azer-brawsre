
package com.azer.browser

class AzerBrowserSessionController65(
    private val repository: AzerBrowserSessionRepository65,
    private val eventBus: AzerBrowserSessionEventBus65
) {

    fun save(
        tabs: List<AzerBrowserSessionTab65>,
        activeTabId: String?
    ): Boolean {

        val session = AzerBrowserSessionCapture65.capture(
            tabs,
            activeTabId
        )

        val success = repository.save(session)

        if (success) {
            eventBus.emit(
                AzerBrowserSessionEvent65.Saved(
                    tabCount = session.tabs.size,
                    savedAt = session.savedAt
                )
            )
        } else {
            eventBus.emit(
                AzerBrowserSessionEvent65.Failed(
                    "Oturum kaydedilemedi."
                )
            )
        }

        return success
    }

    fun restore(): AzerBrowserSessionRestorePlan65 {
        val session = repository.restore()
        val plan = AzerBrowserSessionRestorePlanner65.createPlan(session)

        eventBus.emit(
            AzerBrowserSessionEvent65.Restored(
                tabCount = plan.tabs.size,
                activeTabId = plan.activeTabId
            )
        )

        return plan
    }

    fun clear() {
        repository.clear()
        eventBus.emit(AzerBrowserSessionEvent65.Cleared)
    }
}

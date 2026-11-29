package com.azer.browser

class AzerBrowserTabLifecycleActiveManager60(
    private val store: AzerBrowserTabLifecycleStore60,
    private val updater: AzerBrowserTabLifecycleUpdater60
) {

    private var activeId: String? = null

    fun activate(id: String): Boolean {
        if (!store.contains(id)) return false

        activeId?.let { updater.background(it) }

        if (!updater.activate(id)) return false

        activeId = id
        return true
    }

    fun getActiveId(): String? = activeId

    fun clearActive() {
        activeId = null
    }
}

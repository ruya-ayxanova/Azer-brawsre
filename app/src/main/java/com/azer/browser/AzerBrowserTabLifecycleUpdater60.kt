package com.azer.browser

class AzerBrowserTabLifecycleUpdater60(
    private val store: AzerBrowserTabLifecycleStore60
) {

    fun activate(id: String): Boolean {
        val item = store.get(id) ?: return false

        item.state = AzerBrowserTabLifecycleState60.ACTIVE
        item.lastActiveAt = System.currentTimeMillis()
        return true
    }

    fun background(id: String): Boolean {
        val item = store.get(id) ?: return false
        item.state = AzerBrowserTabLifecycleState60.BACKGROUND
        return true
    }

    fun pause(id: String): Boolean {
        val item = store.get(id) ?: return false
        item.state = AzerBrowserTabLifecycleState60.PAUSED
        return true
    }

    fun closing(id: String): Boolean {
        val item = store.get(id) ?: return false
        item.state = AzerBrowserTabLifecycleState60.CLOSING
        return true
    }
}

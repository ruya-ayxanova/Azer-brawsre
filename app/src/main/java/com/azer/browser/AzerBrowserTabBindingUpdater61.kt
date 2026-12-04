
package com.azer.browser

class AzerBrowserTabBindingUpdater61(
    private val store: AzerBrowserTabBindingStore61
) {

    fun setActive(tabId: String): Boolean {
        val tabs = store.all()

        val targetExists = tabs.any {
            it.tabId == tabId
        }

        if (!targetExists) {
            return false
        }

        val updated = tabs.map {
            it.copy(active = it.tabId == tabId)
        }

        store.clear()

        updated.forEach {
            store.add(it)
        }

        return true
    }

    fun deactivateAll() {
        val updated = store.all().map {
            it.copy(active = false)
        }

        store.clear()

        updated.forEach {
            store.add(it)
        }
    }

    fun activeTab(): AzerBrowserTabBinding61? {
        return store.all().firstOrNull {
            it.active
        }
    }
}

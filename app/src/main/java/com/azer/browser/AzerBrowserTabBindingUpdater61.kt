package com.azer.browser

class AzerBrowserTabBindingUpdater61(
    private val store: AzerBrowserTabBindingStore61
) {

    fun setActive(tabId: String): Boolean {
        val existing = store.get(tabId) ?: return false

        val updated = store.all().map {
            it.copy(active = it.tabId == tabId)
        }

        store.clear()

        updated.forEach {
            store.add(it)
        }

        return store.get(tabId)?.active == existing.let { true }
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
        return store.all().firstOrNull { it.active }
    }
}

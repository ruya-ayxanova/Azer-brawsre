package com.azer.browser

class AzerBrowserTabBindingRemover61(
    private val manager: AzerBrowserTabBindingManager61
) {

    fun remove(tabId: String): Boolean {
        return manager.unbind(tabId) != null
    }

    fun removeAll() {
        manager.getAll().forEach {
            manager.unbind(it.tabId)
        }
    }
}

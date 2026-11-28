package com.azer.browser

class AzerBrowserTabSelector55(
    private val collection: AzerBrowserTabCollection55
) {

    private var activeId: String? = null

    fun select(id: String): Boolean {
        val tab = collection.get(id) ?: return false

        collection.getAll().forEach {
            it.isActive = it.id == id
        }

        activeId = tab.id
        return true
    }

    fun getActiveId(): String? {
        return activeId
    }

    fun getActiveTab(): AzerBrowserTab55? {
        return activeId?.let { collection.get(it) }
    }

    fun clearSelection() {
        activeId = null
        collection.getAll().forEach {
            it.isActive = false
        }
    }
}

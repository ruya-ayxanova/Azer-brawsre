package com.azer.browser

class AzerBrowserTabCloser55(
    private val collection: AzerBrowserTabCollection55
) {

    fun close(id: String): Boolean {
        return collection.remove(id)
    }

    fun closeAll() {
        collection.clear()
    }

    fun closeOthers(activeId: String) {
        val tabs = collection.getAll()

        tabs.filter { it.id != activeId }
            .forEach { collection.remove(it.id) }
    }
}

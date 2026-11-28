package com.azer.browser

class AzerBrowserTabValidator55(
    private val manager: AzerBrowserTabManager55
) {

    fun canCreate(): Boolean {
        return manager.tabCount() <
                manager.config.maxTabs
    }

    fun canClose(id: String): Boolean {
        val exists = manager.lookup.exists(id)

        if (!exists) return false

        if (!manager.config.closeLastTabAllowed &&
            manager.tabCount() <= 1) {
            return false
        }

        return true
    }

    fun canSelect(id: String): Boolean {
        return manager.lookup.exists(id)
    }
}

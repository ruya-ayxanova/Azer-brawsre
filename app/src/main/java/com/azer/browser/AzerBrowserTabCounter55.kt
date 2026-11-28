package com.azer.browser

class AzerBrowserTabCounter55(
    private val collection: AzerBrowserTabCollection55
) {

    fun count(): Int {
        return collection.count()
    }

    fun hasTabs(): Boolean {
        return count() > 0
    }

    fun isAtLimit(maxTabs: Int): Boolean {
        return count() >= maxTabs
    }
}

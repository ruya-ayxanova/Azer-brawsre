package com.azer.browser

data class AzerBrowserTabBindingState61(
    val bindings: Map<String, AzerBrowserTabBinding61> = emptyMap(),
    val activeTabId: String? = null
) {
    val tabCount: Int
        get() = bindings.size

    fun contains(tabId: String): Boolean =
        bindings.containsKey(tabId)

    fun get(tabId: String): AzerBrowserTabBinding61? =
        bindings[tabId]
}

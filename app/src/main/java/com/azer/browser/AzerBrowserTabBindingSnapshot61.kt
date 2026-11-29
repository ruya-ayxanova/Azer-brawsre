package com.azer.browser

class AzerBrowserTabBindingSnapshot61(
    private val manager: AzerBrowserTabBindingManager61
) {

    fun capture(): AzerBrowserTabBindingState61 {
        val items = manager.getAll()

        return AzerBrowserTabBindingState61(
            bindings = items.associateBy { it.tabId },
            activeTabId = items.firstOrNull { it.active }?.tabId
        )
    }
}

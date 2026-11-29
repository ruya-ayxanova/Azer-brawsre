package com.azer.browser

class AzerBrowserTabBindingManager61(
    private val store: AzerBrowserTabBindingStore61,
    private val validator: AzerBrowserTabBindingValidator61,
    private val factory: AzerBrowserTabBindingFactory61
) {

    fun bind(tabId: String, webViewId: String): Boolean {
        if (!validator.isValid(tabId, webViewId)) return false

        if (!validator.isUniqueWebView(
                store.all().associateBy { it.tabId },
                webViewId
            )
        ) return false

        return store.add(factory.create(tabId, webViewId))
    }

    fun get(tabId: String): AzerBrowserTabBinding61? {
        return store.get(tabId)
    }

    fun unbind(tabId: String): AzerBrowserTabBinding61? {
        return store.remove(tabId)
    }

    fun getAll(): List<AzerBrowserTabBinding61> {
        return store.all()
    }
}

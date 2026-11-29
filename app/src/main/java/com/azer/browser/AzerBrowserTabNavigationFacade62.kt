package com.azer.browser

class AzerBrowserTabNavigationFacade62(
    private val manager:
        AzerBrowserTabNavigationManager62
) {

    fun open(tabId: String, url: String): Boolean {
        return manager.navigate(tabId, url)
    }

    fun back(tabId: String): Boolean {
        return manager.goBack(tabId)
    }

    fun forward(tabId: String): Boolean {
        return manager.goForward(tabId)
    }

    fun reload(tabId: String): Boolean {
        return manager.refresh(tabId)
    }

    fun stop(tabId: String): Boolean {
        return manager.stopLoading(tabId)
    }

    fun close(tabId: String) {
        manager.close(tabId)
    }

    fun getState(tabId: String):
            AzerBrowserTabNavigationState62? {
        return manager.state(tabId)
    }
}

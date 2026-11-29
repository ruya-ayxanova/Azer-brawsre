package com.azer.browser

class AzerBrowserTabNavigationCoordinator62(
    private val controller:
        AzerBrowserTabNavigationController62,
    private val remover:
        AzerBrowserTabNavigationRemover62,
    private val events:
        AzerBrowserTabNavigationEventBus62
) {

    fun open(tabId: String, url: String): Boolean {
        return controller.navigate(tabId, url)
    }

    fun back(tabId: String): Boolean {
        return controller.back(tabId)
    }

    fun forward(tabId: String): Boolean {
        return controller.forward(tabId)
    }

    fun reload(tabId: String): Boolean {
        return controller.reload(tabId)
    }

    fun stop(tabId: String): Boolean {
        return controller.stop(tabId)
    }

    fun close(tabId: String) {
        remover.remove(tabId)
    }

    fun clear() {
        remover.removeAll()
        events.clear()
    }

    fun getState(tabId: String):
            AzerBrowserTabNavigationState62? {
        return controller.state(tabId)
    }
}

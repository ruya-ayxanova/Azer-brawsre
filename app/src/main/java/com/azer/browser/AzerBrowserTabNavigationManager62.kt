package com.azer.browser

class AzerBrowserTabNavigationManager62(
    private val coordinator:
        AzerBrowserTabNavigationCoordinator62
) {

    fun navigate(tabId: String, url: String): Boolean {
        return coordinator.open(tabId, url)
    }

    fun goBack(tabId: String): Boolean {
        return coordinator.back(tabId)
    }

    fun goForward(tabId: String): Boolean {
        return coordinator.forward(tabId)
    }

    fun refresh(tabId: String): Boolean {
        return coordinator.reload(tabId)
    }

    fun stopLoading(tabId: String): Boolean {
        return coordinator.stop(tabId)
    }

    fun close(tabId: String) {
        coordinator.close(tabId)
    }

    fun state(tabId: String):
            AzerBrowserTabNavigationState62? {
        return coordinator.getState(tabId)
    }
}

package com.azer.browser

class AzerBrowserTabNavigationController62(
    private val handler:
        AzerBrowserTabNavigationCommandHandler62,
    private val stateProvider:
        AzerBrowserTabNavigationStateProvider62
) {

    fun navigate(tabId: String, url: String): Boolean {
        return handler.load(tabId, url)
    }

    fun back(tabId: String): Boolean {
        return handler.back(tabId)
    }

    fun forward(tabId: String): Boolean {
        return handler.forward(tabId)
    }

    fun reload(tabId: String): Boolean {
        return handler.reload(tabId)
    }

    fun stop(tabId: String): Boolean {
        return handler.stop(tabId)
    }

    fun state(tabId: String):
            AzerBrowserTabNavigationState62? {
        return stateProvider.getState(tabId)
    }
}

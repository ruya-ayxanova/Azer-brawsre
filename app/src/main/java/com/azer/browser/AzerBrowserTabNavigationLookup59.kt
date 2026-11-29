package com.azer.browser

class AzerBrowserTabNavigationLookup59(
    private val store: AzerBrowserTabSessionStore59
) {
    fun find(id: String) = store.get(id)

    fun active() = store.all().firstOrNull { it.isActive }

    fun loading() = store.all().filter { it.isLoading }

    fun all() = store.all()
}

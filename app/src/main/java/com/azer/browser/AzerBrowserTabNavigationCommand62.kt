package com.azer.browser

sealed class AzerBrowserTabNavigationCommand62 {

    data class Load(
        val tabId: String,
        val url: String
    ) : AzerBrowserTabNavigationCommand62()

    data class Back(
        val tabId: String
    ) : AzerBrowserTabNavigationCommand62()

    data class Forward(
        val tabId: String
    ) : AzerBrowserTabNavigationCommand62()

    data class Reload(
        val tabId: String
    ) : AzerBrowserTabNavigationCommand62()

    data class Stop(
        val tabId: String
    ) : AzerBrowserTabNavigationCommand62()
}

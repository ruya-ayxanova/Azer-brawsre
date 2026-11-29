package com.azer.browser

sealed class AzerBrowserTabNavigationEvent59 {

    data class Opened(val id: String, val url: String) :
        AzerBrowserTabNavigationEvent59()

    data class Switched(val id: String) :
        AzerBrowserTabNavigationEvent59()

    data class Loading(val id: String) :
        AzerBrowserTabNavigationEvent59()

    data class Finished(val id: String, val url: String) :
        AzerBrowserTabNavigationEvent59()

    data class Closed(val id: String) :
        AzerBrowserTabNavigationEvent59()

    data class Failed(val id: String, val message: String) :
        AzerBrowserTabNavigationEvent59()
}

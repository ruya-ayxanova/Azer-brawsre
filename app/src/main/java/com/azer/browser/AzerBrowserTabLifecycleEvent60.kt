package com.azer.browser

sealed class AzerBrowserTabLifecycleEvent60 {

    data class Created(val id: String) :
        AzerBrowserTabLifecycleEvent60()

    data class Activated(val id: String) :
        AzerBrowserTabLifecycleEvent60()

    data class Backgrounded(val id: String) :
        AzerBrowserTabLifecycleEvent60()

    data class Paused(val id: String) :
        AzerBrowserTabLifecycleEvent60()

    data class Closed(val id: String) :
        AzerBrowserTabLifecycleEvent60()
}

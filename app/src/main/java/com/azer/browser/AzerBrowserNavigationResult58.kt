package com.azer.browser

sealed class AzerBrowserNavigationResult58 {
    data class Success(val tabId: String, val url: String) :
        AzerBrowserNavigationResult58()

    data class Failure(val tabId: String, val reason: String) :
        AzerBrowserNavigationResult58()

    object TabNotFound : AzerBrowserNavigationResult58()
}

package com.azer.browser

sealed class AzerBrowserTabEvent55 {

    data class TabCreated(
        val tab: AzerBrowserTabSnapshot55
    ) : AzerBrowserTabEvent55()

    data class TabClosed(
        val id: String
    ) : AzerBrowserTabEvent55()

    data class TabSelected(
        val id: String
    ) : AzerBrowserTabEvent55()

    data class TabUpdated(
        val tab: AzerBrowserTabSnapshot55
    ) : AzerBrowserTabEvent55()

    object TabsCleared : AzerBrowserTabEvent55()
}

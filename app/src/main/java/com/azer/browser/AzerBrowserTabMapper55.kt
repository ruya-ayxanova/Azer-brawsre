package com.azer.browser

object AzerBrowserTabMapper55 {

    fun toSnapshot(
        tab: AzerBrowserTab55
    ): AzerBrowserTabSnapshot55 {
        return AzerBrowserTabSnapshot55.from(tab)
    }

    fun toSnapshots(
        tabs: List<AzerBrowserTab55>
    ): List<AzerBrowserTabSnapshot55> {
        return tabs.map { AzerBrowserTabSnapshot55.from(it) }
    }
}

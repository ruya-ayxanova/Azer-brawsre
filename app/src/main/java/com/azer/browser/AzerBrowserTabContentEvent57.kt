package com.azer.browser

sealed class AzerBrowserTabContentEvent57 {

    data class ContentCreated(
        val tabId: String
    ) : AzerBrowserTabContentEvent57()

    data class ContentUpdated(
        val tabId: String
    ) : AzerBrowserTabContentEvent57()

    data class ContentLoading(
        val tabId: String
    ) : AzerBrowserTabContentEvent57()

    data class ContentLoaded(
        val tabId: String
    ) : AzerBrowserTabContentEvent57()

    data class ContentRemoved(
        val tabId: String
    ) : AzerBrowserTabContentEvent57()

    data class TabSwitched(
        val tabId: String
    ) : AzerBrowserTabContentEvent57()
}

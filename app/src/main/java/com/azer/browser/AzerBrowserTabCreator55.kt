package com.azer.browser

class AzerBrowserTabCreator55(
    private val collection: AzerBrowserTabCollection55
) {

    fun create(url: String = ""): AzerBrowserTab55 {
        val tab = AzerBrowserTabFactory55.create(url)
        collection.add(tab)
        return tab
    }
}

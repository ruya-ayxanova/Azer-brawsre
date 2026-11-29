package com.azer.browser

class AzerBrowserTabNavigation59(
    private val registry: AzerBrowserTabWebViewRegistry56
) {
    private val navigation =
        AzerBrowserNavigationFacade58(registry)

    fun open(id: String, url: String): AzerBrowserNavigationResult58 {
        return navigation.navigate(id, url)
    }

    fun back(id: String) = navigation.back(id)

    fun forward(id: String) = navigation.forward(id)

    fun reload(id: String) = navigation.reload(id)

    fun stop(id: String) = navigation.stop(id)

    fun destroy() = navigation.destroy()
}

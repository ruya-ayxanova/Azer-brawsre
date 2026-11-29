package com.azer.browser

class AzerBrowserTabNavigationFacade59(
    registry: AzerBrowserTabWebViewRegistry56
) {

    private val controller =
        AzerBrowserTabNavigationController59(registry)

    fun createTab(id: String, url: String = ""): Boolean =
        controller.create(id, url)

    fun navigate(id: String, url: String): AzerBrowserNavigationResult58 =
        controller.navigate(id, url)

    fun selectTab(id: String): Boolean =
        controller.switchTab(id)

    fun back(id: String): Boolean =
        controller.back(id)

    fun forward(id: String): Boolean =
        controller.forward(id)

    fun reload(id: String): Boolean =
        controller.reload(id)

    fun stop(id: String): Boolean =
        controller.stop(id)

    fun closeTab(id: String): Boolean =
        controller.close(id)

    fun pageStarted(id: String, url: String) =
        controller.pageStarted(id, url)

    fun pageFinished(id: String, url: String) =
        controller.pageFinished(id, url)

    fun updateTitle(id: String, title: String?) =
        controller.updateTitle(id, title)

    fun updateProgress(id: String, progress: Int) =
        controller.updateProgress(id, progress)

    fun getTabs() = controller.getTabs()

    fun destroy() = controller.destroy()
}

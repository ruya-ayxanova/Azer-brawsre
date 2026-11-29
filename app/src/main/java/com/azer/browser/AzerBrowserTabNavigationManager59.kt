package com.azer.browser

class AzerBrowserTabNavigationManager59(
    registry: AzerBrowserTabWebViewRegistry56
) {

    private val coordinator =
        AzerBrowserTabNavigationCoordinator59(registry)

    fun addTab(id: String, url: String = ""): Boolean =
        coordinator.registerTab(id, url)

    fun open(id: String, url: String): AzerBrowserNavigationResult58 =
        coordinator.navigate(id, url)

    fun select(id: String): Boolean =
        coordinator.activate(id)

    fun pageStarted(id: String, url: String) =
        coordinator.pageStarted(id, url)

    fun pageFinished(id: String, url: String) =
        coordinator.pageFinished(id, url)

    fun updateTitle(id: String, title: String?) =
        coordinator.pageTitle(id, title)

    fun updateProgress(id: String, progress: Int) =
        coordinator.updateProgress(id, progress)

    fun close(id: String): Boolean =
        coordinator.closeTab(id)

    fun get(id: String) = coordinator.getTab(id)

    fun getAll() = coordinator.getAllTabs()

    fun destroy() = coordinator.destroy()
}

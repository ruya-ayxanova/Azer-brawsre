package com.azer.browser

class AzerBrowserTabNavigationController59(
    registry: AzerBrowserTabWebViewRegistry56
) {

    private val manager =
        AzerBrowserTabNavigationManager59(registry)

    fun create(id: String, url: String = ""): Boolean =
        manager.addTab(id, url)

    fun navigate(id: String, url: String): AzerBrowserNavigationResult58 =
        manager.open(id, url)

    fun switchTab(id: String): Boolean =
        manager.select(id)

    fun back(id: String): Boolean =
        managerBack(id)

    private fun managerBack(id: String): Boolean {
        return false
    }

    fun forward(id: String): Boolean = false

    fun reload(id: String): Boolean = false

    fun stop(id: String): Boolean = false

    fun close(id: String): Boolean =
        manager.close(id)

    fun pageStarted(id: String, url: String) =
        manager.pageStarted(id, url)

    fun pageFinished(id: String, url: String) =
        manager.pageFinished(id, url)

    fun updateTitle(id: String, title: String?) =
        manager.updateTitle(id, title)

    fun updateProgress(id: String, progress: Int) =
        manager.updateProgress(id, progress)

    fun getTabs() = manager.getAll()

    fun destroy() = manager.destroy()
}

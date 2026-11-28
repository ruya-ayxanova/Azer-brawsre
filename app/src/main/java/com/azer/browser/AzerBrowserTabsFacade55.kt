package com.azer.browser

class AzerBrowserTabsFacade55(
    config: AzerBrowserTabConfig55 =
        AzerBrowserTabConfig55()
) {

    val manager = AzerBrowserTabManager55(config)
    val validator = AzerBrowserTabValidator55(manager)

    fun openNewTab(url: String = ""): AzerBrowserTabSnapshot55? {
        if (!validator.canCreate()) return null

        return manager.newTab(url)?.let {
            AzerBrowserTabSnapshot55.from(it)
        }
    }

    fun select(id: String): Boolean {
        return validator.canSelect(id) &&
                manager.selectTab(id)
    }

    fun close(id: String): Boolean {
        if (!validator.canClose(id)) return false
        return manager.closeTab(id)
    }

    fun getTabs(): List<AzerBrowserTabSnapshot55> {
        return manager.tabs()
    }

    fun getActiveTab(): AzerBrowserTabSnapshot55? {
        return manager.activeTab()
    }

    fun getCount(): Int {
        return manager.tabCount()
    }
}

package com.azer.browser

class AzerBrowserTabLifecycleBackgroundManager60(
    private val store: AzerBrowserTabLifecycleStore60,
    private val updater: AzerBrowserTabLifecycleUpdater60
) {

    fun moveToBackground(id: String): Boolean {
        return updater.background(id)
    }

    fun getBackgroundTabs(): List<AzerBrowserTabLifecycle60> {
        return store.all().filter {
            it.state == AzerBrowserTabLifecycleState60.BACKGROUND
        }
    }
}

package com.azer.browser

class AzerBrowserTabManager55(
    val config: AzerBrowserTabConfig55 =
        AzerBrowserTabConfig55()
) {

    val collection = AzerBrowserTabCollection55()
    val creator = AzerBrowserTabCreator55(collection)
    val closer = AzerBrowserTabCloser55(collection)
    val selector = AzerBrowserTabSelector55(collection)
    val counter = AzerBrowserTabCounter55(collection)
    val updater = AzerBrowserTabUpdater55(collection)
    val lookup = AzerBrowserTabLookup55(collection)
    val sorter = AzerBrowserTabSorter55(collection)
    val eventBus = AzerBrowserTabEventBus55()

    fun newTab(url: String = ""): AzerBrowserTab55? {
        if (counter.isAtLimit(config.maxTabs)) {
            return null
        }

        val tab = creator.create(url)

        selector.select(tab.id)

        eventBus.emit(
            AzerBrowserTabEvent55.TabCreated(
                AzerBrowserTabMapper55.toSnapshot(tab)
            )
        )

        eventBus.emit(
            AzerBrowserTabEvent55.TabSelected(tab.id)
        )

        return tab
    }

    fun selectTab(id: String): Boolean {
        val result = selector.select(id)

        if (result) {
            eventBus.emit(
                AzerBrowserTabEvent55.TabSelected(id)
            )
        }

        return result
    }

    fun closeTab(id: String): Boolean {
        val result = closer.close(id)

        if (result) {
            eventBus.emit(
                AzerBrowserTabEvent55.TabClosed(id)
            )

            if (collection.isEmpty()) {
                selector.clearSelection()
            } else if (selector.getActiveId() == id) {
                val next = collection.getAll().last()
                selector.select(next.id)

                eventBus.emit(
                    AzerBrowserTabEvent55.TabSelected(next.id)
                )
            }
        }

        return result
    }

    fun tabs(): List<AzerBrowserTabSnapshot55> {
        return AzerBrowserTabMapper55.toSnapshots(
            collection.getAll()
        )
    }

    fun activeTab(): AzerBrowserTabSnapshot55? {
        return selector.getActiveTab()?.let {
            AzerBrowserTabSnapshot55.from(it)
        }
    }

    fun tabCount(): Int = counter.count()
}

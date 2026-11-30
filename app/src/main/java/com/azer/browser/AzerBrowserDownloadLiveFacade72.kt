package com.azer.browser

class AzerBrowserDownloadLiveFacade72 {

    private val controller =
        AzerBrowserDownloadLiveController72()

    fun getState(): AzerBrowserDownloadLiveState72 {
        return controller.state()
    }

    fun search(query: String) {
        controller.updateSearch(query)
    }

    fun filter(filter: String) {
        controller.updateFilter(filter)
    }

    fun updateCounts(
        total: Int,
        visible: Int
    ) {
        controller.updateCounts(total, visible)
    }

    fun refreshStarted() {
        controller.refreshStarted()
    }

    fun refreshFinished() {
        controller.refreshFinished()
    }

    fun changed(
        changedIds: Set<Long> = emptySet(),
        removedIds: Set<Long> = emptySet()
    ) {
        controller.notifyItemsChanged(
            changedIds,
            removedIds
        )
    }

    fun attach(
        observer: AzerBrowserDownloadLiveObserver72
    ) {
        controller.register(observer)
    }

    fun detach(
        observer: AzerBrowserDownloadLiveObserver72
    ) {
        controller.unregister(observer)
    }

    fun close() {
        controller.destroy()
    }
}

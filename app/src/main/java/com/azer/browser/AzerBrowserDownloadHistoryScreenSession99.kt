
package com.azer.browser

class AzerBrowserDownloadHistoryScreenSession99(
    val coordinator: AzerBrowserDownloadHistoryScreenCoordinator99
) {
    fun open() {
        coordinator.load()
    }

    fun refresh() {
        coordinator.onRefresh()
    }

    fun search(text: String) {
        coordinator.onSearch(text)
    }

    fun clearSelection() {
        coordinator.onClearSelection()
    }
}

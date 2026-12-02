
package com.azer.browser

class AzerBrowserDownloadHistoryScreenCoordinator99(
    private val loader: AzerBrowserDownloadHistoryLoader99,
    private val deletion: AzerBrowserDownloadHistoryDeletionService99,
    private val stateStore: AzerBrowserDownloadHistoryStateStore99,
    private val queryController: AzerBrowserDownloadHistoryQueryController99,
    private val selection: AzerBrowserDownloadSelectionManager97,
    private val onStateChanged: (AzerBrowserDownloadHistoryScreenState98) -> Unit
) : AzerBrowserDownloadHistoryScreenActions98 {

    private var allItems = emptyList<AzerBrowserDownloadUiItem96>()

    fun currentState(): AzerBrowserDownloadHistoryScreenState98 {
        return stateStore.get()
    }

    fun load() {
        publish(stateStore.get().copy(loading = true, error = null))

        val result = loader.load()

        if (!result.success) {
            publish(
                stateStore.get().copy(
                    loading = false,
                    error = result.error ?: "Yükleme başarısız"
                )
            )
            return
        }

        allItems = result.items
        selection.clear()
        updateVisibleItems()
    }

    override fun onSearch(query: String) {
        queryController.setSearch(query)
        updateVisibleItems()
    }

    override fun onRefresh() {
        load()
    }

    override fun onDelete(id: String) {
        val result = deletion.delete(id)
        if (!result.success) {
            publish(
                stateStore.get().copy(
                    error = result.error ?: "Kayıt silinemedi"
                )
            )
            return
        }

        selection.deselect(id)
        allItems = allItems.filterNot { it.id == id }
        updateVisibleItems()
    }

    override fun onSelect(id: String) {
        selection.toggle(id)
        updateVisibleItems()
    }

    override fun onCategoryChanged(category: String) {
        queryController.setCategory(category)
        updateVisibleItems()
    }

    override fun onSortChanged(sortOrder: String) {
        queryController.setSortOrder(sortOrder)
        updateVisibleItems()
    }

    override fun onClearSelection() {
        selection.clear()
        updateVisibleItems()
    }

    private fun updateVisibleItems() {
        val query = queryController.get().toQuery()
        val result = AzerBrowserDownloadHistoryProcessor97.process(
            source = allItems,
            originalQuery = query
        )

        val summary =
            AzerBrowserDownloadHistorySummaryFactory97.create(allItems)

        val selected = AzerBrowserDownloadSelectionValidator97.retainExisting(
            selection.snapshot(),
            allItems
        )

        publish(
            AzerBrowserDownloadHistoryScreenState98(
                items = result.items,
                loading = false,
                error = null,
                searchText = query.searchText,
                category = query.category,
                sortOrder = query.sortOrder,
                selectedIds = selected.selectedIds,
                summary = summary
            )
        )
    }

    private fun publish(state: AzerBrowserDownloadHistoryScreenState98) {
        stateStore.set(state)
        onStateChanged(state)
    }
}

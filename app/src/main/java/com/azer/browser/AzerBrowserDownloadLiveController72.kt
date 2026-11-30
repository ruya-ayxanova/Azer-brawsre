package com.azer.browser

class AzerBrowserDownloadLiveController72 {

    private val stateStore =
        AzerBrowserDownloadLiveStateStore72()

    private val dispatcher =
        AzerBrowserDownloadLiveDispatcher72()

    fun state(): AzerBrowserDownloadLiveState72 {
        return stateStore.get()
    }

    fun register(
        observer: AzerBrowserDownloadLiveObserver72
    ) {
        dispatcher.register(observer)
    }

    fun unregister(
        observer: AzerBrowserDownloadLiveObserver72
    ) {
        dispatcher.unregister(observer)
    }

    fun updateSearch(query: String) {
        val state = stateStore.update {
            it.copy(query = query)
                .nextRevision()
        }

        dispatcher.dispatch(
            state,
            AzerBrowserDownloadLiveUpdateBatch72(
                fullRefresh = true
            )
        )
    }

    fun updateFilter(filter: String) {
        val state = stateStore.update {
            it.copy(filter = filter.uppercase())
                .nextRevision()
        }

        dispatcher.dispatch(
            state,
            AzerBrowserDownloadLiveUpdateBatch72(
                fullRefresh = true
            )
        )
    }

    fun updateCounts(
        total: Int,
        visible: Int
    ) {
        val state = stateStore.update {
            it.copy(
                totalItems = total,
                visibleItems = visible
            ).nextRevision()
        }

        dispatcher.dispatch(
            state,
            AzerBrowserDownloadLiveUpdateBatch72(
                fullRefresh = false
            )
        )
    }

    fun refreshStarted() {
        val state = stateStore.update {
            it.copy(isRefreshing = true)
                .nextRevision()
        }

        dispatcher.dispatch(
            state,
            AzerBrowserDownloadLiveUpdateBatch72()
        )
    }

    fun refreshFinished() {
        val state = stateStore.update {
            it.copy(isRefreshing = false)
                .nextRevision()
        }

        dispatcher.dispatch(
            state,
            AzerBrowserDownloadLiveUpdateBatch72(
                fullRefresh = true
            )
        )
    }

    fun notifyItemsChanged(
        changedIds: Set<Long> = emptySet(),
        removedIds: Set<Long> = emptySet()
    ) {
        val state = stateStore.update {
            it.nextRevision()
        }

        dispatcher.dispatch(
            state,
            AzerBrowserDownloadLiveUpdateBatch72(
                changedIds = changedIds,
                removedIds = removedIds,
                fullRefresh = changedIds.isEmpty()
            )
        )
    }

    fun destroy() {
        dispatcher.clear()
    }
}

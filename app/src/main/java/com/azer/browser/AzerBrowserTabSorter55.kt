package com.azer.browser

class AzerBrowserTabSorter55(
    private val collection: AzerBrowserTabCollection55
) {

    fun oldestFirst(): List<AzerBrowserTab55> {
        return collection.getAll()
            .sortedBy { it.createdAt }
    }

    fun newestFirst(): List<AzerBrowserTab55> {
        return collection.getAll()
            .sortedByDescending { it.createdAt }
    }
}

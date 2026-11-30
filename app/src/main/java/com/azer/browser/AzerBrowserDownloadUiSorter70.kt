package com.azer.browser

class AzerBrowserDownloadUiSorter70 {

    fun newest(
        items: List<AzerBrowserDownloadUiItem70>
    ) = items.sortedByDescending { it.id }

    fun alphabetical(
        items: List<AzerBrowserDownloadUiItem70>
    ) = items.sortedBy { it.name.lowercase() }

    fun largest(
        items: List<AzerBrowserDownloadUiItem70>
    ) = items.sortedByDescending { it.totalBytes }

    fun completedFirst(
        items: List<AzerBrowserDownloadUiItem70>
    ) = items.sortedWith(
        compareByDescending<AzerBrowserDownloadUiItem70> {
            it.completed
        }.thenByDescending { it.id }
    )
}

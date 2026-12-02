
package com.azer.browser

object AzerBrowserDownloadSelectionValidator97 {

    fun retainExisting(
        selection: AzerBrowserDownloadSelectionState97,
        items: List<AzerBrowserDownloadUiItem96>
    ): AzerBrowserDownloadSelectionState97 {
        val availableIds = items.map { it.id }.toSet()

        return AzerBrowserDownloadSelectionState97(
            selectedIds = selection.selectedIds.intersect(availableIds)
        )
    }
}

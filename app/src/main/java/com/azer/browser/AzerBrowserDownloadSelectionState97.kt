
package com.azer.browser

data class AzerBrowserDownloadSelectionState97(
    val selectedIds: Set<String> = emptySet()
) {
    val selectedCount: Int
        get() = selectedIds.size

    val hasSelection: Boolean
        get() = selectedIds.isNotEmpty()
}

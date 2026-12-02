
package com.azer.browser

class AzerBrowserDownloadSelectionManager97 {

    private val selectedIds = LinkedHashSet<String>()

    fun select(id: String) {
        if (id.isNotBlank()) selectedIds.add(id)
    }

    fun deselect(id: String) {
        selectedIds.remove(id)
    }

    fun toggle(id: String): Boolean {
        if (id.isBlank()) return false

        return if (selectedIds.contains(id)) {
            selectedIds.remove(id)
            false
        } else {
            selectedIds.add(id)
            true
        }
    }

    fun selectAll(items: List<AzerBrowserDownloadUiItem96>) {
        items.mapTo(selectedIds) { it.id }
    }

    fun clear() {
        selectedIds.clear()
    }

    fun contains(id: String): Boolean {
        return selectedIds.contains(id)
    }

    fun snapshot(): AzerBrowserDownloadSelectionState97 {
        return AzerBrowserDownloadSelectionState97(
            selectedIds = selectedIds.toSet()
        )
    }
}

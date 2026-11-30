
package com.azer.browser

class AzerBrowserBookmarkFavorite66(
    private val repository: AzerBrowserBookmarkRepository66
) {

    fun toggle(id: String): Boolean {
        val current = repository.getAll()
        val target = current.bookmarks.find { it.id == id } ?: return false

        val updated = current.copy(
            bookmarks = current.bookmarks.map {
                if (it.id == id) {
                    it.copy(
                        isFavorite = !target.isFavorite,
                        updatedAt = System.currentTimeMillis()
                    )
                } else {
                    it
                }
            },
            savedAt = System.currentTimeMillis()
        )

        return repository.save(updated)
    }

    fun getFavorites(): List<AzerBrowserBookmark66> {
        return repository.getAll().bookmarks.filter { it.isFavorite }
    }
}

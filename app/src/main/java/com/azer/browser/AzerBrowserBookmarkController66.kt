
package com.azer.browser

import java.util.UUID

class AzerBrowserBookmarkController66(
    private val repository: AzerBrowserBookmarkRepository66
) {

    fun add(
        title: String,
        url: String,
        folderId: String? = null
    ): AzerBrowserBookmark66? {
        val current = repository.getAll()

        if (folderId != null &&
            current.folders.none { it.id == folderId }) {
            return null
        }

        val bookmark = AzerBrowserBookmark66(
            id = UUID.randomUUID().toString(),
            title = title.trim().ifBlank { url },
            url = url.trim(),
            folderId = folderId
        )

        if (!AzerBrowserBookmarkValidator66.isValid(bookmark)) {
            return null
        }

        if (current.bookmarks.any { it.url == bookmark.url }) {
            return null
        }

        val updated = current.copy(
            bookmarks = current.bookmarks + bookmark,
            savedAt = System.currentTimeMillis()
        )

        return if (repository.save(updated)) bookmark else null
    }

    fun remove(id: String): Boolean {
        val current = repository.getAll()
        val updatedBookmarks = current.bookmarks.filterNot { it.id == id }

        if (updatedBookmarks.size == current.bookmarks.size) return false

        return repository.save(
            current.copy(
                bookmarks = updatedBookmarks,
                savedAt = System.currentTimeMillis()
            )
        )
    }

    fun update(
        id: String,
        title: String,
        url: String
    ): Boolean {
        val current = repository.getAll()

        val old = current.bookmarks.find { it.id == id } ?: return false

        val updatedBookmark = old.copy(
            title = title.trim().ifBlank { url },
            url = url.trim(),
            updatedAt = System.currentTimeMillis()
        )

        if (!AzerBrowserBookmarkValidator66.isValid(updatedBookmark)) {
            return false
        }

        if (current.bookmarks.any {
                it.id != id && it.url == updatedBookmark.url
            }) {
            return false
        }

        return repository.save(
            current.copy(
                bookmarks = current.bookmarks.map {
                    if (it.id == id) updatedBookmark else it
                },
                savedAt = System.currentTimeMillis()
            )
        )
    }
}

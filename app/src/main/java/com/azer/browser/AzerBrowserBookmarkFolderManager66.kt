
package com.azer.browser

import java.util.UUID

class AzerBrowserBookmarkFolderManager66(
    private val repository: AzerBrowserBookmarkRepository66
) {

    fun create(name: String): AzerBrowserBookmarkFolder66? {
        val cleanName = name.trim()

        if (cleanName.isBlank() || cleanName.length > 100) {
            return null
        }

        val current = repository.getAll()

        if (current.folders.any {
                it.name.equals(cleanName, ignoreCase = true)
            }) {
            return null
        }

        val folder = AzerBrowserBookmarkFolder66(
            id = UUID.randomUUID().toString(),
            name = cleanName
        )

        val updated = current.copy(
            folders = current.folders + folder,
            savedAt = System.currentTimeMillis()
        )

        return if (repository.save(updated)) folder else null
    }

    fun rename(folderId: String, newName: String): Boolean {
        val cleanName = newName.trim()

        if (cleanName.isBlank() || cleanName.length > 100) {
            return false
        }

        val current = repository.getAll()

        if (current.folders.any {
                it.id != folderId &&
                        it.name.equals(cleanName, ignoreCase = true)
            }) {
            return false
        }

        if (current.folders.none { it.id == folderId }) return false

        val updated = current.copy(
            folders = current.folders.map {
                if (it.id == folderId) it.copy(name = cleanName) else it
            },
            savedAt = System.currentTimeMillis()
        )

        return repository.save(updated)
    }

    fun delete(folderId: String): Boolean {
        val current = repository.getAll()

        if (current.folders.none { it.id == folderId }) return false

        val updated = current.copy(
            folders = current.folders.filterNot { it.id == folderId },
            bookmarks = current.bookmarks.map {
                if (it.folderId == folderId) it.copy(folderId = null) else it
            },
            savedAt = System.currentTimeMillis()
        )

        return repository.save(updated)
    }
}

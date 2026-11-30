
package com.azer.browser

class AzerBrowserBookmarkFolderQuery66(
    private val repository: AzerBrowserBookmarkRepository66
) {

    fun getFolderBookmarks(
        folderId: String?
    ): List<AzerBrowserBookmark66> {
        val bookmarks = repository.getAll().bookmarks

        return if (folderId == null) {
            bookmarks.filter { it.folderId == null }
        } else {
            bookmarks.filter { it.folderId == folderId }
        }
    }

    fun getFolderCount(folderId: String): Int {
        return repository.getAll().bookmarks.count {
            it.folderId == folderId
        }
    }
}

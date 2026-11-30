
package com.azer.browser

class AzerBrowserBookmarkManager66(
    private val repository: AzerBrowserBookmarkRepository66,
    private val controller: AzerBrowserBookmarkController66,
    private val favorites: AzerBrowserBookmarkFavorite66,
    private val folders: AzerBrowserBookmarkFolderManager66,
    private val folderQuery: AzerBrowserBookmarkFolderQuery66
) {

    fun all(): List<AzerBrowserBookmark66> {
        return repository.getAll().bookmarks
    }

    fun add(
        title: String,
        url: String,
        folderId: String? = null
    ): AzerBrowserBookmark66? {
        return controller.add(title, url, folderId)
    }

    fun remove(id: String): Boolean {
        return controller.remove(id)
    }

    fun update(
        id: String,
        title: String,
        url: String
    ): Boolean {
        return controller.update(id, title, url)
    }

    fun search(query: String): List<AzerBrowserBookmark66> {
        return AzerBrowserBookmarkSearch66.search(all(), query)
    }

    fun sort(
        mode: AzerBrowserBookmarkSort66
    ): List<AzerBrowserBookmark66> {
        return AzerBrowserBookmarkSorter66.sort(all(), mode)
    }

    fun toggleFavorite(id: String): Boolean {
        return favorites.toggle(id)
    }

    fun favoritesList(): List<AzerBrowserBookmark66> {
        return favorites.getFavorites()
    }

    fun createFolder(name: String): AzerBrowserBookmarkFolder66? {
        return folders.create(name)
    }

    fun renameFolder(id: String, name: String): Boolean {
        return folders.rename(id, name)
    }

    fun deleteFolder(id: String): Boolean {
        return folders.delete(id)
    }

    fun getFolderBookmarks(id: String?): List<AzerBrowserBookmark66> {
        return folderQuery.getFolderBookmarks(id)
    }

    fun foldersList(): List<AzerBrowserBookmarkFolder66> {
        return repository.getAll().folders
    }
}

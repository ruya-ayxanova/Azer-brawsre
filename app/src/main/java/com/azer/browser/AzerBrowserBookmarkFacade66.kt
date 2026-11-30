
package com.azer.browser

import android.content.Context

class AzerBrowserBookmarkFacade66(context: Context) {

    private val repository = AzerBrowserBookmarkRepository66(
        AzerBrowserPersistentBookmarkStore66(context)
    )

    private val controller =
        AzerBrowserBookmarkController66(repository)

    private val favorites =
        AzerBrowserBookmarkFavorite66(repository)

    private val folders =
        AzerBrowserBookmarkFolderManager66(repository)

    private val folderQuery =
        AzerBrowserBookmarkFolderQuery66(repository)

    private val manager = AzerBrowserBookmarkManager66(
        repository,
        controller,
        favorites,
        folders,
        folderQuery
    )

    fun all() = manager.all()

    fun add(
        title: String,
        url: String,
        folderId: String? = null
    ) = manager.add(title, url, folderId)

    fun remove(id: String) = manager.remove(id)

    fun update(
        id: String,
        title: String,
        url: String
    ) = manager.update(id, title, url)

    fun search(query: String) = manager.search(query)

    fun sort(mode: AzerBrowserBookmarkSort66) = manager.sort(mode)

    fun toggleFavorite(id: String) = manager.toggleFavorite(id)

    fun favorites() = manager.favoritesList()

    fun createFolder(name: String) = manager.createFolder(name)

    fun renameFolder(id: String, name: String) =
        manager.renameFolder(id, name)

    fun deleteFolder(id: String) = manager.deleteFolder(id)

    fun folderBookmarks(id: String?) =
        manager.getFolderBookmarks(id)

    fun folders() = manager.foldersList()
}

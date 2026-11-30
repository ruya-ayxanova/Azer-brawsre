
package com.azer.browser

import android.net.Uri

object AzerBrowserBookmarkValidator66 {

    fun isValid(bookmark: AzerBrowserBookmark66): Boolean {
        if (bookmark.id.isBlank()) return false
        if (bookmark.title.length > 2000) return false
        if (bookmark.url.isBlank() || bookmark.url.length > 10000) return false

        val uri = try {
            Uri.parse(bookmark.url)
        } catch (_: Exception) {
            return false
        }

        return uri.scheme in listOf("http", "https")
                && !uri.host.isNullOrBlank()
    }

    fun isValidFolder(folder: AzerBrowserBookmarkFolder66): Boolean {
        return folder.id.isNotBlank() &&
                folder.name.isNotBlank() &&
                folder.name.length <= 100
    }

    fun isValidCollection(
        collection: AzerBrowserBookmarkCollection66
    ): Boolean {
        if (collection.bookmarks.size > 5000) return false
        if (collection.folders.size > 500) return false

        if (collection.bookmarks.any { !isValid(it) }) return false
        if (collection.folders.any { !isValidFolder(it) }) return false

        val bookmarkIds = collection.bookmarks.map { it.id }
        val folderIds = collection.folders.map { it.id }

        if (bookmarkIds.distinct().size != bookmarkIds.size) return false
        if (folderIds.distinct().size != folderIds.size) return false

        return collection.bookmarks.all { bookmark ->
            bookmark.folderId == null || folderIds.contains(bookmark.folderId)
        }
    }
}

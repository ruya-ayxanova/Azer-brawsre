
package com.azer.browser

import org.json.JSONArray
import org.json.JSONObject

object AzerBrowserBookmarkJsonEncoder66 {

    fun encode(collection: AzerBrowserBookmarkCollection66): String {
        val root = JSONObject()
        val bookmarksArray = JSONArray()
        val foldersArray = JSONArray()

        collection.bookmarks.forEach { bookmark ->
            val item = JSONObject()
            item.put("id", bookmark.id)
            item.put("title", bookmark.title)
            item.put("url", bookmark.url)
            item.put("folderId", bookmark.folderId)
            item.put("createdAt", bookmark.createdAt)
            item.put("updatedAt", bookmark.updatedAt)
            item.put("isFavorite", bookmark.isFavorite)
            bookmarksArray.put(item)
        }

        collection.folders.forEach { folder ->
            val item = JSONObject()
            item.put("id", folder.id)
            item.put("name", folder.name)
            item.put("createdAt", folder.createdAt)
            foldersArray.put(item)
        }

        root.put("version", 1)
        root.put("bookmarks", bookmarksArray)
        root.put("folders", foldersArray)
        root.put("savedAt", collection.savedAt)

        return root.toString()
    }
}

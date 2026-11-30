
package com.azer.browser

import org.json.JSONObject

object AzerBrowserBookmarkJsonDecoder66 {

    fun decode(json: String): AzerBrowserBookmarkCollection66? {
        return try {
            val root = JSONObject(json)

            if (root.optInt("version", -1) != 1) return null

            val bookmarksArray = root.optJSONArray("bookmarks")
                ?: return null

            val foldersArray = root.optJSONArray("folders")
                ?: return null

            val bookmarks = mutableListOf<AzerBrowserBookmark66>()
            val folders = mutableListOf<AzerBrowserBookmarkFolder66>()

            for (i in 0 until bookmarksArray.length()) {
                val item = bookmarksArray.optJSONObject(i) ?: continue

                bookmarks.add(
                    AzerBrowserBookmark66(
                        id = item.optString("id"),
                        title = item.optString("title"),
                        url = item.optString("url"),
                        folderId = item.optString("folderId")
                            .takeIf { it.isNotBlank() && it != "null" },
                        createdAt = item.optLong("createdAt"),
                        updatedAt = item.optLong("updatedAt"),
                        isFavorite = item.optBoolean("isFavorite")
                    )
                )
            }

            for (i in 0 until foldersArray.length()) {
                val item = foldersArray.optJSONObject(i) ?: continue

                folders.add(
                    AzerBrowserBookmarkFolder66(
                        id = item.optString("id"),
                        name = item.optString("name"),
                        createdAt = item.optLong("createdAt")
                    )
                )
            }

            val collection = AzerBrowserBookmarkCollection66(
                bookmarks = bookmarks,
                folders = folders,
                savedAt = root.optLong("savedAt")
            )

            if (AzerBrowserBookmarkValidator66.isValidCollection(collection)) {
                collection
            } else {
                null
            }
        } catch (_: Exception) {
            null
        }
    }
}

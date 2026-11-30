
package com.azer.browser

enum class AzerBrowserBookmarkSort66 {
    TITLE,
    NEWEST,
    OLDEST,
    FAVORITES
}

object AzerBrowserBookmarkSorter66 {

    fun sort(
        bookmarks: List<AzerBrowserBookmark66>,
        mode: AzerBrowserBookmarkSort66
    ): List<AzerBrowserBookmark66> {
        return when (mode) {
            AzerBrowserBookmarkSort66.TITLE ->
                bookmarks.sortedBy { it.title.lowercase() }

            AzerBrowserBookmarkSort66.NEWEST ->
                bookmarks.sortedByDescending { it.createdAt }

            AzerBrowserBookmarkSort66.OLDEST ->
                bookmarks.sortedBy { it.createdAt }

            AzerBrowserBookmarkSort66.FAVORITES ->
                bookmarks.sortedWith(
                    compareByDescending<AzerBrowserBookmark66> { it.isFavorite }
                        .thenBy { it.title.lowercase() }
                )
        }
    }
}

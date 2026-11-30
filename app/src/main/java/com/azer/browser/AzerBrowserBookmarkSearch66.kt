
package com.azer.browser

object AzerBrowserBookmarkSearch66 {

    fun search(
        bookmarks: List<AzerBrowserBookmark66>,
        query: String
    ): List<AzerBrowserBookmark66> {
        val term = query.trim()

        if (term.isEmpty()) return bookmarks

        return bookmarks.filter {
            it.title.contains(term, ignoreCase = true) ||
                    it.url.contains(term, ignoreCase = true)
        }
    }
}

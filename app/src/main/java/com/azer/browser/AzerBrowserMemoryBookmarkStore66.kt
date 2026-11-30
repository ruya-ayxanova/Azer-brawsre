
package com.azer.browser

class AzerBrowserMemoryBookmarkStore66 :
    AzerBrowserBookmarkStore66 {

    private var collection = AzerBrowserBookmarkCollection66(
        bookmarks = emptyList(),
        folders = emptyList()
    )

    override fun load(): AzerBrowserBookmarkCollection66 {
        return collection
    }

    override fun save(collection: AzerBrowserBookmarkCollection66) {
        require(AzerBrowserBookmarkValidator66.isValidCollection(collection))
        this.collection = collection
    }

    override fun clear() {
        collection = AzerBrowserBookmarkCollection66(
            bookmarks = emptyList(),
            folders = emptyList()
        )
    }
}



package com.azer.browser

class AzerBrowserBookmarkRepository66(
    private val store: AzerBrowserBookmarkStore66
) {

    fun getAll(): AzerBrowserBookmarkCollection66 {
        return store.load()
    }

    fun save(collection: AzerBrowserBookmarkCollection66): Boolean {
        if (!AzerBrowserBookmarkValidator66.isValidCollection(collection)) {
            return false
        }

        return try {
            store.save(collection)
            true
        } catch (_: Exception) {
            false
        }
    }

    fun clear() {
        store.clear()
    }
}

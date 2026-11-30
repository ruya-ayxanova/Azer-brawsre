
package com.azer.browser

import android.content.Context

class AzerBrowserPersistentBookmarkStore66(
    context: Context
) : AzerBrowserBookmarkStore66 {

    private val preferences = context.applicationContext
        .getSharedPreferences(
            "azer_browser_bookmarks_66",
            Context.MODE_PRIVATE
        )

    override fun load(): AzerBrowserBookmarkCollection66 {
        val json = preferences.getString("collection", null)
            ?: return emptyCollection()

        return AzerBrowserBookmarkJsonDecoder66.decode(json)
            ?: emptyCollection()
    }

    override fun save(collection: AzerBrowserBookmarkCollection66) {
        require(AzerBrowserBookmarkValidator66.isValidCollection(collection))

        val json = AzerBrowserBookmarkJsonEncoder66.encode(collection)

        check(
            preferences.edit()
                .putString("collection", json)
                .commit()
        ) {
            "Yer imleri kaydedilemedi."
        }
    }

    override fun clear() {
        preferences.edit().remove("collection").apply()
    }

    private fun emptyCollection() =
        AzerBrowserBookmarkCollection66(
            bookmarks = emptyList(),
            folders = emptyList()
        )
}


package com.azer.browser

sealed class AzerBrowserBookmarkEvent66 {

    data class Added(
        val bookmark: AzerBrowserBookmark66
    ) : AzerBrowserBookmarkEvent66()

    data class Removed(
        val bookmarkId: String
    ) : AzerBrowserBookmarkEvent66()

    data class Updated(
        val bookmarkId: String
    ) : AzerBrowserBookmarkEvent66()

    data class FavoriteChanged(
        val bookmarkId: String
    ) : AzerBrowserBookmarkEvent66()

    data class FolderChanged(
        val folderId: String
    ) : AzerBrowserBookmarkEvent66()
}

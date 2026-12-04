package com.azer.browser

import android.content.Context

object BookmarkFactory {

    fun create(
        context: Context,
        onOpenUrl: (String) -> Unit
    ): BookmarkController {
        val storage = BookmarkStorage(context)

        return BookmarkController(
            context,
            BookmarkRepository(storage),
            BookmarkFolderRepository(storage),
            onOpenUrl
        )
    }
}

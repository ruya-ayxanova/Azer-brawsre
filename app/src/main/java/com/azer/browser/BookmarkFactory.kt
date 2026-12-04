package com.azer.browser

import android.content.Context

object BookmarkFactory {

    // NOT: Repository constructor'ları farklıysa (singleton vb.) burayı uyarlayın.
    fun create(
        context: Context,
        onOpenUrl: (String) -> Unit
    ): BookmarkController {
        return BookmarkController(
            context,
            BookmarkRepository(context),
            BookmarkFolderRepository(context),
            onOpenUrl
        )
    }
}

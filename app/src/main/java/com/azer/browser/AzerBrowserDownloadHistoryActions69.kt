package com.azer.browser

import android.content.Context

class AzerBrowserDownloadHistoryActions69(
    context: Context
) {
    private val opener =
        AzerBrowserDownloadFileOpener69(context)

    private val remover =
        AzerBrowserDownloadRemover69(context)

    private val exists =
        AzerBrowserDownloadFileExists69(context)

    fun open(id: Long): Boolean {
        if (!exists.exists(id)) return false
        return opener.open(id)
    }

    fun delete(id: Long): Boolean {
        return remover.remove(id)
    }

    fun isFileAvailable(id: Long): Boolean {
        return exists.exists(id)
    }
}

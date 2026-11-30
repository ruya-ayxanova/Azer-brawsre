package com.azer.browser

import android.app.DownloadManager
import android.content.Context

class AzerBrowserDownloadRemover69(context: Context) {

    private val manager =
        context.getSystemService(Context.DOWNLOAD_SERVICE)
            as DownloadManager

    fun remove(id: Long): Boolean {
        return try {
            manager.remove(id) > 0
        } catch (_: Exception) {
            false
        }
    }

    fun removeAll(ids: List<Long>): Int {
        var removed = 0

        ids.forEach { id ->
            if (remove(id)) removed++
        }

        return removed
    }
}

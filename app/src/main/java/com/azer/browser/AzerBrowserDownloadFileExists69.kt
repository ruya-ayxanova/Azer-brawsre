package com.azer.browser

import android.app.DownloadManager
import android.content.Context

class AzerBrowserDownloadFileExists69(context: Context) {

    private val manager =
        context.getSystemService(Context.DOWNLOAD_SERVICE)
            as DownloadManager

    fun exists(id: Long): Boolean {
        return try {
            val uri = manager.getUriForDownloadedFile(id)
            uri != null
        } catch (_: Exception) {
            false
        }
    }
}

package com.azer.browser

import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.widget.Toast

class AzerBrowserDownloadFileOpener69(
    private val context: Context
) {
    private val manager =
        context.getSystemService(Context.DOWNLOAD_SERVICE)
            as DownloadManager

    fun open(id: Long): Boolean {
        return try {
            val uri = manager.getUriForDownloadedFile(id)
                ?: return false

            val mime = manager.getMimeTypeForDownloadedFile(id)
                ?: "*/*"

            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, mime)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }

            context.startActivity(intent)
            true
        } catch (e: Exception) {
            Toast.makeText(
                context,
                "Dosya açılamadı: ${e.message}",
                Toast.LENGTH_SHORT
            ).show()
            false
        }
    }
}

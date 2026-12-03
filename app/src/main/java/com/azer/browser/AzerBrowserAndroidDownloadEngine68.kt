package com.azer.browser

import android.app.DownloadManager
import android.content.Context
import android.net.Uri
import android.os.Environment

class AzerBrowserAndroidDownloadEngine68(
    context: Context
) : AzerBrowserDownloadEngine68 {

    private val appContext = context.applicationContext

    private val downloadManager =
        appContext.getSystemService(Context.DOWNLOAD_SERVICE)
                as? DownloadManager

    override fun start(
        request: AzerBrowserDownloadRequest68
    ): AzerBrowserDownloadEngineResult68 {

        val manager = downloadManager
            ?: return AzerBrowserDownloadEngineResult68.Error(
                "Android indirme servisi bulunamadı."
            )

        val validation =
            AzerBrowserDownloadRequestValidator68.validate(request)

        if (validation != null) {
            return AzerBrowserDownloadEngineResult68.Error(validation)
        }

        return try {
            val fileName =
                AzerBrowserDownloadFileName68.sanitize(request.fileName)

            val downloadRequest = DownloadManager.Request(
                Uri.parse(request.url.trim())
            )

            downloadRequest.setTitle(fileName)
            downloadRequest.setDescription(request.description)
            downloadRequest.setNotificationVisibility(
                DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED
            )
            downloadRequest.setAllowedOverMetered(request.allowMetered)
            downloadRequest.setAllowedOverRoaming(request.allowRoaming)
            downloadRequest.setDestinationInExternalPublicDir(
                Environment.DIRECTORY_DOWNLOADS,
                fileName
            )

            request.mimeType?.let {
                downloadRequest.setMimeType(it)
            }

            val id = manager.enqueue(downloadRequest)

            AzerBrowserDownloadEngineResult68.Started(
                systemDownloadId = id,
                fileName = fileName
            )
        } catch (e: Exception) {
            AzerBrowserDownloadEngineResult68.Error(
                e.message ?: "İndirme başlatılamadı."
            )
        }
    }

    override fun cancel(systemDownloadId: Long): Boolean {
        val removed = downloadManager?.remove(systemDownloadId) ?: 0
        return removed > 0
    }

    override fun query(
        systemDownloadId: Long
    ): AzerBrowserDownloadEngineInfo68? {

        val manager = downloadManager ?: return null

        val query = DownloadManager.Query()
            .setFilterById(systemDownloadId)

        val cursor = manager.query(query) ?: return null

        cursor.use {
            if (!it.moveToFirst()) return null

            fun getLong(column: String): Long {
                val index = it.getColumnIndex(column)
                return if (index >= 0) it.getLong(index) else -1L
            }

            fun getString(column: String): String? {
                val index = it.getColumnIndex(column)
                return if (index >= 0) it.getString(index) else null
            }

            return AzerBrowserDownloadEngineInfo68(
                id = systemDownloadId,
                status = getLong(DownloadManager.COLUMN_STATUS).toInt(),
                reason = getLong(DownloadManager.COLUMN_REASON).toInt(),
                downloadedBytes = getLong(
                    DownloadManager.COLUMN_BYTES_DOWNLOADED_SO_FAR
                ),
                totalBytes = getLong(
                    DownloadManager.COLUMN_TOTAL_SIZE_BYTES
                ),
                localUri = getString(DownloadManager.COLUMN_LOCAL_URI),
                fileName = getString(DownloadManager.COLUMN_TITLE)
            )
        }
    }
}

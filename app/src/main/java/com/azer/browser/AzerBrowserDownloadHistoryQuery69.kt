package com.azer.browser

import android.app.DownloadManager
import android.content.Context

class AzerBrowserDownloadHistoryQuery69(context: Context) {

    private val manager =
        context.getSystemService(Context.DOWNLOAD_SERVICE) as DownloadManager

    fun getAll(): List<AzerBrowserDownloadHistoryItem69> {
        val result = mutableListOf<AzerBrowserDownloadHistoryItem69>()

        val cursor = manager.query(
            DownloadManager.Query().setFilterById()
        ) ?: return result

        cursor.use {
            while (it.moveToNext()) {
                val id = it.getLong(
                    it.getColumnIndexOrThrow(
                        DownloadManager.COLUMN_ID
                    )
                )

                val title = it.getString(
                    it.getColumnIndexOrThrow(
                        DownloadManager.COLUMN_TITLE
                    )
                ) ?: "Dosya"

                val fileName = it.getString(
                    it.getColumnIndexOrThrow(
                        DownloadManager.COLUMN_LOCAL_FILENAME
                    )
                ) ?: title

                val uri = it.getString(
                    it.getColumnIndexOrThrow(
                        DownloadManager.COLUMN_LOCAL_URI
                    )
                )

                val mime = it.getString(
                    it.getColumnIndexOrThrow(
                        DownloadManager.COLUMN_MEDIA_TYPE
                    )
                ) ?: "application/octet-stream"

                val status = it.getInt(
                    it.getColumnIndexOrThrow(
                        DownloadManager.COLUMN_STATUS
                    )
                )

                val total = it.getLong(
                    it.getColumnIndexOrThrow(
                        DownloadManager.COLUMN_TOTAL_SIZE_BYTES
                    )
                )

                val downloaded = it.getLong(
                    it.getColumnIndexOrThrow(
                        DownloadManager.COLUMN_BYTES_DOWNLOADED_SO_FAR
                    )
                )

                val date = it.getLong(
                    it.getColumnIndexOrThrow(
                        DownloadManager.COLUMN_LAST_MODIFIED_TIMESTAMP
                    )
                )

                val reason = it.getInt(
                    it.getColumnIndexOrThrow(
                        DownloadManager.COLUMN_REASON
                    )
                )

                result.add(
                    AzerBrowserDownloadHistoryItem69(
                        id = id,
                        title = title,
                        fileName = fileName,
                        uri = uri,
                        mimeType = mime,
                        status = status,
                        totalBytes = total,
                        downloadedBytes = downloaded,
                        createdAt = date,
                        reason = reason
                    )
                )
            }
        }

        return result.sortedByDescending { it.createdAt }
    }
}

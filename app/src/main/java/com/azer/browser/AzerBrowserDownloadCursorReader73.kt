package com.azer.browser

import android.app.DownloadManager
import android.database.Cursor

object AzerBrowserDownloadCursorReader73 {

    private fun string(
        cursor: Cursor,
        column: String
    ): String {
        val index = cursor.getColumnIndex(column)
        return if (index >= 0 && !cursor.isNull(index)) {
            cursor.getString(index).orEmpty()
        } else ""
    }

    private fun long(
        cursor: Cursor,
        column: String
    ): Long {
        val index = cursor.getColumnIndex(column)
        return if (index >= 0 && !cursor.isNull(index)) {
            cursor.getLong(index)
        } else 0L
    }

    fun read(cursor: Cursor): List<AzerBrowserDownloadSource73> {
        val result = mutableListOf<AzerBrowserDownloadSource73>()

        val idIndex = cursor.getColumnIndex(DownloadManager.COLUMN_ID)
        if (idIndex < 0) return result

        while (cursor.moveToNext()) {
            result.add(
                AzerBrowserDownloadSource73(
                    systemId = cursor.getLong(idIndex),
                    title = string(cursor, DownloadManager.COLUMN_TITLE),
                    description = string(cursor, DownloadManager.COLUMN_DESCRIPTION),
                    uri = string(cursor, DownloadManager.COLUMN_URI),
                    localUri = string(cursor, DownloadManager.COLUMN_LOCAL_URI)
                        .takeIf { it.isNotBlank() },
                    mimeType = string(cursor, DownloadManager.COLUMN_MEDIA_TYPE)
                        .takeIf { it.isNotBlank() },
                    status = long(cursor, DownloadManager.COLUMN_STATUS).toInt(),
                    reason = long(cursor, DownloadManager.COLUMN_REASON).toInt(),
                    downloadedBytes = long(
                        cursor,
                        DownloadManager.COLUMN_BYTES_DOWNLOADED_SO_FAR
                    ),
                    totalBytes = long(
                        cursor,
                        DownloadManager.COLUMN_TOTAL_SIZE_BYTES
                    ),
                    lastModified = long(
                        cursor,
                        DownloadManager.COLUMN_LAST_MODIFIED_TIMESTAMP
                    )
                )
            )
        }

        return result
    }
}

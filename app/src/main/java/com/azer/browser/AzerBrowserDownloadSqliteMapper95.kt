package com.azer.browser

import android.database.Cursor

object AzerBrowserDownloadSqliteMapper95 {

    fun fromCursor(
        cursor: Cursor
    ): AzerBrowserDownloadPersistentRecord94 {

        return AzerBrowserDownloadPersistentRecord94(
            id = cursor.getString(cursor.getColumnIndexOrThrow("id")),
            url = cursor.getString(cursor.getColumnIndexOrThrow("url")),
            fileName = cursor.getString(
                cursor.getColumnIndexOrThrow("file_name")
            ),
            destinationPath = cursor.getString(
                cursor.getColumnIndexOrThrow("destination_path")
            ),
            mimeType = cursor.getString(
                cursor.getColumnIndexOrThrow("mime_type")
            ),
            status = cursor.getString(
                cursor.getColumnIndexOrThrow("status")
            ),
            downloadedBytes = cursor.getLong(
                cursor.getColumnIndexOrThrow("downloaded_bytes")
            ),
            totalBytes = cursor.getLong(
                cursor.getColumnIndexOrThrow("total_bytes")
            ),
            createdAt = cursor.getLong(
                cursor.getColumnIndexOrThrow("created_at")
            ),
            updatedAt = cursor.getLong(
                cursor.getColumnIndexOrThrow("updated_at")
            ),
            error = cursor.getString(
                cursor.getColumnIndexOrThrow("error")
            )
        )
    }
}

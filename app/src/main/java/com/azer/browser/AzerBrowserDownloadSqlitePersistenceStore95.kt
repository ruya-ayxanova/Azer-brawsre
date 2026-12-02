package com.azer.browser

import android.content.ContentValues
import android.database.sqlite.SQLiteDatabase

class AzerBrowserDownloadSqlitePersistenceStore95(
    private val helper: AzerBrowserDownloadDatabaseHelper95
) : AzerBrowserDownloadPersistenceStore94 {

    override fun save(record: AzerBrowserDownloadPersistentRecord94) {
        val values = ContentValues().apply {
            put("id", record.id)
            put("url", record.url)
            put("file_name", record.fileName)
            put("destination_path", record.destinationPath)
            put("mime_type", record.mimeType)
            put("status", record.status)
            put("downloaded_bytes", record.downloadedBytes)
            put("total_bytes", record.totalBytes)
            put("created_at", record.createdAt)
            put("updated_at", record.updatedAt)
            put("error", record.error)
        }

        helper.writableDatabase.insertWithOnConflict(
            "downloads",
            null,
            values,
            SQLiteDatabase.CONFLICT_REPLACE
        )
    }

    override fun get(id: String): AzerBrowserDownloadPersistentRecord94? {
        val cursor = helper.readableDatabase.query(
            "downloads",
            null,
            "id = ?",
            arrayOf(id),
            null,
            null,
            null
        )

        cursor.use {
            if (!it.moveToFirst()) return null
            return AzerBrowserDownloadSqliteMapper95.fromCursor(it)
        }
    }

    override fun getAll(): List<AzerBrowserDownloadPersistentRecord94> {
        val result = mutableListOf<AzerBrowserDownloadPersistentRecord94>()

        val cursor = helper.readableDatabase.query(
            "downloads",
            null,
            null,
            null,
            null,
            null,
            "updated_at DESC"
        )

        cursor.use {
            while (it.moveToNext()) {
                result.add(
                    AzerBrowserDownloadSqliteMapper95.fromCursor(it)
                )
            }
        }

        return result
    }

    override fun delete(id: String): Boolean {
        return helper.writableDatabase.delete(
            "downloads",
            "id = ?",
            arrayOf(id)
        ) > 0
    }

    override fun clear() {
        helper.writableDatabase.delete("downloads", null, null)
    }

    override fun count(): Int {
        val cursor = helper.readableDatabase.rawQuery(
            "SELECT COUNT(*) FROM downloads",
            null
        )

        cursor.use {
            return if (it.moveToFirst()) it.getInt(0) else 0
        }
    }
}

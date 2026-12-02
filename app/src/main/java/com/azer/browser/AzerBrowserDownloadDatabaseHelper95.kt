package com.azer.browser

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class AzerBrowserDownloadDatabaseHelper95(
    context: Context
) : SQLiteOpenHelper(
    context.applicationContext,
    "azer_downloads.db",
    null,
    1
) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE downloads (
                id TEXT PRIMARY KEY NOT NULL,
                url TEXT NOT NULL,
                file_name TEXT NOT NULL,
                destination_path TEXT NOT NULL,
                mime_type TEXT NOT NULL,
                status TEXT NOT NULL,
                downloaded_bytes INTEGER NOT NULL,
                total_bytes INTEGER NOT NULL,
                created_at INTEGER NOT NULL,
                updated_at INTEGER NOT NULL,
                error TEXT
            )
            """.trimIndent()
        )

        db.execSQL(
            "CREATE INDEX idx_downloads_updated ON downloads(updated_at)"
        )
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        // Gelecekteki veritabanı yükseltmeleri burada yapılacak.
    }
}

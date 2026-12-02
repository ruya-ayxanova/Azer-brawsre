package com.azer.browser

import android.database.sqlite.SQLiteDatabase

object AzerBrowserDownloadSqliteTransaction95 {

    fun execute(
        database: SQLiteDatabase,
        operation: () -> Unit
    ) {
        database.beginTransaction()

        try {
            operation()
            database.setTransactionSuccessful()
        } finally {
            database.endTransaction()
        }
    }
}

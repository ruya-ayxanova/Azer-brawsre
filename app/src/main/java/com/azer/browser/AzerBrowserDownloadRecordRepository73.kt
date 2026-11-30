package com.azer.browser

import android.app.DownloadManager
import android.content.Context

class AzerBrowserDownloadRecordRepository73(
    context: Context
) {

    private val manager =
        context.applicationContext.getSystemService(
            Context.DOWNLOAD_SERVICE
        ) as DownloadManager

    fun loadAll(): List<AzerBrowserDownloadRecord73> {
        val cursor = manager.query(DownloadManager.Query())

        return cursor?.use {
            AzerBrowserDownloadCursorReader73.read(it)
                .map(AzerBrowserDownloadRecordMapper73::map)
        } ?: emptyList()
    }

    fun loadById(id: Long): AzerBrowserDownloadRecord73? {
        val query = DownloadManager.Query().setFilterById(id)
        val cursor = manager.query(query)

        return cursor?.use {
            val sources = AzerBrowserDownloadCursorReader73.read(it)
            sources.firstOrNull()?.let(
                AzerBrowserDownloadRecordMapper73::map
            )
        }
    }
}

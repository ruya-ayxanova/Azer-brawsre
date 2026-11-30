
package com.azer.browser

interface AzerBrowserDownloadStore67 {
    fun getAll(): List<AzerBrowserDownloadItem67>
    fun getById(id: String): AzerBrowserDownloadItem67?
    fun insert(item: AzerBrowserDownloadItem67)
    fun update(item: AzerBrowserDownloadItem67)
    fun remove(id: String)
    fun clear()
}

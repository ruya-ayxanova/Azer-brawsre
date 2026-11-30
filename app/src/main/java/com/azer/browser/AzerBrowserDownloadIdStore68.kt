
package com.azer.browser

interface AzerBrowserDownloadIdStore68 {
    fun save(mapping: AzerBrowserDownloadIdMapping68)
    fun getByBrowserId(browserId: String): AzerBrowserDownloadIdMapping68?
    fun getBySystemId(systemId: Long): AzerBrowserDownloadIdMapping68?
    fun getAll(): List<AzerBrowserDownloadIdMapping68>
    fun remove(browserId: String)
    fun clear()
}

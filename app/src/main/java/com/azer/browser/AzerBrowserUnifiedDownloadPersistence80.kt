package com.azer.browser

interface AzerBrowserUnifiedDownloadPersistence80 {

    fun save(record: AzerBrowserUnifiedDownloadRecord80)

    fun loadAll(): List<AzerBrowserUnifiedDownloadRecord80>

    fun delete(id: String)

    fun clear()
}

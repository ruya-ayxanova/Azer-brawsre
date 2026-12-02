package com.azer.browser

interface AzerBrowserDownloadPersistenceStore94 {

    fun save(record: AzerBrowserDownloadPersistentRecord94)

    fun get(id: String): AzerBrowserDownloadPersistentRecord94?

    fun getAll(): List<AzerBrowserDownloadPersistentRecord94>

    fun delete(id: String): Boolean

    fun clear()

    fun count(): Int
}

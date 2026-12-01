package com.azer.browser

import java.io.File

class AzerBrowserDownloadPersistenceFacade79(
    directory: File,
    config: AzerBrowserDownloadPersistenceConfig79 =
        AzerBrowserDownloadPersistenceConfig79()
) {

    private val controller =
        AzerBrowserDownloadPersistenceFactory79.create(
            directory,
            config
        )

    fun save(): AzerBrowserDownloadPersistenceResult79 {
        return controller.saveAll()
    }

    fun restore(): AzerBrowserDownloadPersistentSnapshot79 {
        return controller.restore()
    }

    fun add(record: AzerBrowserDownloadPersistentRecord79) {
        controller.add(record)
    }

    fun update(record: AzerBrowserDownloadPersistentRecord79) {
        controller.update(record)
    }

    fun remove(id: String) {
        controller.remove(id)
    }

    fun get(id: String): AzerBrowserDownloadPersistentRecord79? {
        return controller.get(id)
    }

    fun all(): List<AzerBrowserDownloadPersistentRecord79> {
        return controller.all()
    }

    fun clear() {
        controller.clear()
    }
}

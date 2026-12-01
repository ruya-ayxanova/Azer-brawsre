package com.azer.browser

import java.io.File

class AzerBrowserDownloadPersistenceFile79(
    directory: File,
    config: AzerBrowserDownloadPersistenceConfig79
) {
    val dataFile = File(directory, config.fileName)
    val temporaryFile = File(directory, config.fileName + ".tmp")
    val backupFile = File(directory, config.fileName + ".bak")

    fun ensureDirectory() {
        val parent = dataFile.parentFile ?: return

        if (!parent.exists() && !parent.mkdirs()) {
            throw IllegalStateException(
                "Kayıt klasörü oluşturulamadı."
            )
        }
    }
}

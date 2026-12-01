package com.azer.browser

class AzerBrowserDownloadPersistenceWriter79(
    private val files: AzerBrowserDownloadPersistenceFile79
) {

    fun write(
        snapshot: AzerBrowserDownloadPersistentSnapshot79
    ) {

        files.ensureDirectory()

        val json =
            AzerBrowserDownloadPersistenceJson79.encode(snapshot)

        files.temporaryFile.writeText(json)

        if (files.dataFile.exists()) {
            files.backupFile.delete()

            if (!files.dataFile.renameTo(files.backupFile)) {
                files.dataFile.copyTo(
                    files.backupFile,
                    overwrite = true
                )
            }
        }

        if (!files.temporaryFile.renameTo(files.dataFile)) {

            files.temporaryFile.copyTo(
                files.dataFile,
                overwrite = true
            )

            files.temporaryFile.delete()
        }
    }
}

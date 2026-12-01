package com.azer.browser

class AzerBrowserDownloadPersistenceReader79(
    private val files: AzerBrowserDownloadPersistenceFile79
) {

    fun read(): AzerBrowserDownloadPersistentSnapshot79? {

        val candidates = listOf(
            files.dataFile,
            files.backupFile
        )

        for (file in candidates) {

            if (!file.exists()) continue

            try {
                val text = file.readText()

                return AzerBrowserDownloadPersistenceJson79.decode(
                    text
                )
            } catch (_: Exception) {
                // Bozuk ana kayıt varsa yedek denenir.
            }
        }

        return null
    }
}

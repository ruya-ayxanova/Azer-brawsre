package com.azer.browser

class AzerBrowserDownloadPersistenceRepository79(
    private val reader: AzerBrowserDownloadPersistenceReader79,
    private val writer: AzerBrowserDownloadPersistenceWriter79
) {

    @Synchronized
    fun save(
        records: List<AzerBrowserDownloadPersistentRecord79>
    ): AzerBrowserDownloadPersistenceResult79 {

        return try {

            val snapshot =
                AzerBrowserDownloadPersistentSnapshot79(
                    records = records,
                    savedAt = System.currentTimeMillis()
                )

            writer.write(snapshot)

            AzerBrowserDownloadPersistenceResult79(
                success = true,
                recordCount = records.size,
                message = "İndirme kayıtları saklandı."
            )

        } catch (e: Exception) {

            AzerBrowserDownloadPersistenceResult79(
                success = false,
                recordCount = records.size,
                message = e.message ?: "Kayıt başarısız."
            )
        }
    }

    @Synchronized
    fun load(): AzerBrowserDownloadPersistentSnapshot79? {
        return reader.read()
    }
}


package com.azer.browser

class AzerBrowserDownloadHistoryDeletionService99(
    private val source: AzerBrowserDownloadHistoryDataSource99
) {

    fun delete(id: String): AzerBrowserDownloadHistoryDeleteResult99 {
        if (id.isBlank()) {
            return AzerBrowserDownloadHistoryDeleteResult99(
                id = id,
                success = false,
                error = "Kayıt kimliği boş olamaz"
            )
        }

        return try {
            val deleted = source.deleteItem(id)

            AzerBrowserDownloadHistoryDeleteResult99(
                id = id,
                success = deleted,
                error = if (deleted) null else "Kayıt silinemedi"
            )
        } catch (error: Exception) {
            AzerBrowserDownloadHistoryDeleteResult99(
                id = id,
                success = false,
                error = error.message ?: "Silme işlemi başarısız"
            )
        }
    }
}

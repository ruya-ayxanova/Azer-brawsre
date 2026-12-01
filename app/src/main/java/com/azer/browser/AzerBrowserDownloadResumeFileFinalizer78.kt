package com.azer.browser

import java.io.File

class AzerBrowserDownloadResumeFileFinalizer78 {

    fun finalizeDownload(
        partial: File,
        completed: File
    ): File {

        if (!partial.exists()) {
            throw IllegalStateException(
                "Geçici indirme dosyası bulunamadı."
            )
        }

        if (completed.exists() && !completed.delete()) {
            throw IllegalStateException(
                "Eski dosya silinemedi."
            )
        }

        if (!partial.renameTo(completed)) {
            partial.copyTo(completed, overwrite = true)

            if (!partial.delete()) {
                throw IllegalStateException(
                    "Geçici dosya silinemedi."
                )
            }
        }

        return completed
    }
}

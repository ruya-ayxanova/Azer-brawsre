package com.azer.browser

import java.io.File

class AzerBrowserDownloadResumeFile78(
    private val directory: File
) {

    fun partial(fileName: String): File {
        return File(directory, safeName(fileName) + ".part")
    }

    fun completed(fileName: String): File {
        return File(directory, safeName(fileName))
    }

    fun metadata(fileName: String): File {
        return File(directory, safeName(fileName) + ".resume")
    }

    fun ensureDirectory() {
        if (!directory.exists() && !directory.mkdirs()) {
            throw IllegalStateException(
                "İndirme klasörü oluşturulamadı."
            )
        }
    }

    fun safeName(name: String): String {
        return name
            .replace(Regex("[\\\\/:*?\"<>|]"), "_")
            .trim()
            .trim('.')
            .ifBlank { "download_file" }
    }
}

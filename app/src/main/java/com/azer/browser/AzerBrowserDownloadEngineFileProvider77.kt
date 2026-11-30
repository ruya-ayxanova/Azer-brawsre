package com.azer.browser

import java.io.File

class AzerBrowserDownloadEngineFileProvider77 {

    fun prepare(
        request: AzerBrowserDownloadEngineRequest77
    ): File {

        val directory = File(request.destinationPath)

        if (!directory.exists() && !directory.mkdirs()) {
            throw IllegalStateException(
                "İndirme klasörü oluşturulamadı."
            )
        }

        val safeName =
            AzerBrowserDownloadEngineFileName77.sanitize(
                request.fileName
            )

        return File(directory, safeName)
    }
}

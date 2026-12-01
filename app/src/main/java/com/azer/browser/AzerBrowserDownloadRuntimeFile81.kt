package com.azer.browser

import java.io.File

object AzerBrowserDownloadRuntimeFile81 {

    fun prepare(
        request: AzerBrowserUnifiedDownloadRequest80
    ): File {

        val target = File(request.destinationPath)

        val parent = target.parentFile
            ?: throw IllegalArgumentException("Kayıt klasörü bulunamadı")

        if (!parent.exists() && !parent.mkdirs()) {
            throw IllegalStateException("Klasör oluşturulamadı")
        }

        if (target.exists()) {
            throw IllegalStateException("Dosya zaten mevcut")
        }

        return target
    }

    fun temporary(target: File): File {
        return File(target.parentFile, target.name + ".part")
    }
}

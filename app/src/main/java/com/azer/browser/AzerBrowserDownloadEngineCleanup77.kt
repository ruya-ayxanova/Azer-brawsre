package com.azer.browser

import java.io.File

class AzerBrowserDownloadEngineCleanup77 {

    fun deletePartial(file: File?): Boolean {
        if (file == null || !file.exists()) return true

        return try {
            file.delete()
        } catch (_: Exception) {
            false
        }
    }

    fun keepPartial(file: File?): Boolean {
        return file?.exists() == true
    }
}

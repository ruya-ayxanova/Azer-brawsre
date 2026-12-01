package com.azer.browser

import java.io.File

object AzerBrowserDownloadRuntimeCleanup81 {

    fun deleteTemporary(request: AzerBrowserUnifiedDownloadRequest80) {
        try {
            val target = File(request.destinationPath)
            AzerBrowserDownloadRuntimeFile81.temporary(target).delete()
        } catch (_: Exception) {
        }
    }

    fun deleteFile(path: String): Boolean {
        return try {
            File(path).delete()
        } catch (_: Exception) {
            false
        }
    }
}

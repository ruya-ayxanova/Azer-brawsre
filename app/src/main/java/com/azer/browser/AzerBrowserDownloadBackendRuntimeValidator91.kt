
package com.azer.browser

import java.io.File
import java.net.URI

object AzerBrowserDownloadBackendRuntimeValidator91 {

    fun validate(
        request: AzerBrowserDownloadEngineBindingRequest89
    ): String? {

        if (request.id.isBlank()) {
            return "İndirme kimliği boş olamaz."
        }

        if (request.url.isBlank()) {
            return "İndirme adresi boş olamaz."
        }

        val uri = try {
            URI(request.url)
        } catch (_: Exception) {
            return "İndirme adresi geçersiz."
        }

        if (uri.scheme != "http" && uri.scheme != "https") {
            return "Yalnızca HTTP ve HTTPS desteklenir."
        }

        if (request.destinationPath.isBlank()) {
            return "Kayıt yolu boş olamaz."
        }

        val target = File(request.destinationPath)

        if (target.isDirectory) {
            return "Kayıt yolu bir klasör olamaz."
        }

        return null
    }
}

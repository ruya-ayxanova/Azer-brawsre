package com.azer.browser

import android.webkit.MimeTypeMap
import java.io.File

class AzerBrowserDownloadMimeResolver69 {

    fun fromFileName(fileName: String): String {
        val extension = File(fileName)
            .extension
            .lowercase()

        return MimeTypeMap.getSingleton()
            .getMimeTypeFromExtension(extension)
            ?: "application/octet-stream"
    }

    fun normalize(mime: String?): String {
        if (mime.isNullOrBlank()) {
            return "application/octet-stream"
        }

        return mime.substringBefore(";").trim().lowercase()
    }

    fun category(mime: String): String {
        return when {
            mime.startsWith("image/") -> "image"
            mime.startsWith("video/") -> "video"
            mime.startsWith("audio/") -> "audio"
            mime == "application/pdf" -> "pdf"
            mime.contains("zip") -> "archive"
            mime.contains("text") -> "text"
            else -> "other"
        }
    }
}

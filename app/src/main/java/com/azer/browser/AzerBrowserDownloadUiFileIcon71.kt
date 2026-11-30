package com.azer.browser

class AzerBrowserDownloadUiFileIcon71 {

    fun icon(mime: String): String {
        return when {
            mime.startsWith("image/") -> "🖼"
            mime.startsWith("video/") -> "🎬"
            mime.startsWith("audio/") -> "🎵"
            mime.contains("pdf") -> "📕"
            mime.contains("zip") -> "📦"
            mime.contains("text") -> "📄"
            mime.contains("spreadsheet") -> "📊"
            mime.contains("word") -> "📝"
            else -> "📁"
        }
    }
}

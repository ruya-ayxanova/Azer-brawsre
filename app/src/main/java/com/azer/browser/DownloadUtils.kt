package com.azer.browser

import android.webkit.URLUtil
import java.util.Locale

object DownloadUtils {

    fun getFileName(url: String, mimeType: String? = null): String {
        return URLUtil.guessFileName(url, null, mimeType)
    }

    fun formatSize(bytes: Long): String {
        if (bytes <= 0L) return "0 B"

        val kb = 1024.0
        val mb = kb * 1024
        val gb = mb * 1024

        return when {
            bytes >= gb -> String.format(Locale.US, "%.2f GB", bytes / gb)
            bytes >= mb -> String.format(Locale.US, "%.1f MB", bytes / mb)
            bytes >= kb -> String.format(Locale.US, "%.0f KB", bytes / kb)
            else -> "$bytes B"
        }
    }

    fun formatSize(bytes: Int): String = formatSize(bytes.toLong())

    fun formatProgress(progress: Int): String {
        return "%" + progress.coerceIn(0, 100)
    }

    fun formatProgress(progress: Float): String {
        val percent = if (progress <= 1f) progress * 100f else progress
        return "%" + percent.toInt().coerceIn(0, 100)
    }

    fun formatProgress(progress: Double): String {
        return formatProgress(progress.toFloat())
    }

    fun sanitizeFileName(name: String): String {
        val cleaned = name
            .replace(Regex("[\\\\/:*?\"<>|]"), "_")
            .trim()

        return if (cleaned.isBlank()) "indirme" else cleaned
    }
}

package com.azer.browser

object AzerBrowserDownloadResumeRange78 {

    fun createHeader(bytes: Long): String? {
        if (bytes <= 0L) return null
        return "bytes=$bytes-"
    }

    fun parseStart(contentRange: String?): Long? {
        if (contentRange == null) return null

        val match = Regex(
            """bytes\s+(\d+)-(\d+)/(\d+|\*)""",
            RegexOption.IGNORE_CASE
        ).find(contentRange) ?: return null

        return match.groupValues[1].toLongOrNull()
    }

    fun parseTotal(contentRange: String?): Long? {
        if (contentRange == null) return null

        val match = Regex(
            """bytes\s+(\d+)-(\d+)/(\d+|\*)""",
            RegexOption.IGNORE_CASE
        ).find(contentRange) ?: return null

        return match.groupValues[3].toLongOrNull()
    }

    fun isValidResponse(
        requestedStart: Long,
        contentRange: String?
    ): Boolean {
        return parseStart(contentRange) == requestedStart
    }
}

package com.azer.browser

import java.net.HttpURLConnection

object AzerBrowserDownloadResumeResponseParser78 {

    fun parse(
        connection: HttpURLConnection,
        requestedOffset: Long
    ): AzerBrowserDownloadResumeResponse78 {

        val code = connection.responseCode

        val append = code == 206 &&
                requestedOffset > 0 &&
                AzerBrowserDownloadResumeRange78.isValidResponse(
                    requestedOffset,
                    connection.getHeaderField("Content-Range")
                )

        val total = if (code == 206) {
            AzerBrowserDownloadResumeRange78.parseTotal(
                connection.getHeaderField("Content-Range")
            ) ?: -1L
        } else {
            connection.contentLengthLong
        }

        return AzerBrowserDownloadResumeResponse78(
            responseCode = code,
            append = append,
            startByte = if (append) requestedOffset else 0L,
            totalBytes = total,
            etag = connection.getHeaderField("ETag"),
            lastModified = connection.getHeaderField("Last-Modified")
        )
    }
}

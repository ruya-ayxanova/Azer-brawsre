package com.azer.browser

import java.net.HttpURLConnection
import java.net.URL

class AzerBrowserDownloadResumeConnection78(
    private val config: AzerBrowserDownloadResumeConfig78
) {

    fun open(
        state: AzerBrowserDownloadResumeState78,
        metadata: AzerBrowserDownloadResumeMetadata78?,
        offset: Long
    ): HttpURLConnection {

        val connection =
            URL(state.url).openConnection() as HttpURLConnection

        connection.connectTimeout = config.connectTimeout
        connection.readTimeout = config.readTimeout
        connection.requestMethod = "GET"
        connection.instanceFollowRedirects = true

        connection.setRequestProperty(
            "User-Agent",
            config.userAgent
        )

        if (offset > 0) {
            connection.setRequestProperty(
                "Range",
                "bytes=$offset-"
            )

            metadata?.etag?.let {
                connection.setRequestProperty("If-Range", it)
            } ?: metadata?.lastModified?.let {
                connection.setRequestProperty("If-Range", it)
            }
        }

        connection.connect()

        return connection
    }
}

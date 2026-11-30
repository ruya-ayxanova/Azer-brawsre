package com.azer.browser

import java.net.HttpURLConnection
import java.net.URL

class AzerBrowserDownloadEngineConnection77(
    private val config: AzerBrowserDownloadEngineConfig77
) {

    fun open(
        request: AzerBrowserDownloadEngineRequest77
    ): HttpURLConnection {

        val connection =
            URL(request.url).openConnection() as HttpURLConnection

        connection.connectTimeout = config.connectTimeoutMs
        connection.readTimeout = config.readTimeoutMs
        connection.requestMethod = "GET"
        connection.instanceFollowRedirects = true

        connection.setRequestProperty(
            "User-Agent",
            config.userAgent
        )

        request.headers.forEach { (key, value) ->
            connection.setRequestProperty(key, value)
        }

        connection.connect()

        return connection
    }
}

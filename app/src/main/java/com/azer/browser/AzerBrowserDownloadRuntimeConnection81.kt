package com.azer.browser

import java.net.HttpURLConnection
import java.net.URL

object AzerBrowserDownloadRuntimeConnection81 {

    fun open(
        request: AzerBrowserUnifiedDownloadRequest80,
        config: AzerBrowserDownloadRuntimeConfig81
    ): HttpURLConnection {

        val connection =
            URL(request.url).openConnection() as HttpURLConnection

        connection.connectTimeout = config.connectTimeout
        connection.readTimeout = config.readTimeout
        connection.instanceFollowRedirects = config.followRedirects
        connection.requestMethod = "GET"

        request.headers.forEach { (key, value) ->
            connection.setRequestProperty(key, value)
        }

        connection.connect()

        val code = connection.responseCode

        if (code !in 200..299) {
            connection.disconnect()
            throw IllegalStateException("HTTP hata kodu: $code")
        }

        return connection
    }
}

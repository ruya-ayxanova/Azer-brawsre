package com.azer.browser

object AzerBrowserDownloadResumeValidator76 {

    fun supportsRange(statusCode: Int): Boolean {
        return statusCode == 206
    }

    fun isValidResumeResponse(
        statusCode: Int,
        requestedStartByte: Long
    ): Boolean {

        if (requestedStartByte <= 0L) {
            return statusCode == 200 || statusCode == 206
        }

        return statusCode == 206
    }

    fun shouldRestartFromBeginning(
        statusCode: Int,
        requestedStartByte: Long
    ): Boolean {

        return requestedStartByte > 0L && statusCode == 200
    }
}

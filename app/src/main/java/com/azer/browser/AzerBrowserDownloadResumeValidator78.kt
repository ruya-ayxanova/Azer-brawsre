package com.azer.browser

object AzerBrowserDownloadResumeValidator78 {

    fun isSuccessful(code: Int): Boolean {
        return code in 200..299
    }

    fun isPartial(code: Int): Boolean {
        return code == 206
    }

    fun isRangeMismatch(
        requestedOffset: Long,
        responseCode: Int,
        contentRange: String?
    ): Boolean {

        if (requestedOffset <= 0L) return false

        return responseCode == 206 &&
                !AzerBrowserDownloadResumeRange78.isValidResponse(
                    requestedOffset,
                    contentRange
                )
    }

    fun canAppend(
        requestedOffset: Long,
        responseCode: Int,
        contentRange: String?
    ): Boolean {

        return requestedOffset > 0 &&
                responseCode == 206 &&
                AzerBrowserDownloadResumeRange78.isValidResponse(
                    requestedOffset,
                    contentRange
                )
    }
}

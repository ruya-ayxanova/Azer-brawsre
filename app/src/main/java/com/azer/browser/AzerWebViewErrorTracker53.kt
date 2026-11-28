package com.azer.browser

class AzerWebViewErrorTracker53 {

    private var lastError: AzerWebViewError52? = null

    fun record(
        url: String,
        description: String,
        code: Int = 0
    ) {
        lastError = AzerWebViewError52(
            url = url,
            description = description,
            errorCode = code
        )
    }

    fun getLastError(): AzerWebViewError52? {
        return lastError
    }

    fun hasError(): Boolean {
        return lastError != null
    }

    fun clear() {
        lastError = null
    }
}

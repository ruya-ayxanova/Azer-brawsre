package com.azer.browser

class AzerWebViewUrlHandler52 {

    fun normalize(input: String): String {
        return BrowserUrlResolver51.resolve(input)
    }

    fun validate(input: String): Boolean {
        return BrowserUrlValidator51.isValid(
            normalize(input)
        )
    }

    fun prepare(input: String): String? {
        val url = normalize(input)
        return if (validate(input)) url else null
    }
}

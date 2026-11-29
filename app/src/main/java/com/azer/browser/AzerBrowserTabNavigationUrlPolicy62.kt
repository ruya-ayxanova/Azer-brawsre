package com.azer.browser

class AzerBrowserTabNavigationUrlPolicy62 {

    fun normalize(input: String): String {
        val value = input.trim()

        if (value.isEmpty()) return ""

        if (value.startsWith("http://") ||
            value.startsWith("https://")) {
            return value
        }

        if (value.startsWith("about:")) {
            return value
        }

        val hasSpaces = value.any { it.isWhitespace() }

        val looksLikeDomain =
            value.contains(".") && !hasSpaces

        return if (looksLikeDomain) {
            "https://$value"
        } else {
            "https://www.google.com/search?q=" +
                    value.replace(" ", "+")
        }
    }

    fun isAllowed(url: String): Boolean {
        return url.startsWith("https://") ||
                url.startsWith("http://") ||
                url.startsWith("about:")
    }
}

package com.azer.browser

class AzerBrowserNavigationUrlNormalizer58 {

    fun normalize(input: String): String {
        val value = input.trim()
        if (value.isEmpty()) return ""

        if (value.startsWith("http://", true) ||
            value.startsWith("https://", true) ||
            value.startsWith("file://", true) ||
            value.startsWith("about:", true)
        ) {
            return value
        }

        if (value.contains(" ") || !value.contains(".")) {
            return "https://www.google.com/search?q=" +
                    value.replace(" ", "+")
        }

        return "https://$value"
    }
}

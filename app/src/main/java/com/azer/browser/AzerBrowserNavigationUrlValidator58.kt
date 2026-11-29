package com.azer.browser

import android.util.Patterns

class AzerBrowserNavigationUrlValidator58 {

    fun isValid(url: String): Boolean {
        val value = url.trim()
        if (value.isEmpty()) return false

        return value.startsWith("http://", true) ||
                value.startsWith("https://", true) ||
                value.startsWith("file://", true) ||
                value.startsWith("about:", true)
    }

    fun isWebUrl(url: String): Boolean {
        return Patterns.WEB_URL.matcher(url.trim()).matches()
    }
}

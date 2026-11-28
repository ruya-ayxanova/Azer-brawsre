package com.azer.browser

class AzerWebViewPageTracker53 {

    private var currentUrl = ""
    private var currentTitle = ""

    fun updateUrl(url: String) {
        currentUrl = url
    }

    fun updateTitle(title: String) {
        currentTitle = title
    }

    fun url(): String = currentUrl

    fun title(): String = currentTitle

    fun clear() {
        currentUrl = ""
        currentTitle = ""
    }
}

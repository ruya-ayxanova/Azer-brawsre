package com.azer.browser

class AzerWebViewEngineState52 {

    private var active = false
    private var lastUrl = ""
    private var progress = 0

    fun activate() {
        active = true
    }

    fun deactivate() {
        active = false
    }

    fun isActive(): Boolean = active

    fun updateUrl(url: String) {
        lastUrl = url
    }

    fun getUrl(): String = lastUrl

    fun updateProgress(value: Int) {
        progress = value.coerceIn(0, 100)
    }

    fun getProgress(): Int = progress

    fun reset() {
        active = false
        lastUrl = ""
        progress = 0
    }
}

package com.azer.browser

class AzerWebViewProgressController53 {

    private var value = 0

    fun update(progress: Int) {
        value = progress.coerceIn(0, 100)
    }

    fun getProgress(): Int = value

    fun isVisible(): Boolean {
        return value in 1..99
    }

    fun reset() {
        value = 0
    }
}

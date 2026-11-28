package com.azer.browser

class AzerWebViewProgress52 {

    private var progress = 0

    fun set(value: Int) {
        progress = value.coerceIn(0, 100)
    }

    fun get(): Int = progress

    fun isFinished(): Boolean = progress >= 100

    fun reset() {
        progress = 0
    }
}

package com.azer.browser

class AzerWebViewPageEvents53 {

    private var pageStarted = false
    private var pageFinished = false

    fun start() {
        pageStarted = true
        pageFinished = false
    }

    fun finish() {
        pageFinished = true
    }

    fun started(): Boolean = pageStarted

    fun finished(): Boolean = pageFinished

    fun reset() {
        pageStarted = false
        pageFinished = false
    }
}

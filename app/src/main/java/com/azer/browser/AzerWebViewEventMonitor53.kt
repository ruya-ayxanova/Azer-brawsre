package com.azer.browser

class AzerWebViewEventMonitor53 {

    private var totalStarted = 0
    private var totalFinished = 0
    private var totalErrors = 0

    fun started() {
        totalStarted++
    }

    fun finished() {
        totalFinished++
    }

    fun error() {
        totalErrors++
    }

    fun startedCount(): Int = totalStarted

    fun finishedCount(): Int = totalFinished

    fun errorCount(): Int = totalErrors

    fun reset() {
        totalStarted = 0
        totalFinished = 0
        totalErrors = 0
    }
}

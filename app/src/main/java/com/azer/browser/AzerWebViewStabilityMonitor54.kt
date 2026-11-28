package com.azer.browser

class AzerWebViewStabilityMonitor54 {

    private var errorCount = 0
    private var crashCount = 0
    private var recoveryCount = 0

    fun recordError() {
        errorCount++
    }

    fun recordCrash() {
        crashCount++
    }

    fun recordRecovery() {
        recoveryCount++
    }

    fun errors(): Int = errorCount

    fun crashes(): Int = crashCount

    fun recoveries(): Int = recoveryCount

    fun isStable(): Boolean {
        return errorCount == 0 && crashCount == 0
    }

    fun reset() {
        errorCount = 0
        crashCount = 0
        recoveryCount = 0
    }
}

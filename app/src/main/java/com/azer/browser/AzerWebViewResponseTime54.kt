package com.azer.browser

class AzerWebViewResponseTime54 {

    private val measurements =
        mutableListOf<Long>()

    fun record(milliseconds: Long) {
        if (milliseconds >= 0) {
            measurements.add(milliseconds)
        }
    }

    fun average(): Long {
        if (measurements.isEmpty()) return 0L

        return measurements.sum() / measurements.size
    }

    fun last(): Long {
        return measurements.lastOrNull() ?: 0L
    }

    fun count(): Int {
        return measurements.size
    }

    fun clear() {
        measurements.clear()
    }
}

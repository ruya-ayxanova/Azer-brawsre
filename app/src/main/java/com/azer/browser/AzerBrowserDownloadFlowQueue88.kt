package com.azer.browser

import java.util.ArrayDeque

class AzerBrowserDownloadFlowQueue88 {

    private val waiting = ArrayDeque<String>()

    @Synchronized
    fun enqueue(id: String): Boolean {
        if (waiting.contains(id)) return false
        waiting.addLast(id)
        return true
    }

    @Synchronized
    fun next(): String? {
        return if (waiting.isEmpty()) null else waiting.removeFirst()
    }

    @Synchronized
    fun remove(id: String): Boolean {
        return waiting.remove(id)
    }

    @Synchronized
    fun contains(id: String): Boolean {
        return waiting.contains(id)
    }

    @Synchronized
    fun size(): Int {
        return waiting.size
    }

    @Synchronized
    fun ids(): List<String> {
        return waiting.toList()
    }

    @Synchronized
    fun clear() {
        waiting.clear()
    }
}

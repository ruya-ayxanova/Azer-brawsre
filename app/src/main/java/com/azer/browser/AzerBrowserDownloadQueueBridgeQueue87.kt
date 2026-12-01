package com.azer.browser

import java.util.concurrent.ConcurrentLinkedQueue

class AzerBrowserDownloadQueueBridgeQueue87 {

    private val queue =
        ConcurrentLinkedQueue<String>()

    fun add(id: String): Boolean {
        if (queue.contains(id)) return false
        return queue.offer(id)
    }

    fun next(): String? {
        return queue.poll()
    }

    fun remove(id: String): Boolean {
        return queue.remove(id)
    }

    fun contains(id: String): Boolean {
        return queue.contains(id)
    }

    fun size(): Int = queue.size

    fun isEmpty(): Boolean = queue.isEmpty()

    fun snapshot(): List<String> = queue.toList()

    fun clear() {
        queue.clear()
    }
}

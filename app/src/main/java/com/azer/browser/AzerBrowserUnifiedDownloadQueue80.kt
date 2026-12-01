package com.azer.browser

import java.util.concurrent.ConcurrentLinkedQueue

class AzerBrowserUnifiedDownloadQueue80 {

    private val queue =
        ConcurrentLinkedQueue<String>()

    fun enqueue(id: String) {
        if (!queue.contains(id)) {
            queue.add(id)
        }
    }

    fun next(): String? = queue.poll()

    fun remove(id: String) {
        queue.remove(id)
    }

    fun contains(id: String): Boolean {
        return queue.contains(id)
    }

    fun snapshot(): List<String> = queue.toList()

    fun clear() {
        queue.clear()
    }

    fun size(): Int = queue.size
}

package com.azer.browser

import java.util.concurrent.ConcurrentLinkedQueue

class AzerBrowserDownloadIntegrationQueue84 {

    private val queue =
        ConcurrentLinkedQueue<AzerBrowserDownloadIntegrationItem84>()

    fun enqueue(item: AzerBrowserDownloadIntegrationItem84) {
        queue.offer(item)
    }

    fun next(): AzerBrowserDownloadIntegrationItem84? {
        return queue.poll()
    }

    fun peek(): AzerBrowserDownloadIntegrationItem84? {
        return queue.peek()
    }

    fun remove(id: String): Boolean {
        return queue.removeIf { it.id == id }
    }

    fun contains(id: String): Boolean {
        return queue.any { it.id == id }
    }

    fun size(): Int {
        return queue.size
    }

    fun isEmpty(): Boolean {
        return queue.isEmpty()
    }

    fun snapshot(): List<AzerBrowserDownloadIntegrationItem84> {
        return queue.toList()
    }

    fun clear() {
        queue.clear()
    }
}

package com.azer.browser

import java.util.concurrent.CopyOnWriteArrayList

class AzerBrowserDownloadNotificationHistory75 {

    private val items =
        CopyOnWriteArrayList<AzerBrowserDownloadNotificationItem75>()

    fun add(item: AzerBrowserDownloadNotificationItem75) {
        items.add(item)
    }

    fun all(): List<AzerBrowserDownloadNotificationItem75> {
        return items.toList().sortedByDescending {
            it.createdAt
        }
    }

    fun clear() {
        items.clear()
    }

    fun count(): Int {
        return items.size
    }
}

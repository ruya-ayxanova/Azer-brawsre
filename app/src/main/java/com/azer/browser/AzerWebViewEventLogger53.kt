package com.azer.browser

class AzerWebViewEventLogger53 {

    private val events = mutableListOf<String>()

    fun log(event: String) {
        events.add(
            "${System.currentTimeMillis()} : $event"
        )
    }

    fun getEvents(): List<String> {
        return events.toList()
    }

    fun lastEvent(): String? {
        return events.lastOrNull()
    }

    fun clear() {
        events.clear()
    }

    fun size(): Int {
        return events.size
    }
}

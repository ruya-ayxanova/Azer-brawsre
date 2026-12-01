package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadResumeRegistry78 {

    private val states =
        ConcurrentHashMap<String, AzerBrowserDownloadResumeState78>()

    fun add(
        state: AzerBrowserDownloadResumeState78
    ): Boolean {
        return states.putIfAbsent(state.id, state) == null
    }

    fun get(id: String): AzerBrowserDownloadResumeState78? {
        return states[id]
    }

    fun remove(id: String): AzerBrowserDownloadResumeState78? {
        return states.remove(id)
    }

    fun all(): List<AzerBrowserDownloadResumeState78> {
        return states.values.toList()
    }

    fun clear() {
        states.values.forEach { it.cancel() }
        states.clear()
    }
}

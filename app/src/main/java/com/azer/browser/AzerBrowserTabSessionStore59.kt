package com.azer.browser

class AzerBrowserTabSessionStore59 {

    private val sessions =
        linkedMapOf<String, AzerBrowserTabSession59>()

    fun put(session: AzerBrowserTabSession59) {
        sessions[session.tabId] = session
    }

    fun get(id: String) = sessions[id]

    fun remove(id: String) = sessions.remove(id)

    fun all(): List<AzerBrowserTabSession59> =
        sessions.values.toList()

    fun clear() = sessions.clear()

    fun size() = sessions.size

    fun contains(id: String) = sessions.containsKey(id)
}


package com.azer.browser

class AzerBrowserSessionRepository65(
    private val store: AzerBrowserSessionStore65
) {

    fun save(session: AzerBrowserSessionSnapshot65): Boolean {
        if (!AzerBrowserSessionValidator65.isValidSession(session)) {
            return false
        }

        return try {
            store.save(session)
            true
        } catch (e: Exception) {
            false
        }
    }

    fun restore(): AzerBrowserSessionSnapshot65? {
        return try {
            store.load()?.let {
                AzerBrowserSessionCleaner65.clean(it)
            }
        } catch (e: Exception) {
            null
        }
    }

    fun clear() {
        store.clear()
    }
}

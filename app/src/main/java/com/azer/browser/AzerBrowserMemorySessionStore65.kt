
package com.azer.browser

class AzerBrowserMemorySessionStore65 :
    AzerBrowserSessionStore65 {

    private var session: AzerBrowserSessionSnapshot65? = null

    override fun save(session: AzerBrowserSessionSnapshot65) {
        this.session = AzerBrowserSessionCleaner65.clean(session)
    }

    override fun load(): AzerBrowserSessionSnapshot65? {
        return session
    }

    override fun clear() {
        session = null
    }
}


package com.azer.browser

interface AzerBrowserSessionStore65 {

    fun save(session: AzerBrowserSessionSnapshot65)

    fun load(): AzerBrowserSessionSnapshot65?

    fun clear()
}

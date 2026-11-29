
package com.azer.browser

sealed class AzerBrowserSessionEvent65 {

    data class Saved(
        val tabCount: Int,
        val savedAt: Long
    ) : AzerBrowserSessionEvent65()

    data class Restored(
        val tabCount: Int,
        val activeTabId: String?
    ) : AzerBrowserSessionEvent65()

    object Cleared : AzerBrowserSessionEvent65()

    data class Failed(
        val message: String
    ) : AzerBrowserSessionEvent65()
}

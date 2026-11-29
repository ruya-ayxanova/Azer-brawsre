package com.azer.browser

class AzerBrowserTabNavigationValidator59 {

    fun validTabId(id: String): Boolean =
        id.isNotBlank()

    fun validAddress(address: String): Boolean =
        address.trim().isNotEmpty()

    fun validProgress(value: Int): Boolean =
        value in 0..100
}

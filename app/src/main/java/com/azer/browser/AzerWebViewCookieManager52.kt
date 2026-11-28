package com.azer.browser

import android.webkit.CookieManager

class AzerWebViewCookieManager52 {

    private val manager = CookieManager.getInstance()

    fun enableCookies() {
        manager.setAcceptCookie(true)
    }

    fun acceptCookies(): Boolean {
        return manager.acceptCookie()
    }

    fun getCookies(url: String): String? {
        return manager.getCookie(url)
    }

    fun removeAllCookies() {
        manager.removeAllCookies(null)
    }

}

package com.azer.browser

object AzerBrowserTabFactory55 {

    fun create(
        url: String = "",
        title: String = "Yeni sekme"
    ): AzerBrowserTab55 {

        return AzerBrowserTab55(
            id = AzerBrowserTabIdGenerator55.generate(),
            url = url,
            title = title
        )
    }
}

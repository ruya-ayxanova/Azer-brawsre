package com.azer.browser

class AzerBrowserTabContentMapper57 {

    fun map(
        content: AzerBrowserTabContent57
    ): AzerBrowserTabContentSnapshot57 {
        return AzerBrowserTabContentSnapshot57(
            tabId = content.tabId,
            url = content.url,
            title = content.title,
            isLoading = content.isLoading,
            scrollX = content.scrollX,
            scrollY = content.scrollY
        )
    }
}

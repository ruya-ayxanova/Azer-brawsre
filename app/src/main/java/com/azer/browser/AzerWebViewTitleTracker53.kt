package com.azer.browser

class AzerWebViewTitleTracker53 {

    private var title = ""

    fun update(value: String?) {
        title = value?.trim().orEmpty()
    }

    fun getTitle(): String {
        return title
    }

    fun hasTitle(): Boolean {
        return title.isNotBlank()
    }

    fun clear() {
        title = ""
    }
}

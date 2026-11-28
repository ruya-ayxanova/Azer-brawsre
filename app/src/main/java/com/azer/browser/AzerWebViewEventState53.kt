package com.azer.browser

data class AzerWebViewEventState53(
    var url: String = "",
    var title: String = "",
    var progress: Int = 0,
    var loading: Boolean = false,
    var error: String? = null
) {
    fun reset() {
        url = ""
        title = ""
        progress = 0
        loading = false
        error = null
    }
}

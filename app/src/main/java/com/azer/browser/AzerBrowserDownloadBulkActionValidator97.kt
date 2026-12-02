
package com.azer.browser

object AzerBrowserDownloadBulkActionValidator97 {

    fun validate(
        request: AzerBrowserDownloadBulkActionRequest97
    ): Boolean {
        if (request.action == AzerBrowserDownloadBulkAction97.CLEAR_SELECTION) {
            return true
        }

        return request.ids.isNotEmpty() &&
            request.ids.all { it.isNotBlank() }
    }
}

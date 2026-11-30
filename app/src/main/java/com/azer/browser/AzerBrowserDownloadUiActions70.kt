package com.azer.browser

class AzerBrowserDownloadUiActions70(
    private val history: AzerBrowserDownloadHistoryFacade69
) {

    fun open(id: Long): Boolean {
        if (!history.fileExists(id)) return false
        return history.openFile(id)
    }

    fun delete(id: Long): Boolean {
        return history.deleteDownload(id)
    }

    fun exists(id: Long): Boolean {
        return history.fileExists(id)
    }
}

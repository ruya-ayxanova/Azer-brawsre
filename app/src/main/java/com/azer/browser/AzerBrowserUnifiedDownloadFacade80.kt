package com.azer.browser

class AzerBrowserUnifiedDownloadFacade80(
    private val manager: AzerBrowserUnifiedDownloadManager80
) {

    fun startRequest(
        request: AzerBrowserUnifiedDownloadRequest80
    ): AzerBrowserUnifiedDownloadRecord80 {
        return manager.create(request)
    }

    fun getDownload(
        id: String
    ): AzerBrowserUnifiedDownloadRecord80? {
        return manager.find(id)
    }

    fun getDownloads(): List<AzerBrowserUnifiedDownloadRecord80> {
        return manager.getAll()
    }

    fun getActiveDownloads(): List<AzerBrowserUnifiedDownloadRecord80> {
        return manager.getActive()
    }

    fun getQueuedDownloads(): List<String> {
        return manager.queuedIds()
    }

    fun saveRecords() {
        manager.saveAll()
    }

    fun removeDownload(id: String) {
        manager.delete(id)
    }

    fun totalDownloads(): Int {
        return manager.count()
    }
}

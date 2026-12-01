package com.azer.browser

sealed class AzerBrowserDownloadQueueEvent82 {

    data class Enqueued(val id: String) :
        AzerBrowserDownloadQueueEvent82()

    data class Started(val id: String) :
        AzerBrowserDownloadQueueEvent82()

    data class Completed(val id: String) :
        AzerBrowserDownloadQueueEvent82()

    data class Failed(val id: String, val message: String) :
        AzerBrowserDownloadQueueEvent82()

    data class Cancelled(val id: String) :
        AzerBrowserDownloadQueueEvent82()

    data class SlotReleased(val running: Int) :
        AzerBrowserDownloadQueueEvent82()

    data class QueueChanged(val count: Int) :
        AzerBrowserDownloadQueueEvent82()
}

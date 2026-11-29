package com.azer.browser

class AzerBrowserPageLifecycleStatistics64(
    private val snapshotFactory:
        AzerBrowserPageLifecycleSnapshotFactory64
) {

    fun total(): Int {
        return snapshotFactory.create().totalPages
    }

    fun loading(): Int {
        return snapshotFactory.create().loadingPages
    }

    fun finished(): Int {
        return snapshotFactory.create().finishedPages
    }

    fun failed(): Int {
        return snapshotFactory.create().failedPages
    }

    fun snapshot(): AzerBrowserPageLifecycleSnapshot64 {
        return snapshotFactory.create()
    }
}

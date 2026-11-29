package com.azer.browser

class AzerBrowserPageLifecycleSnapshotFactory64(
    private val store: AzerBrowserPageLifecycleStore64
) {

    fun create(): AzerBrowserPageLifecycleSnapshot64 {
        val states = store.all()

        return AzerBrowserPageLifecycleSnapshot64(
            totalPages = states.size,
            loadingPages = states.count {
                it.lifecycle == AzerBrowserPageLifecycle64.LOADING
            },
            finishedPages = states.count {
                it.lifecycle == AzerBrowserPageLifecycle64.FINISHED
            },
            failedPages = states.count {
                it.lifecycle == AzerBrowserPageLifecycle64.FAILED
            },
            states = states
        )
    }
}

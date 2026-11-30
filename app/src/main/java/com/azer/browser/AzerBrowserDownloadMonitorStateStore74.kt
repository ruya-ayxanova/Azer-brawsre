package com.azer.browser

import java.util.concurrent.atomic.AtomicReference

class AzerBrowserDownloadMonitorStateStore74 {

    private val state =
        AtomicReference(AzerBrowserDownloadMonitorState74())

    fun get(): AzerBrowserDownloadMonitorState74 {
        return state.get()
    }

    fun update(
        transform: (AzerBrowserDownloadMonitorState74) ->
            AzerBrowserDownloadMonitorState74
    ): AzerBrowserDownloadMonitorState74 {

        while (true) {
            val old = state.get()
            val new = transform(old)

            if (state.compareAndSet(old, new)) {
                return new
            }
        }
    }
}

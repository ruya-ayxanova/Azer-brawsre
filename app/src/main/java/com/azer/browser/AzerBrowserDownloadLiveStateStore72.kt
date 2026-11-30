package com.azer.browser

import java.util.concurrent.atomic.AtomicReference

class AzerBrowserDownloadLiveStateStore72 {

    private val state = AtomicReference(
        AzerBrowserDownloadLiveState72()
    )

    fun get(): AzerBrowserDownloadLiveState72 {
        return state.get()
    }

    fun update(
        transform: (
            AzerBrowserDownloadLiveState72
        ) -> AzerBrowserDownloadLiveState72
    ): AzerBrowserDownloadLiveState72 {

        while (true) {
            val old = state.get()
            val new = transform(old).normalized()

            if (state.compareAndSet(old, new)) {
                return new
            }
        }
    }

    fun reset(): AzerBrowserDownloadLiveState72 {
        val fresh = AzerBrowserDownloadLiveState72()
        state.set(fresh)
        return fresh
    }
}

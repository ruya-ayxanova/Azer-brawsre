package com.azer.browser

import java.util.concurrent.CopyOnWriteArrayList

class AzerBrowserDownloadLiveDispatcher72 {

    private val observers =
        CopyOnWriteArrayList<AzerBrowserDownloadLiveObserver72>()

    fun register(
        observer: AzerBrowserDownloadLiveObserver72
    ) {
        observers.addIfAbsent(observer)
    }

    fun unregister(
        observer: AzerBrowserDownloadLiveObserver72
    ) {
        observers.remove(observer)
    }

    fun dispatch(
        state: AzerBrowserDownloadLiveState72,
        batch: AzerBrowserDownloadLiveUpdateBatch72
    ) {
        observers.forEach { observer ->
            runCatching {
                observer.onDownloadUiChanged(state, batch)
            }
        }
    }

    fun clear() {
        observers.clear()
    }

    fun observerCount(): Int {
        return observers.size
    }
}

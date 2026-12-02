
package com.azer.browser

class AzerBrowserDownloadBackendRuntimeObserver91(
    private val monitor: AzerBrowserDownloadBackendRuntimeMonitor91,
    private val registry: AzerBrowserDownloadBackendRuntimeRegistry91,
    private val eventBus: AzerBrowserDownloadBackendRuntimeEventBus91
) {

    fun refresh(id: String): AzerBrowserDownloadBackendRuntimeSnapshot91? {

        val snapshot = monitor.snapshot(id) ?: return null

        registry.put(snapshot)

        when (snapshot.status) {
            AzerBrowserDownloadBackendRuntimeStatus91.COMPLETED ->
                eventBus.emit(
                    AzerBrowserDownloadBackendRuntimeEvent91.Completed(id)
                )

            AzerBrowserDownloadBackendRuntimeStatus91.FAILED ->
                eventBus.emit(
                    AzerBrowserDownloadBackendRuntimeEvent91.Failed(
                        id,
                        snapshot.error ?: "İndirme başarısız."
                    )
                )

            AzerBrowserDownloadBackendRuntimeStatus91.CANCELLED ->
                eventBus.emit(
                    AzerBrowserDownloadBackendRuntimeEvent91.Cancelled(id)
                )

            else -> {
                eventBus.emit(
                    AzerBrowserDownloadBackendRuntimeEvent91.Progress(
                        AzerBrowserDownloadBackendRuntimeProgressMapper91.map(
                            id,
                            snapshot.downloadedBytes,
                            snapshot.totalBytes
                        )
                    )
                )
            }
        }

        return snapshot
    }
}

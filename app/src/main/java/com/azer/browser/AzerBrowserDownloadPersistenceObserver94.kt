package com.azer.browser

class AzerBrowserDownloadPersistenceObserver94(
    private val repository: AzerBrowserDownloadPersistenceRepository94
) : AzerBrowserUnifiedDownloadListener80 {

    override fun onEvent(event: AzerBrowserUnifiedDownloadEvent80) {
        when (event) {
            is AzerBrowserUnifiedDownloadEvent80.Added -> {
                repository.save(event.record)
            }

            is AzerBrowserUnifiedDownloadEvent80.Updated -> {
                repository.save(event.record)
            }

            is AzerBrowserUnifiedDownloadEvent80.Finished -> {
                repository.save(event.record)
            }

            is AzerBrowserUnifiedDownloadEvent80.Error -> {
                // Error events do not contain a complete record.
            }

            is AzerBrowserUnifiedDownloadEvent80.Removed -> {
                repository.delete(event.id)
            }
        }
    }
}

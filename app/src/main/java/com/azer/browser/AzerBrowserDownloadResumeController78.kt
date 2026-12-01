package com.azer.browser

class AzerBrowserDownloadResumeController78(
    private val registry: AzerBrowserDownloadResumeRegistry78
) {

    fun pause(id: String): Boolean {
        val state = registry.get(id) ?: return false

        if (state.status !=
            AzerBrowserDownloadResumeStatus78.DOWNLOADING
        ) return false

        state.pause()
        return true
    }

    fun resume(id: String): Boolean {
        val state = registry.get(id) ?: return false

        if (state.status !=
            AzerBrowserDownloadResumeStatus78.PAUSED
        ) return false

        state.resume()
        state.status =
            AzerBrowserDownloadResumeStatus78.DOWNLOADING

        return true
    }

    fun cancel(id: String): Boolean {
        val state = registry.get(id) ?: return false

        state.cancel()
        state.status =
            AzerBrowserDownloadResumeStatus78.CANCELLED

        return true
    }

    fun get(id: String): AzerBrowserDownloadResumeState78? {
        return registry.get(id)
    }

    fun all(): List<AzerBrowserDownloadResumeState78> {
        return registry.all()
    }
}

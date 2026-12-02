package com.azer.browser

class AzerBrowserDownloadSqliteStartup95(
    private val bundle: AzerBrowserDownloadSqliteBundle95
) {

    fun start(): AzerBrowserDownloadRecoveryResult94 {
        bundle.registration.register()
        return bundle.recovery.recover()
    }

    fun stop(): Boolean {
        return bundle.registration.unregister()
    }

    fun close() {
        bundle.registration.unregister()
        bundle.provider.close()
    }
}

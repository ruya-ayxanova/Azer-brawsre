
package com.azer.browser

import java.util.concurrent.ConcurrentHashMap

class AzerBrowserDownloadBackendRuntimeRegistry91 {

    private val snapshots =
        ConcurrentHashMap<String, AzerBrowserDownloadBackendRuntimeSnapshot91>()

    fun put(snapshot: AzerBrowserDownloadBackendRuntimeSnapshot91) {
        snapshots[snapshot.id] = snapshot
    }

    fun get(id: String): AzerBrowserDownloadBackendRuntimeSnapshot91? {
        return snapshots[id]
    }

    fun remove(id: String): Boolean {
        return snapshots.remove(id) != null
    }

    fun all(): List<AzerBrowserDownloadBackendRuntimeSnapshot91> {
        return snapshots.values.toList()
    }

    fun clear() {
        snapshots.clear()
    }
}
